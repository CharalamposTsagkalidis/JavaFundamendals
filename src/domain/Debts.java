package domain;

import java.math.BigDecimal;

public class Debts extends FreelanceCompany
{
    private Long id;
    private Long amountOfTrafficTickets;
    private Long amountPublicSectorTickets;
    private Long amountPrivateSectorTickets;

    public Debts(){}

    public Debts(Long amountPrivateSectorTickets){
        this.amountOfTrafficTickets = amountPrivateSectorTickets;
    }

    public  Long getId()
    {
        return id;
    }
    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getAmountOfTrafficTickets()
    {
        return amountOfTrafficTickets;
    }

    public void setAmountOfTrafficTickets(Long amountOfTrafficTickets){
        this.amountOfTrafficTickets = amountOfTrafficTickets;
    }

    public Long getAmountPublicSectorTickets()
    {
        return amountPublicSectorTickets;
    }

    public Long getAmountPrivateSectorTickets()
    {
        return amountPrivateSectorTickets;
    }

    public void setAmountPublicSectorTickets(Long amountPublicSectorTickets){
        this.amountPublicSectorTickets = amountPublicSectorTickets;
    }

    public void setAmountPrivateSectorTickets(Long amountPrivateSectorTickets){
        this.amountPrivateSectorTickets = amountPrivateSectorTickets;
    }

    @Override
    public void addCountryExtraTaxes(Integer yearlyIncome) {
        // Execute FreelanceCompany's implementation
         super.addCountryExtraTaxes(yearlyIncome);
         if(yearlyIncome < 50000) yearlyIncome = yearlyIncome + 1200;
    }

}
