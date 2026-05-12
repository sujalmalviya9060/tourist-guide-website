package com.touristguide.dao;

import com.touristguide.model.HotelBooking;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class BookingDAO {

    @Autowired
    private SessionFactory sessionFactory;

    public void save(HotelBooking booking) {

        Session session =
                sessionFactory.getCurrentSession();

        session.save(booking);
    }

    public HotelBooking findById(Integer bookingId) {

        Session session =
                sessionFactory.getCurrentSession();

        return session.get(
                HotelBooking.class,
                bookingId
        );
    }

    public List<HotelBooking> findByUserId(
            Integer userId) {

        Session session =
                sessionFactory.getCurrentSession();

        Query<HotelBooking> query =
                session.createQuery(
                        "FROM HotelBooking WHERE userId = :userId ORDER BY createdAt DESC",
                        HotelBooking.class
                );

        query.setParameter(
                "userId",
                userId
        );

        return query.getResultList();
    }

    public List<HotelBooking> findByHotelId(
            Integer hotelId) {

        Session session =
                sessionFactory.getCurrentSession();

        Query<HotelBooking> query =
                session.createQuery(
                        "FROM HotelBooking WHERE hotel.hotelId = :hotelId ORDER BY checkInDate",
                        HotelBooking.class
                );

        query.setParameter(
                "hotelId",
                hotelId
        );

        return query.getResultList();
    }

    public void update(HotelBooking booking) {

        Session session =
                sessionFactory.getCurrentSession();

        session.update(booking);
    }

    public void cancel(Integer bookingId) {

        Session session =
                sessionFactory.getCurrentSession();

        HotelBooking booking =
                session.get(
                        HotelBooking.class,
                        bookingId
                );

        if (booking != null) {

            booking.setBookingStatus("CANCELLED");

            session.update(booking);
        }
    }
}