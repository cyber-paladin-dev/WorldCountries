package com.world.worldcountries.utils;

import com.world.worldcountries.model.City;
import com.world.worldcountries.model.Country;
import com.world.worldcountries.repository.CityRepository;
import com.world.worldcountries.repository.CountryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class InitiateData implements CommandLineRunner {

    private final CountryRepository countryRepo;
    private final CityRepository cityRepo;

    @Override
    public void run(String... args) {

        Country luxembourg = new Country(null, "Luxembourg", null);
        Country france = new Country(null, "France", null);
        Country germany = new Country(null, "Germany", null);
        Country netherlands = new Country(null, "Netherlands", null);
        Country belgium = new Country(null, "Belgium", null);

        countryRepo.saveAll(List.of(luxembourg, france, germany, netherlands, belgium));

        cityRepo.saveAll(List.of(
                new City(null, "Luxembourg City", 145000, "1001", "Capital of Luxembourg", luxembourg),
                new City(null, "Esch-sur-Alzette", 31000, "4001", "Second largest city", luxembourg),
                new City(null, "Differdange", 25400, "4501", "Industrial city", luxembourg),
                new City(null, "Paris", 2109488, "75001", "Capital of France", france),
                new City(null, "Amsterdam", 515000, "69001", "Capital city of Netherlands", netherlands),
                new City(null, "Berlin", 3645045, "10115", "Capital of Germany", germany),
                new City(null, "Hamburg", 1472034, "80331", "City in Germany", germany),
                new City(null, "Brussels", 46858, "19300", "Capital of Belgium", belgium),
                new City(null, "Bruges", 43558, "15300", "City of Belgium", belgium)
        ));
    }
}