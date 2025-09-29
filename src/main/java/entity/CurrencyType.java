package entity;

import jakarta.persistence.*;

@Entity
@Table(name = "currency")

public class CurrencyType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String abbreviation;
    private String name;
    @Column(name = "rate")
    private double rateToEur;

    public CurrencyType(String abbrevation, String name, double toEurRate) {
        this.abbreviation = abbrevation;
        this.name = name;
        this.rateToEur = toEurRate;
    }

    public CurrencyType() {
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getRateToEur() {
        return this.rateToEur;
    }

    public void setRateToEur(double rateToEur) {
        this.rateToEur = rateToEur;
    }

    public String getAbbrevation() {
        return this.abbreviation;
    }

    public void setAbbreviation(String abbreviation) {
        this.abbreviation = abbreviation;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return this.abbreviation;
    }


}
