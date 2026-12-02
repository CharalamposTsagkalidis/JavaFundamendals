package domain;

public class Debts
{
    private Long id;
    private Long amountOfTrafficTickets;
    private Long amountPublicSectorTickets;
    private Long amountPrivateSectorTickets;

    public Debts(){}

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

}
