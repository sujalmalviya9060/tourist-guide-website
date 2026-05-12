package com.touristguide.dao;

import com.touristguide.model.Attraction;
import com.touristguide.model.Hotel;
import com.touristguide.model.Review;
import com.touristguide.model.User;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class ReviewDAO {

    @Autowired
    private SessionFactory sessionFactory;

    public void save(Review review) {

        Session session =
                sessionFactory.getCurrentSession();

        session.save(review);
    }

    public void update(Review review) {

        Session session =
                sessionFactory.getCurrentSession();

        session.update(review);
    }

    public void delete(Review review) {

        Session session =
                sessionFactory.getCurrentSession();

        session.delete(review);
    }

    public Review findById(Integer reviewId) {

        Session session =
                sessionFactory.getCurrentSession();

        return session.get(
                Review.class,
                reviewId
        );
    }

    public List<Review> findAll() {

        Session session =
                sessionFactory.getCurrentSession();

        Query<Review> query =
                session.createQuery(
                        "FROM Review ORDER BY reviewDate DESC",
                        Review.class
                );

        return query.getResultList();
    }

    public List<Review> findByAttraction(
            Attraction attraction) {

        Session session =
                sessionFactory.getCurrentSession();

        Query<Review> query =
                session.createQuery(
                        "FROM Review WHERE attraction = :attraction ORDER BY reviewDate DESC",
                        Review.class
                );

        query.setParameter(
                "attraction",
                attraction
        );

        return query.getResultList();
    }

    public List<Review> findByHotel(
            Hotel hotel) {

        Session session =
                sessionFactory.getCurrentSession();

        Query<Review> query =
                session.createQuery(
                        "FROM Review WHERE hotel = :hotel ORDER BY reviewDate DESC",
                        Review.class
                );

        query.setParameter(
                "hotel",
                hotel
        );

        return query.getResultList();
    }

    public List<Review> findByUser(
            User user) {

        Session session =
                sessionFactory.getCurrentSession();

        Query<Review> query =
                session.createQuery(
                        "FROM Review WHERE user = :user ORDER BY reviewDate DESC",
                        Review.class
                );

        query.setParameter(
                "user",
                user
        );

        return query.getResultList();
    }

    public Double getAverageRatingForAttraction(
            Attraction attraction) {

        Session session =
                sessionFactory.getCurrentSession();

        Query<Double> query =
                session.createQuery(
                        "SELECT AVG(rating) FROM Review WHERE attraction = :attraction",
                        Double.class
                );

        query.setParameter(
                "attraction",
                attraction
        );

        Double result =
                query.uniqueResult();

        return result != null ? result : 0.0;
    }

    public Double getAverageRatingForHotel(
            Hotel hotel) {

        Session session =
                sessionFactory.getCurrentSession();

        Query<Double> query =
                session.createQuery(
                        "SELECT AVG(rating) FROM Review WHERE hotel = :hotel",
                        Double.class
                );

        query.setParameter(
                "hotel",
                hotel
        );

        Double result =
                query.uniqueResult();

        return result != null ? result : 0.0;
    }
}