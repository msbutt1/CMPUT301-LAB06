package com.example.listycity;
/**
 * Represents a city and its corresponding province.
 * This class provides methods to retrieve the city and province names.
 */

public class City implements Comparable{

    /**
     * The name of the city.
     */

    private String city;
    /**
     * The name of the province where the city is located.
     */

    private String province;

    /**
     * Constructs a new City object with the specified city and province names.
     *
     * @param city     the name of the city
     * @param province the name of the province
     */

    public City(String city, String province){
        this.city = city;
        this.province = province;
    }

    /**
     * Returns the name of the city.
     *
     * @return the city name
     */

    String getCityName(){
        return this.city;
    }

    /**
     * Returns the name of the province.
     *
     * @return the province name
     */

    String getProvinceName(){
        return this.province;
    }

    @Override
    public int compareTo(Object o) {
        City city = (City) o;
        return this.city.compareTo(city.getCityName()); // this.city refers to the city name
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        City cityObj = (City) obj;
        return city.equals(cityObj.city) && province.equals(cityObj.province);
    }

    @Override
    public int hashCode() {
        return city.hashCode() + province.hashCode();
    }
}


