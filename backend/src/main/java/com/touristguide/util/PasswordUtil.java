package com.touristguide.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

public final class PasswordUtil {

    private static final int SALT_LENGTH = 16;
    private static final String ALGORITHM = "SHA-256";

    private PasswordUtil() {
        // Utility class
    }

    public static String hashPassword(String password) {

        try {

            SecureRandom secureRandom = new SecureRandom();

            byte[] salt = new byte[SALT_LENGTH];
            secureRandom.nextBytes(salt);

            MessageDigest messageDigest =
                    MessageDigest.getInstance(ALGORITHM);

            messageDigest.update(salt);

            byte[] hashedPassword = messageDigest.digest(
                    password.getBytes(StandardCharsets.UTF_8)
            );

            byte[] saltAndHash =
                    new byte[salt.length + hashedPassword.length];

            System.arraycopy(
                    salt,
                    0,
                    saltAndHash,
                    0,
                    salt.length
            );

            System.arraycopy(
                    hashedPassword,
                    0,
                    saltAndHash,
                    salt.length,
                    hashedPassword.length
            );

            return Base64.getEncoder()
                    .encodeToString(saltAndHash);

        } catch (NoSuchAlgorithmException exception) {

            throw new RuntimeException(
                    "Error hashing password",
                    exception
            );
        }
    }

    public static boolean verifyPassword(
            String password,
            String hashedPassword) {

        try {

            byte[] decodedHash =
                    Base64.getDecoder().decode(hashedPassword);

            byte[] salt = new byte[SALT_LENGTH];

            System.arraycopy(
                    decodedHash,
                    0,
                    salt,
                    0,
                    salt.length
            );

            MessageDigest messageDigest =
                    MessageDigest.getInstance(ALGORITHM);

            messageDigest.update(salt);

            byte[] inputPasswordHash = messageDigest.digest(
                    password.getBytes(StandardCharsets.UTF_8)
            );

            byte[] storedPasswordHash =
                    new byte[decodedHash.length - salt.length];

            System.arraycopy(
                    decodedHash,
                    salt.length,
                    storedPasswordHash,
                    0,
                    storedPasswordHash.length
            );

            return MessageDigest.isEqual(
                    inputPasswordHash,
                    storedPasswordHash
            );

        } catch (NoSuchAlgorithmException exception) {

            throw new RuntimeException(
                    "Error verifying password",
                    exception
            );

        } catch (IllegalArgumentException exception) {

            // Invalid Base64 input
            return false;
        }
    }
}