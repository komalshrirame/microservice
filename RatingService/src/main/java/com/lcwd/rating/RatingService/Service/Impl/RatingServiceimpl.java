package com.lcwd.rating.RatingService.Service.Impl;

import com.lcwd.rating.RatingService.Exception.ResourceNotFoundException;
import com.lcwd.rating.RatingService.Respository.RatingRepo;
import com.lcwd.rating.RatingService.Service.RatingServiceinterface;
import com.lcwd.rating.RatingService.entities.Rating;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class RatingServiceimpl implements RatingServiceinterface {

    private RatingRepo ratingRepo;

    public RatingServiceimpl(RatingRepo ratingRepo) {
        this.ratingRepo = ratingRepo;
    }

    @Override
    public Rating create(Rating rating) {
        return ratingRepo.save(rating);
    }

    @Override
    public List<Rating> getAll() {
        return ratingRepo.findAll();
    }

    @Override
    public List<Rating> getRatingByUserId(String userId) {
        return ratingRepo.findByUserId(userId);
    }

    @Override
    public List<Rating> getRatingByHotelId(String id) {
        return ratingRepo.findByHotelId(id);
    }


}

