package com.thomas.real_estate_applications.common;

public  class ResourceNotFoundException extends RuntimeException{
    public ResourceNotFoundException (String message) {
        super(message);
    }
}