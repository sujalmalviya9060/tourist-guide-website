package com.touristguide.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.touristguide.dao.DestinationDAO;
import com.touristguide.model.Destination;

@Service
@Transactional
public class DestinationService {

    @Autowired
    private DestinationDAO destinationDAO;

    public List<Destination> getAllDestinations() {
        return destinationDAO.findAll();
    }

    public Destination getDestinationById(Integer destinationId) {
        return destinationDAO.findById(destinationId);
    }

    public List<Destination> getDestinationsByCountry(String country) {
        return destinationDAO.findByCountry(country);
    }

    public List<Destination> searchDestinations(String keyword) {
        return destinationDAO.searchByKeyword(keyword);
    }

    public void saveDestination(Destination destination) {
        destinationDAO.save(destination);
    }

    public void updateDestination(Destination destination) {
        destinationDAO.update(destination);
    }

    public void deleteDestination(Integer destinationId) {
        Destination destination = destinationDAO.findById(destinationId);

        if (destination != null) {
            destinationDAO.delete(destination);
        }
    }
}