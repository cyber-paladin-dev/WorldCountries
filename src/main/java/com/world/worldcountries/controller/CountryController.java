package com.world.worldcountries.controller;

import com.world.worldcountries.datatypeobject.CityType;
import com.world.worldcountries.datatypeobject.CountryType;
import com.world.worldcountries.service.CityService;
import com.world.worldcountries.service.CountryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/countries")
@RequiredArgsConstructor
@Tag(name = "Countries", description = "Country management APIs")
public class CountryController {

    private final CountryService countryService;
    private final CityService cityService;

    @Operation(summary = "Get all countries")
    @GetMapping
    public ResponseEntity<List<CountryType>> getAllCountries() {
        return ResponseEntity.ok(countryService.getAll());
    }

    @Operation(summary = "Get cities by country with pagination")
    @GetMapping("/{countryId}/cities")
    public ResponseEntity<Page<CityType>> getCitiesByCountry(
            @PathVariable Long countryId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(
                cityService.getCitiesByCountry(countryId, pageable));
    }
}