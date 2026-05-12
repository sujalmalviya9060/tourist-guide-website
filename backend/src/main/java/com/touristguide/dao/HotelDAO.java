package com.touristguide.dao;

import com.touristguide.model.Destination;
import com.touristguide.model.Hotel;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class HotelDAO {

    @Autowired
    private SessionFactory sessionFactory;

    public void save(Hotel hotel) {

        Session session =
                sessionFactory.getCurrentSession();

        session.save(hotel);
    }

    public void update(Hotel hotel) {

        Session session =
                sessionFactory.getCurrentSession();

        session.update(hotel);
    }

    public void delete(Hotel hotel) {

        Session session =
                sessionFactory.getCurrentSession();

        session.delete(hotel);
    }

    public Hotel findById(Integer hotelId) {

        Session session =
                sessionFactory.getCurrentSession();

        return session.get(
                Hotel.class,
                hotelId
        );
    }

    public List<Hotel> findAll() {

        Session session =
                sessionFactory.getCurrentSession();

        Query<Hotel> query =
                session.createQuery(
                        "FROM Hotel",
                        Hotel.class
                );

        return query.getResultList();
    }

    public List<Hotel> findByDestination(
            Destination destination) {

        Session session =
                sessionFactory.getCurrentSession();

        Query<Hotel> query =
                session.createQuery(
                        "FROM Hotel WHERE destination = :destination ORDER BY starRating DESC",
                        Hotel.class
                );

        query.setParameter(
                "destination",
                destination
        );

        return query.getResultList();
    }

    public List<Hotel> findByStarRating(
            Integer rating) {

        Session session =
                sessionFactory.getCurrentSession();

        Query<Hotel> query =
                session.createQuery(
                        "FROM Hotel WHERE starRating = :rating ORDER BY pricePerNight",
                        Hotel.class
                );

        query.setParameter(
                "rating",
                rating
        );

        return query.getResultList();
    }

    public List<Hotel> findByPriceRange(
            Double minPrice,
            Double maxPrice) {

        Session session =
                sessionFactory.getCurrentSession();

        Query<Hotel> query =
                session.createQuery(
                        "FROM Hotel WHERE pricePerNight BETWEEN :minPrice AND :maxPrice",
                        Hotel.class
                );

        query.setParameter(
                "minPrice",
                minPrice
        );

        query.setParameter(
                "maxPrice",
                maxPrice
        );

        return query.getResultList();
    }

    public List<Hotel> findByFilter(
            Integer rating,
            Double minPrice,
            Double maxPrice) {

        Session session =
                sessionFactory.getCurrentSession();

        StringBuilder hql =
                new StringBuilder("FROM Hotel WHERE 1=1");

        if (rating != null) {
            hql.append(" AND starRating = :rating");
        }

        if (minPrice != null) {
            hql.append(" AND pricePerNight >= :minPrice");
        }

        if (maxPrice != null) {
            hql.append(" AND pricePerNight <= :maxPrice");
        }

        hql.append(" ORDER BY pricePerNight ASC");

        Query<Hotel> query =
                session.createQuery(
                        hql.toString(),
                        Hotel.class
                );

        if (rating != null) {
            query.setParameter("rating", rating);
        }

        if (minPrice != null) {
            query.setParameter("minPrice", minPrice);
        }

        if (maxPrice != null) {
            query.setParameter("maxPrice", maxPrice);
        }

        return query.getResultList();
    }
}