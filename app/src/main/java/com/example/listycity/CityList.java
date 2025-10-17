package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Keeps track of a list of {@link City} objects.
 */
public class CityList {

    /** Backing store for cities. */
    private final List<City> cities = new ArrayList<>();

    /**
     * Adds a city to the list if it does not already exist.
     *
     * @param city the city to add
     * @throws IllegalArgumentException if the city is already present
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException("City already exists: " + city.getCityName());
        }
        cities.add(city);
    }

    /**
     * Returns a sorted copy of the cities list (sorted by city name).
     *
     * @return a new list containing all cities in ascending order
     */
    public List<City> getCities() {
        List<City> list = new ArrayList<>(cities); // don’t expose internal list
        Collections.sort(list);                    // City implements Comparable<City>
        return list;
    }

    /**
     * Returns whether the given city exists in the list.
     *
     * @param city the city to check
     * @return true if present, false otherwise
     */
    public boolean hasCity(City city) {
        return cities.contains(city);
    }

    /**
     * Removes the given city if present; otherwise throws.
     *
     * @param city the city to remove
     * @throws IllegalArgumentException if the city is not in the list
     */
    public void delete(City city) {
        if (!cities.contains(city)) {
            throw new IllegalArgumentException("City not found: " + city.getCityName());
        }
        cities.remove(city);
    }

    /**
     * Returns the number of cities in the list.
     *
     * @return count of cities
     */
    public int countCities() {
        return cities.size();
    }
}
