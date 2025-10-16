package com.bookhub.catalog.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDate;

public class AuthorUpdateRequest {
    @NotBlank(message = "name boş olamaz")
    private String name;
    private String bio;
    @JsonFormat(pattern = "yyyy-MM-dd")
    @PastOrPresent(message = "birthDate gelecekte olamaz")
    private LocalDate birthDate;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }
    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }
}
