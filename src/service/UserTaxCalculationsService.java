package service;

import domain.User;
import repository.UserTaRepositoryImpl;
import repository.UserTaxesCalculationRepository;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class UserTaxCalculationsService{

    private final UserTaxesCalculationRepository userTaxesCalculationRepository;

    public  UserTaxCalculationsService(UserTaxesCalculationRepository userTaxesCalculationRepository) {
        this.userTaxesCalculationRepository = userTaxesCalculationRepository;
    }

    public double getUserYearlyIncome(double netYearlyIncome){
        return this.userTaxesCalculationRepository.calculateCompanyNetYearlyIncome(netYearlyIncome);
    }

    public BigDecimal monthlyIncomeCalculation(User user){
        BigDecimal netYearlyIncome = user.getYearlyIncome();
        //calculate net monthly income
        long netMonthlyIncome = netYearlyIncome.longValue()/12;

        System.out.println("yearlyIncome: " + netYearlyIncome);
        return BigDecimal.valueOf(netMonthlyIncome);
    }

    //TODO private method calculates and return income after taxes-25%
    //income 20000
    //taxes 25%

    //TODO public method that calculates and return bonus + after taxes income
    public BigDecimal netMonthlyBonusIncome(User user){
        BigDecimal monthlyIncome = monthlyIncomeCalculation(user);
        BigDecimal bonus = BigDecimal.valueOf(0.25);
        BigDecimal netMonthlyIncomeBonusCalculation = BigDecimal.valueOf(monthlyIncome.longValue() * bonus.longValue());
        BigDecimal netMonthlyIncomePlusBonus = netMonthlyIncomeBonusCalculation.add(monthlyIncome);
        return netMonthlyIncomePlusBonus;
    }


    //TODO public method check if yearlyIncome is up to 60000 or not and adding a redflag


    //how to initialize arrays
    private void initializeArry(){
        int Array[] = new int[3];
        int [] intArray = new int[3];
        int [] Arrayy = new int[]{1,2,3};
        //most common mistake, outOfBoundException
    }

    public List<Long> getNetMonthlyIncome(User user){
        List<Long> list = new ArrayList<>();
        list.add(1000L);
        list.add(1000L);
        list.add(1000L);
        List<Long> list2 = new ArrayList<>();
        //java streams
        list.stream().filter(value -> value > 1000).forEach(list2::add);
        //does not accept not values, safe threading
        List<Long> immutableList = List.of(1L,2L);

        return list;
    }

}


