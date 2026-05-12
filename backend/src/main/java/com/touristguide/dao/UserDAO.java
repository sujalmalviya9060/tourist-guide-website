package com.touristguide.dao;

import com.touristguide.model.User;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class UserDAO {

    @Autowired
    private SessionFactory sessionFactory;

    public void save(User user) {

        Session session =
                sessionFactory.getCurrentSession();

        session.save(user);
    }

    public void update(User user) {

        Session session =
                sessionFactory.getCurrentSession();

        session.update(user);
    }

    public void delete(User user) {

        Session session =
                sessionFactory.getCurrentSession();

        session.delete(user);
    }

    public User findById(Integer userId) {

        Session session =
                sessionFactory.getCurrentSession();

        return session.get(
                User.class,
                userId
        );
    }

    public User findByUsername(String username) {

        Session session =
                sessionFactory.getCurrentSession();

        Query<User> query =
                session.createQuery(
                        "FROM User WHERE username = :username",
                        User.class
                );

        query.setParameter(
                "username",
                username
        );

        return query.uniqueResult();
    }

    public User findByEmail(String email) {

        Session session =
                sessionFactory.getCurrentSession();

        Query<User> query =
                session.createQuery(
                        "FROM User WHERE email = :email",
                        User.class
                );

        query.setParameter(
                "email",
                email
        );

        return query.uniqueResult();
    }

    public List<User> findAll() {

        Session session =
                sessionFactory.getCurrentSession();

        Query<User> query =
                session.createQuery(
                        "FROM User",
                        User.class
                );

        return query.getResultList();
    }

    public boolean isUserExists(
            String username,
            String email) {

        Session session =
                sessionFactory.getCurrentSession();

        Query<Long> query =
                session.createQuery(
                        "SELECT COUNT(*) FROM User WHERE username = :username OR email = :email",
                        Long.class
                );

        query.setParameter(
                "username",
                username
        );

        query.setParameter(
                "email",
                email
        );

        Long count =
                query.uniqueResult();

        return count != null && count > 0;
    }
}