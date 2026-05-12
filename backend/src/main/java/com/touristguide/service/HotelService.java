package com.touristguide.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.touristguide.dao.HotelDAO;
import com.touristguide.model.Destination;
import com.touristguide.model.Hotel;

@Service
@Transactional
public class HotelService {

    @Autowired
    private HotelDAO hotelDAO;

    public List<Hotel> getAllHotels() {
        return hotelDAO.findAll();
    }

    public Hotel getHotelById(Integer hotelId) {
        return hotelDAO.findById(hotelId);
    }

    public List<Hotel> getHotelsByDestination(Destination destination) {
        return hotelDAO.findByDestination(destination);
    }

    public List<Hotel> getHotelsByRating(Integer rating) {
        return hotelDAO.findByStarRating(rating);
    }

    public List<Hotel> getHotelsByPriceRange(Double minPrice, Double maxPrice) {
        return hotelDAO.findByPriceRange(minPrice, maxPrice);
    }

    public void saveHotel(Hotel hotel) {
        hotelDAO.save(hotel);
    }

    public void updateHotel(Hotel hotel) {
        hotelDAO.update(hotel);
    }

    public void deleteHotel(Integer hotelId) {
        Hotel hotel = hotelDAO.findById(hotelId);

        if (hotel != null) {
            hotelDAO.delete(hotel);
        }
    }

    public List<Hotel> filterHotels(
            Integer rating,
            Double minPrice,
            Double maxPrice) {

        return hotelDAO.findByFilter(
                rating,
                minPrice,
                maxPrice
        );
    }
}