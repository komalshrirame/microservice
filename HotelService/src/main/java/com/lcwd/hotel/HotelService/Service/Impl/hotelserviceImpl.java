package com.lcwd.hotel.HotelService.Service.Impl;

import com.lcwd.hotel.HotelService.Entity.Hotel;
import com.lcwd.hotel.HotelService.Exception.ResourceNotFoundException;
import com.lcwd.hotel.HotelService.Repository.HotelRespository;
import com.lcwd.hotel.HotelService.Service.UserServiceInterface;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class hotelserviceImpl implements UserServiceInterface {

    private HotelRespository hotelRespository;

    public hotelserviceImpl(HotelRespository hotelRespository) {
        this.hotelRespository = hotelRespository;
    }

    @Override
    public Hotel create(Hotel hotel) {
        return hotelRespository.save(hotel) ;
    }

    @Override
    public List<Hotel> getAll() {
        return hotelRespository.findAll();
    }

    @Override
    public Hotel get(String id) {
        return hotelRespository.findById(id).orElseThrow(()->new ResourceNotFoundException("resource not found exception"));
    }
}
