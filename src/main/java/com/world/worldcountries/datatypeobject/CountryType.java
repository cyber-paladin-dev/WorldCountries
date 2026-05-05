package com.world.worldcountries.datatypeobject;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CountryType {
    private Long id;
    private String name;
}