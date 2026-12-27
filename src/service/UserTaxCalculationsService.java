package service;

import domain.User;
import repository.UserTaxesCalculationRepository;
import java.math.BigDecimal;
import java.util.*;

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

    //TODO private method which is only calculate yearly net salary, with  input monthly net salary

    //TODO add every of 12 salary month in an Array and return these Array, 1000 euro salary

    // TODO: Store the salary for each of the 12 months
    //null
    //ExceptionOutOfBounds
    public long[] getSalaryArray() {
        long[] salaries = new long[12];

        for (int i = 0; i < salaries.length; i++) {
            salaries[i] = 1000;
        }

        return salaries;
    }

    //TODO add every of 12 salary month in an List and return these List, 1000 euro salary //dilwnw lista.
    //for each
    public List<Long> getSalaryList(){
        Long salary = 1000L;

        List<Long> salaryList = new ArrayList<>();
        salaryList.add(salary);
        salaryList.add(salary);
        salaryList.add(salary);
        salaryList.add(salary);
        salaryList.add(salary);
        salaryList.add(salary);
        salaryList.add(salary);
        salaryList.add(salary);
        salaryList.add(salary);
        salaryList.add(salary);
        return salaryList;
    }

    //TODO add first 5 salaries into a list(long or Long) and for each object of the list add half of the salary and return the new List. etc salary





    //how to initialize arrays
    private void initializeArry(){
        int Array[] = new int[3];
        int [] intArray = new int[3];
        int [] Arrayy = new int[]{1,2,3};
        //most common mistake, outOfBoundException
    }
    //sequence and duplicates
    //not allowed nulls
    private String[] initializeStringArray(){
        String[] names = new String[3];
        names[0] = "Babis";
        names[1] = "Babis1";
        names[2] = "Babis2";
        System.out.println(names[0]);
        for (int i=0; i<names.length; i++){
            System.out.println(names[i]);
        }

        for (String name : names){
            System.out.println(name);
        }

        return names;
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

        List<List<Integer>> group = List.of(List.of(1,2),List.of(3),List.of(4,5));
        //one in many out, [1,2,3,4,5]
        System.out.println(group.stream().flatMap(List::stream).toList());
        //[2,1,2]
        System.out.println(group.stream().map(List::size).toList());
        //[[1, 2], [3], [4, 5]]
        group.stream().map(List::stream).toList();

        return list;
    }
    //no sequence and duplicates
    public Set<String> testSet(){
        Set<String> set = new HashSet<>();
        set.add("Football");
        set.add("Basketball");
        set.add("Tennis");
        set.add("Football");
        //system out printlnonly basketball, tennis and football.
        return set;

    }


    //Map<Integer,String>
    public Map<Integer,String> mapTest(){
        Map<Integer,String> map = new HashMap<>();
        //no allowed duplicates keys, allowed duplicates values
        map.put(1,"Football");
        map.put(2,"Basketball");
        map.put(3,"Tennis");
        map.put(4,"Football");
        for(Map.Entry<Integer,String> entry : map.entrySet()){
            System.out.println(entry.getValue());
            System.out.println(entry.getKey());
        }
        return map;
    }
//
//    for (int i = 0; i < salary.size(); i++) {
//        salary.set(i, salary.get(i) + (monthlyNetSalary / 2));
//    }

//    public List<Long> addHalfOfTheSalary(User user){
//        Long monthlyNetSalary = this.monthlyIncomeCalculation(user).longValue();
//        List<Long> salary = new ArrayList<>();
//        salary.add(monthlyNetSalary);
//        salary.add(monthlyNetSalary);
//        salary.add(monthlyNetSalary);
//        salary.add(monthlyNetSalary);
//        salary.add(monthlyNetSalary);
//        List<Long> addHalfSalary = new ArrayList<>();
//        for(Long monthlySalary : salary) {
//            addHalfSalary.add(monthlySalary + (monthlyNetSalary/2));
//        }
//        return addHalfSalary;
//    }
}


