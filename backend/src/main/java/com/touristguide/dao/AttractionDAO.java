package com.touristguide.dao;

import com.touristguide.model.Attraction;
import com.touristguide.model.Destination;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class AttractionDAO {

    @Autowired
    private SessionFactory sessionFactory;

    public void save(Attraction attraction) {

        Session session =
                sessionFactory.getCurrentSession();

        session.save(attraction);
    }

    public void update(Attraction attraction) {

        Session session =
                sessionFactory.getCurrentSession();

        session.update(attraction);
    }

    public void delete(Attraction attraction) {

        Session session =
                sessionFactory.getCurrentSession();

        session.delete(attraction);
    }

    public Attraction findById(Integer attractionId) {

        Session session =
                sessionFactory.getCurrentSession();

        return session.get(
                Attraction.class,
                attractionId
        );
    }

    public List<Attraction> findAll() {

        Session session =
                sessionFactory.getCurrentSession();

        Query<Attraction> query =
                session.createQuery(
                        "FROM Attraction",
                        Attraction.class
                );

        return query.getResultList();
    }

    public List<Attraction> findByDestination(
            Destination destination) {

        Session session =
                sessionFactory.getCurrentSession();

        Query<Attraction> query =
                session.createQuery(
                        "FROM Attraction WHERE destination = :destination ORDER BY attractionName",
                        Attraction.class
                );

        query.setParameter(
                "destination",
                destination
        );

        return query.getResultList();
    }

    public List<Attraction> findByType(
            String attractionType) {

        Session session =
                sessionFactory.getCurrentSession();

        Query<Attraction> query =
                session.createQuery(
                        "FROM Attraction WHERE attractionType = :type",
                        Attraction.class
                );

        query.setParameter(
                "type",
                attractionType
        );

        return query.getResultList();
    }

    public List<Attraction> findFreeAttractions() {

        Session session =
                sessionFactory.getCurrentSession();

        Query<Attraction> query =
                session.createQuery(
                        "FROM Attraction WHERE entryFee = 0 OR entryFee IS NULL",
                        Attraction.class
                );

        return query.getResultList();
    }
}