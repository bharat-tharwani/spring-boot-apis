package com.example.demo;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Component;
import jakarta.annotation.PostConstruct;
import com.demo.schemas.Currency;
import com.demo.schemas.Country;

@Component
public class CountryRepository {

    private static final Map<String, Country> countries = new HashMap<>();

    @PostConstruct
    public void initData() {
        Country india = new Country();
        india.setName("India");
        india.setCapital("New Delhi");
        india.setCurrency(Currency.INR);
        india.setPopulation(1400000000);

        countries.put(india.getName(), india);
    }

    public Country findCountry(String name) {
        return countries.get(name);
    }
}
