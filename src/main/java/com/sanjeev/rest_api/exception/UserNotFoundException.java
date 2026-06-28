package com.sanjeev.rest_api.exception;

public class UserNotFoundException extends RuntimeException {

    public UserNotFoundException(String id) {
        super("User with id '" + id + "' was not found.");
    }

}