package domain;

import java.math.BigDecimal;

public class User {

    private String surname;
    //Strings can be null
    private String name ="";
    //Usually we use for smaller numbers
    private Integer afm ;
    private int afm1;

    //Why Long and not long;
    // Usually for bigger numbers, etc normally for id's since ID can be 123456789
    private Long id;
    //most big number in java, we use them in economic sector
    //When we need exact calculations
    private BigDecimal yearlyIncome = BigDecimal.valueOf(200000);
    // why boolean and not Boolean;
    private boolean taxFree;
    private Boolean taxFree1;

    public User() {}

    public User(String name, String surname, Integer afm, Long id, BigDecimal yearlyIncome, boolean taxFree){
        this.name = name;
        this.surname = surname;
        this.afm = afm;
        this.id = id;
        this.yearlyIncome = yearlyIncome;
        this.taxFree = taxFree;
    }

    public User(String name){
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public String newString(){
        return "test";
    }

    public Long newLong(){
        return 0L;
    }

    public Integer newInteger(){
        return 1;
    }

    public User newUser(){
    return newUser();
        }

    public String getSurname() {
        return surname;
    }
    public void setSurname(String surname) {
        this.surname = surname;
    }


    public Integer getAfm() {
        return afm;
    }
    public void setAfm(Integer afm) {
        this.afm = afm;
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public BigDecimal getYearlyIncome() {
        return yearlyIncome;
    }
    public void setPrice(BigDecimal yearlyIncome) {
        this.yearlyIncome = yearlyIncome;
    }
    public boolean isTaxFree() {
        return taxFree;
    }
    public void setTaxFree(boolean taxFree) {
        this.taxFree = taxFree;
    }

    public void taxDeduction(double tax){
        if(tax == 0) return;
        yearlyIncome = BigDecimal.valueOf(this.yearlyIncome.doubleValue() * tax);
    }

    public void addCountryExtraTaxes(Integer yearlyIncome){
        if(yearlyIncome < 10000 ) return;
        double addCountryExtraTaxes = yearlyIncome * (0.25 + 0.1);
    }
    //overloading
    public Integer subtrackPension(Integer yearlyIncome) {
        return yearlyIncome - 100;
    }
    //overloading
    public Integer subtrackPension(Integer yearlyIncome, Integer pension){
        return yearlyIncome - 100;
    }

    public Integer addRefund(Integer yearlyIncome) {
        return yearlyIncome + 100;
    }



    //    @Override
//    public String toString() {
//        return "User{" +
//                "firstName='" + name + '\'' +
//                ", lastName='" + surname + '\'' +
//                ", afm=" + afm +
//                ", id=" + id +
//                ", yearly" + yearlyIncome +
//                ", taxFree" + taxFree +
//                '}';
//    }

}
