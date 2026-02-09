package com.lcwd.hotel.HotelService.Service;

import com.lcwd.hotel.HotelService.Entity.Hotel;

import java.util.List;

public interface UserServiceInterface {

    Hotel create(Hotel hotel);

    List<Hotel> getAll();

    Hotel get(String id);

}
