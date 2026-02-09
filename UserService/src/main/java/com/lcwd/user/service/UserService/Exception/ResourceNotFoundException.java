package com.lcwd.user.service.UserService.Exception;

public class ResourceNotFoundException extends RuntimeException{

    public ResourceNotFoundException(){
        super("resource not found on server");
    }
    public  ResourceNotFoundException(String mesage){
        super(mesage);
    }

}
