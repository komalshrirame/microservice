package com.lcwd.user.service.UserService.External.service;


import com.lcwd.user.service.UserService.Entity.Hotel;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name ="HOTELSERVICE")
public interface HotelService {

    @GetMapping("/Hotel/hotelId/{hotelId}")
    Hotel getHotel(@PathVariable("hotelId") String hotelId);
}
