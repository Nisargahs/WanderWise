package com.myproject.wanderWise.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DestinationRequest {
    @NotBlank
    private String name;
    @NotBlank
    private String country;
    private String state;
    private String description;
    private String bestSeason;
    @Positive
    private Double averageBudget;
    private String currency;
    @NotNull
    private Boolean visaRequired;
}
