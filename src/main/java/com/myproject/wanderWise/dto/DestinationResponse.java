package com.myproject.wanderWise.dto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DestinationResponse {
    private Long id;
    private String name;
    private String country;
    private String state;
    private String description;
    private String bestSeason;
    private Double averageBudget;
    private String currency;
    private Boolean visaRequired;
}