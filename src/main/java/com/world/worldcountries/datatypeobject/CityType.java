package com.world.worldcountries.datatypeobject;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CityType {
    private Long id;
    private String name;
    private Integer population;
    private String zipCode;
    private String description;
    private Long countryId;
    private String countryName;
}