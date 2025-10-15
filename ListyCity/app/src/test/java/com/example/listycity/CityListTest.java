package com.example.listycity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import com.example.listycity.City;
import com.example.listycity.CityList;

class CityListTest {

    private CityList mockCityList() {
        CityList cityList = new CityList();
        cityList.add(mockCity());
        return cityList;
    }

    private City mockCity() {
        return new City("Edmonton", "Alberta");
    }

    @Test
    void testAdd() {
        CityList cityList = mockCityList();

        assertEquals(1, cityList.getCities().size());

        City city = new City("Regina", "Saskatchewan");
        cityList.add(city);

        assertEquals(2, cityList.getCities().size());
        assertTrue(cityList.getCities().contains(city));
    }

    @Test
    void testAddException() {
        CityList cityList = mockCityList();

        City city = new City("Yellowknife", "Northwest Territories");
        cityList.add(city);

        assertThrows(IllegalArgumentException.class, () -> {
            cityList.add(city);
        });
    }

    @Test
    void testGetCities() {
        CityList cityList = mockCityList();

        assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));

        City city = new City("Charlottetown", "Prince Edward Island");
        cityList.add(city);

        assertEquals(0, city.compareTo(cityList.getCities().get(0)));
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(1)));
    }





    @Test
    public void testDeleteCityRemovesIt() {
        CityList cityList = new CityList();
        City edmonton = new City("Edmonton", "Alberta");
        cityList.add(edmonton);

        assertEquals(1, cityList.countCities());
        cityList.delete(edmonton);
        assertEquals(0, cityList.countCities());
    }

    @Test
    public void testDeleteCityThrowsExceptionIfNotPresent() {
        CityList cityList = new CityList();
        City calgary = new City("Calgary", "Alberta");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            cityList.delete(calgary);
        });

        String expectedMessage = "City not found in the list.";
        String actualMessage = exception.getMessage();
        assertEquals(expectedMessage, actualMessage);
    }

    @Test
    public void testCountCitiesIsAccurate() {
        CityList cityList = new CityList();
        City toronto = new City("Toronto", "Ontario");
        City vancouver = new City("Vancouver", "British Columbia");

        cityList.add(toronto);
        cityList.add(vancouver);

        assertEquals(2, cityList.countCities());

        cityList.delete(new City("Toronto", "Ontario")); // Now works because equals() is overridden
        assertEquals(1, cityList.countCities());
    }


}
