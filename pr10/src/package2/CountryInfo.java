package package2;

public class CountryInfo {
    private String name;
    private String capital;
    private String population;

    public CountryInfo(String name, String capital, String population) {
        this.name = name;
        this.capital = capital;
        this.population = population;
    }

    public String getName() {
        return name;
    }

    public String getCapital() {
        return capital;
    }

    public String getPopulation() {
        return population;
    }

    @Override
    public String toString() {
        return "Страна: " + name + ", Столица: " + capital + ", Население: " + population;
    }
}
