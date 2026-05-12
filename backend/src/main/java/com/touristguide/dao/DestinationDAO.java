package com.touristguide.dao;

import com.touristguide.model.Destination;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class DestinationDAO {

    @Autowired
    private SessionFactory sessionFactory;

    public void save(Destination destination) {

        Session session =
                sessionFactory.getCurrentSession();

        session.save(destination);
    }

    public void update(Destination destination) {

        Session session =
                sessionFactory.getCurrentSession();

        session.update(destination);
    }

    public void delete(Destination destination) {

        Session session =
                sessionFactory.getCurrentSession();

        session.delete(destination);
    }

    public Destination findById(Integer destinationId) {

        Session session =
                sessionFactory.getCurrentSession();

        return session.get(
                Destination.class,
                destinationId
        );
    }

    public List<Destination> findAll() {

        Session session =
                sessionFactory.getCurrentSession();

        Query<Destination> query =
                session.createQuery(
                        "FROM Destination",
                        Destination.class
                );

        return query.getResultList();
    }

    public List<Destination> findByCountry(
            String country) {

        Session session =
                sessionFactory.getCurrentSession();

        Query<Destination> query =
                session.createQuery(
                        "FROM Destination WHERE country = :country",
                        Destination.class
                );

        query.setParameter(
                "country",
                country
        );

        return query.getResultList();
    }

    public List<Destination> searchDestinations(
            String keyword) {

        Session session =
                sessionFactory.getCurrentSession();

        Query<Destination> query =
                session.createQuery(
                        "FROM Destination WHERE LOWER(destinationName) LIKE LOWER(:keyword) OR LOWER(description) LIKE LOWER(:keyword)",
                        Destination.class
                );

        query.setParameter(
                "keyword",
                "%" + keyword + "%"
        );

        return query.getResultList();
    }

    public List<Destination> searchByKeyword(
            String keyword) {

        Session session =
                sessionFactory.getCurrentSession();

        Query<Destination> query =
                session.createQuery(
                        "FROM Destination WHERE LOWER(destinationName) LIKE :keyword OR LOWER(stateProvince) LIKE :keyword OR LOWER(country) LIKE :keyword",
                        Destination.class
                );

        query.setParameter(
                "keyword",
                "%" + keyword.toLowerCase() + "%"
        );

        return query.getResultList();
    }
}