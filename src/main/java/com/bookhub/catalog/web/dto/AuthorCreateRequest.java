package com.bookhub.catalog.web.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.PastOrPresent;

import java.time.LocalDate;

public class AuthorCreateRequest {

    @NotBlank(message = "name shouldn't be empty")
    private String name;

    private String bio;

    @PastOrPresent(message = "birthDate gelecekte olamaz")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate birthDate;



    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public LocalDate getBirthDate() {
        return birthDate;
    }
    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }
    public String getBio() {
        return bio;
    }
    public void setBio(String bio) {
        this.bio = bio;
    }
}
