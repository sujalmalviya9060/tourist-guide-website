package com.touristguide.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.touristguide.dao.UserDAO;
import com.touristguide.model.User;
import com.touristguide.util.PasswordUtil;

@Service
@Transactional
public class AuthService {

    @Autowired
    private UserDAO userDAO;

    public boolean registerUser(
            String username,
            String email,
            String password,
            String firstName,
            String lastName) {

        if (userDAO.isUserExists(username, email)) {
            return false;
        }

        User user = new User(
                username,
                email,
                PasswordUtil.hashPassword(password)
        );

        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setIsActive(true);

        try {
            userDAO.save(user);
            return true;
        } catch (Exception exception) {
            return false;
        }
    }

    public User loginUser(String username, String password) {
        User user = userDAO.findByUsername(username);

        if (user == null) {
            return null;
        }

        if (!Boolean.TRUE.equals(user.getIsActive())) {
            return null;
        }

        boolean passwordMatches = PasswordUtil.verifyPassword(
                password,
                user.getPassword()
        );

        return passwordMatches ? user : null;
    }

    public User getUserById(Integer userId) {
        return userDAO.findById(userId);
    }

    public User getUserByUsername(String username) {
        return userDAO.findByUsername(username);
    }

    public boolean updateUserProfile(
            Integer userId,
            String firstName,
            String lastName,
            String phone) {

        User user = userDAO.findById(userId);

        if (user == null) {
            return false;
        }

        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setPhone(phone);

        userDAO.update(user);

        return true;
    }

    public boolean changePassword(
            Integer userId,
            String oldPassword,
            String newPassword) {

        User user = userDAO.findById(userId);

        if (user == null) {
            return false;
        }

        boolean passwordMatches = PasswordUtil.verifyPassword(
                oldPassword,
                user.getPassword()
        );

        if (!passwordMatches) {
            return false;
        }

        user.setPassword(PasswordUtil.hashPassword(newPassword));

        userDAO.update(user);

        return true;
    }

    public boolean validateEmail(String email) {
        return email != null
                && email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }

    public boolean isUsernameAvailable(String username) {
        return userDAO.findByUsername(username) == null;
    }

    public boolean isEmailAvailable(String email) {
        return userDAO.findByEmail(email) == null;
    }
}