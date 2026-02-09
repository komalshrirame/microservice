package com.lcwd.user.service.UserService.Service.Impl;

import com.lcwd.user.service.UserService.Entity.Hotel;
import com.lcwd.user.service.UserService.Entity.Rating;
import com.lcwd.user.service.UserService.Entity.User;
import com.lcwd.user.service.UserService.Exception.ResourceNotFoundException;
import com.lcwd.user.service.UserService.External.service.HotelService;
import com.lcwd.user.service.UserService.External.service.RatingService;
import com.lcwd.user.service.UserService.Service.UserService;
import com.lcwd.user.service.UserService.UserRepository;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;


@Service

public class UserServiceImpl implements UserService {


    private UserRepository userRepository;

    //private static final Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);
    @Autowired
    private HotelService hotelService;
    @Autowired
    private RatingService ratingService;


    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User createUser(User user) {
        return userRepository.save(user) ;
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User getUser(String userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "user is not found with specified id !!:" + userId));

        // 2️⃣ Fetch ratings
        List<Rating> ratings = ratingService.getRatingsByUserId(userId);

        // 3️⃣ For each rating → fetch hotel
        ratings.forEach(rating -> {
            Hotel hotel = hotelService.getHotel(rating.getHotelId());
            rating.setHotel(hotel);
        });

        // 4️⃣ Attach ratings to user
        user.setRatings(ratings);

        return user;
    }

    @Override
    public void deleteUser(String userId) {
    }

    @Override
    public User updateUser(String userId, User user) {

        User existUser = userRepository.findById(userId).orElseThrow(()->new ResourceNotFoundException("is is not found with specified id"+userId));
        existUser.setName(user.getName());
        return userRepository.save(existUser);
    }
}
