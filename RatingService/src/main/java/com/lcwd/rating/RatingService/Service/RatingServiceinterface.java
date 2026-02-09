package com.lcwd.rating.RatingService.Service;

import com.lcwd.rating.RatingService.entities.Rating;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface RatingServiceinterface {

    Rating create(Rating rating);

    List<Rating> getAll();

    List<Rating> getRatingByUserId(String userId);

    List<Rating> getRatingByHotelId(String id);


}
