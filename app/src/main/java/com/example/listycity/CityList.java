package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This is a class that keeps a list of city objects
 */
public class CityList {
    private List<City>cities = new ArrayList<>();

    /**
     * This adds a city to the list if the city does not exist
     * @param city
     * this is a candidate city to add
     */
    public void add(City city){
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * This returns a sorted list of cities
     * @return
     *  Return the sorted list
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }


    /**
     *
     * @param one
     * @param two
     * @return
     *  returns the boolean of the comparison of the two cities/provinces
     */
    private boolean same(City one, City two) {
        return one.getCityName().equals(two.getCityName())
                && one.getProvinceName().equals(two.getProvinceName());
    }

    /**
     *
     * @param city
     * @return
     *  returns true if the city exists
     */
    public boolean hasCity(City city) {
        for (City city1 : cities) {
            if (same(city1, city)) return true;
        }
        return false;
    }

    /**
     *
     * @param city
     * checks if city is in list, and removes if true, or throw exception
     */
    public void delete(City city) {
        for (int i = 0; i < cities.size(); i++) {
            if (same(cities.get(i), city)) {
                cities.remove(i);
                return;
            }
        }
        throw new IllegalArgumentException();
    }

    /**
     * counts list of cities
     * @return
     *  Returns int of list of cities
     */
    public int countCities() {
        return cities.size();
    }

}