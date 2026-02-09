package com.lcwd.hotel.HotelService.Exception;

public class ResourceNotFoundException extends RuntimeException{

    public ResourceNotFoundException(){
        super("element is not found then throw exception");
    }

    public ResourceNotFoundException(String message){
        super(message);
    }
}
