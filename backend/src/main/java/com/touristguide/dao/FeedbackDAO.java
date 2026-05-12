package com.touristguide.dao;

import com.touristguide.model.Feedback;
import com.touristguide.model.User;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class FeedbackDAO {

    @Autowired
    private SessionFactory sessionFactory;

    public void save(Feedback feedback) {

        Session session =
                sessionFactory.getCurrentSession();

        session.save(feedback);
    }

    public void update(Feedback feedback) {

        Session session =
                sessionFactory.getCurrentSession();

        session.update(feedback);
    }

    public void delete(Feedback feedback) {

        Session session =
                sessionFactory.getCurrentSession();

        session.delete(feedback);
    }

    public Feedback findById(Integer feedbackId) {

        Session session =
                sessionFactory.getCurrentSession();

        return session.get(
                Feedback.class,
                feedbackId
        );
    }

    public List<Feedback> findAll() {

        Session session =
                sessionFactory.getCurrentSession();

        Query<Feedback> query =
                session.createQuery(
                        "FROM Feedback ORDER BY createdAt DESC",
                        Feedback.class
                );

        return query.getResultList();
    }

    public List<Feedback> findByUser(User user) {

        Session session =
                sessionFactory.getCurrentSession();

        Query<Feedback> query =
                session.createQuery(
                        "FROM Feedback WHERE user = :user ORDER BY createdAt DESC",
                        Feedback.class
                );

        query.setParameter(
                "user",
                user
        );

        return query.getResultList();
    }

    public List<Feedback> findByStatus(String status) {

        Session session =
                sessionFactory.getCurrentSession();

        Query<Feedback> query =
                session.createQuery(
                        "FROM Feedback WHERE status = :status ORDER BY createdAt DESC",
                        Feedback.class
                );

        query.setParameter(
                "status",
                status
        );

        return query.getResultList();
    }
}