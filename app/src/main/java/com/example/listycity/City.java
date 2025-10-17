package com.example.listycity;

/**
 * Immutable value object representing a city and its province/state.
 * <p>
 * Natural ordering is by city name (ascending).
 */
public class City implements Comparable<City> {
    /** City name (e.g., "Edmonton"). */
    private String city;
    /** Province or state name (e.g., "Alberta"). */
    private String province;

    /**
     * Constructs a City.
     * @param city     the city name
     * @param province the province/state name
     */
    City(String city, String province){
        this.city = city;
        this.province = province;
    }

    /**
     * @return the city name
     */
    String getCityName(){ return this.city; }

    /**
     * @return the province/state name
     */
    String getProvinceName(){ return this.province; }

    /**
     * Compares this city to another by city name (lexicographic).
     * @param other the other city
     * @return a negative/zero/positive value if this city name is
     *         less than/equal to/greater than the other's
     */
    @Override
    public int compareTo(City other) {
        return this.city.compareTo(other.getCityName());
    }

    /**
     * Two cities are equal if both their city and province names are equal.
     * @param o the other object
     * @return true if equal by value, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof City)) return false;
        City c = (City) o;
        return city.equals(c.city) && province.equals(c.province);
    }

    /**
     * Hash code consistent with {@link #equals(Object)}.
     * @return hash code for this city
     */
    @Override
    public int hashCode() {
        return 31 * city.hashCode() + province.hashCode();
    }
}
