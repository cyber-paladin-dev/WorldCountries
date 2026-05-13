package com.world.worldcountries.controller;

import org.springframework.beans.factory.annotation.Autowired;

import com.world.worldcountries.datatypeobject.CityType;
import com.world.worldcountries.service.CityService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/cities")
@RequiredArgsConstructor
@Tag(name = "Cities", description = "City management APIs")
public class CityController {

    @Autowired
    private CityService cityService;

    @Operation(summary = "Get city details by ID")
    @GetMapping("/{cityId}")
    public ResponseEntity<CityType> getCityById(
            @PathVariable Long cityId) {
        return cityService.getCityById(cityId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}