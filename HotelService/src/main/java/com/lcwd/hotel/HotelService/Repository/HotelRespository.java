package com.lcwd.hotel.HotelService.Repository;

import com.lcwd.hotel.HotelService.Entity.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public interface HotelRespository extends JpaRepository<Hotel,String>{
}
