package com.lcwd.hotel.HotelService.Controller;

import com.lcwd.hotel.HotelService.Entity.Hotel;
import com.lcwd.hotel.HotelService.Service.UserServiceInterface;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Hotel")
public class HotelController {

    private UserServiceInterface userServiceInterface;

    public HotelController(UserServiceInterface userServiceInterface) {
        this.userServiceInterface = userServiceInterface;
    }

    @PostMapping("/add")
    public ResponseEntity<Hotel> add(@RequestBody Hotel hotel){
        return ResponseEntity.status(HttpStatus.CREATED).body(userServiceInterface.create(hotel));
    }

    @GetMapping("/getall")
    public ResponseEntity<List<Hotel>> getAll(){
        return ResponseEntity.status(HttpStatus.OK).body(userServiceInterface.getAll());
    }

    @GetMapping("/hotelId/{id}")
    public ResponseEntity<Hotel> get(@PathVariable String id){
        return ResponseEntity.status(HttpStatus.OK).body(userServiceInterface.get(id));
    }

}
