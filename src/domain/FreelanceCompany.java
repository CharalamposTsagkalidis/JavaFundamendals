package domain;

import java.math.BigDecimal;

public class FreelanceCompany extends User{
    private Long id;
    private String companyName;
    private Long revenue;
    private Integer companyAfm;
    private Debts debts;

    public FreelanceCompany() {}

    public FreelanceCompany(String name,String surname,Integer afm,Long userId,BigDecimal yearlyIncome,boolean taxFree,Long id, String companyName, Long revenue, Integer companyAfm) {
        //super();
        //super(name, surname, afm,userId,yearlyIncome,taxFree);
        //this();
        this.id = id;
        this.companyName = companyName;
        this.revenue = revenue;
        this.companyAfm = companyAfm;
    }

    public FreelanceCompany(Long privateSectorTickets){
        this.debts =  new Debts(privateSectorTickets);
    }

    public FreelanceCompany(String companyName)
    {
        this.companyName = companyName;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCompanyName() {
        return companyName;
    }
    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }
    public Long getRevenue() {
        return revenue;
    }
    public void setRevenue(Long revenue) {
        this.revenue = revenue;
    }

    public Integer getCompanyAfm() {
        return companyAfm;
    }
    public void setCompanyAfm(Integer companyAfm) {
        this.companyAfm = companyAfm;
    }

 @Override
    public void addCountryExtraTaxes(Integer yearlyIncome){
        if(yearlyIncome < 10000 ) return;
        if(yearlyIncome == 10000) yearlyIncome = yearlyIncome * 10000;
     double extraTaxes = yearlyIncome * (0.25 + 0.1);
 }

}
