package com.lcwd.rating.RatingService.Exception;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException() {
        super("resourceis not found in exception");
    }


}
