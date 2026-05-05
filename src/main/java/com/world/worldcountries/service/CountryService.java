package com.world.worldcountries.service;

import com.world.worldcountries.datatypeobject.CountryType;
import com.world.worldcountries.model.Country;
import com.world.worldcountries.repository.CountryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CountryService {

    private final CountryRepository repo;

    public List<CountryType> getAll() {
        return repo.findAll().stream()
                .map(c -> new CountryType(c.getId(), c.getName()))
                .collect(Collectors.toList());
    }

    public Optional<Country> findById(Long id) {
        return repo.findById(id);
    }

    public Country save(Country country) {
        return repo.save(country);
    }
}