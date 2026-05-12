package com.touristguide.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.touristguide.dao.AttractionDAO;
import com.touristguide.model.Attraction;
import com.touristguide.model.Destination;

@Service
@Transactional
public class AttractionService {

    @Autowired
    private AttractionDAO attractionDAO;

    public List<Attraction> getAllAttractions() {
        return attractionDAO.findAll();
    }

    public Attraction getAttractionById(Integer attractionId) {
        return attractionDAO.findById(attractionId);
    }

    public List<Attraction> getAttractionsByDestination(Destination destination) {
        return attractionDAO.findByDestination(destination);
    }

    public List<Attraction> getAttractionsByType(String attractionType) {
        return attractionDAO.findByType(attractionType);
    }

    public List<Attraction> getFreeAttractions() {
        return attractionDAO.findFreeAttractions();
    }

    public void saveAttraction(Attraction attraction) {
        attractionDAO.save(attraction);
    }

    public void updateAttraction(Attraction attraction) {
        attractionDAO.update(attraction);
    }

    public void deleteAttraction(Integer attractionId) {
        Attraction attraction = attractionDAO.findById(attractionId);

        if (attraction != null) {
            attractionDAO.delete(attraction);
        }
    }
}