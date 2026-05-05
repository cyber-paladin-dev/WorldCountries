package com.world.worldcountries.service;

import com.world.worldcountries.datatypeobject.CityType;
import com.world.worldcountries.model.City;
import com.world.worldcountries.repository.CityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CityService {

    private final CityRepository repo;

    public Page<CityType> getCitiesByCountry(Long countryId, Pageable pageable) {
        return repo.findByCountryId(countryId, pageable)
                .map(city -> new CityType(
                        city.getId(),
                        city.getName(),
                        city.getPopulation(),
                        city.getZipCode(),
                        city.getDescription(),
                        city.getCountry().getId(),
                        city.getCountry().getName()
                ));
    }

    public Optional<CityType> getCityById(Long id) {
        return repo.findById(id)
                .map(city -> new CityType(
                        city.getId(),
                        city.getName(),
                        city.getPopulation(),
                        city.getZipCode(),
                        city.getDescription(),
                        city.getCountry().getId(),
                        city.getCountry().getName()
                ));
    }

    public City save(City city) {
        return repo.save(city);
    }
}