package com.lcwd.rating.RatingService.Controller;

import com.lcwd.rating.RatingService.Service.RatingServiceinterface;
import com.lcwd.rating.RatingService.entities.Rating;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rating")
public class RatingController {

    private RatingServiceinterface ratingServiceinterface;

    public RatingController(RatingServiceinterface ratingServiceinterface) {
        this.ratingServiceinterface = ratingServiceinterface;
    }

    @PostMapping("/add")
    public ResponseEntity<Rating> ceateRating(@RequestBody Rating rating){
              Rating created= ratingServiceinterface.create(rating);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }


    @GetMapping("/getAll")
     public ResponseEntity<List<Rating>> getall(){
        return  new ResponseEntity<>(ratingServiceinterface.getAll(),HttpStatus.ACCEPTED);
     }

     @GetMapping("/user/{userId}")
     public ResponseEntity<List<Rating>> getRstingByUserIdmethod(@PathVariable String userId) {
         return new ResponseEntity<>(ratingServiceinterface.getRatingByUserId(userId), HttpStatus.OK);
     }

     @GetMapping("/hotelId/{id}")
     public ResponseEntity<List<Rating>> getRatingByHotelId(@PathVariable String id){
        return  new ResponseEntity<>(ratingServiceinterface.getRatingByHotelId(id),HttpStatus.OK);
     }

}
