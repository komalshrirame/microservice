package com.lcwd.user.service.UserService.External.service;

import com.lcwd.user.service.UserService.Entity.Rating;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "RatingService")
public interface RatingService {

    @GetMapping("/user/{userId}")
    List<Rating> getRatingsByUserId(
            @PathVariable("userId") String userId
    );
}
