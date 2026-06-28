package com.sanjeev.rest_api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import lombok.Data;

@Data
public class UserPatchRequest {

    private String firstName;

    private String lastName;

    @Email
    private String email;

    @Min(18)
    private Integer age;

}