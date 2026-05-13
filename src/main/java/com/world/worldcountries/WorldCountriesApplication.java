package com.world.worldcountries;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;

@SpringBootApplication
@OpenAPIDefinition(
    info = @io.swagger.v3.oas.annotations.info.Info(
        title = "World Countries API",
        version = "1.0",
        description = "API for retrieving information about world countries"
    )
)
public class WorldCountriesApplication {

    public static void main(String[] args) {
        SpringApplication.run(WorldCountriesApplication.class, args);
    }

}
