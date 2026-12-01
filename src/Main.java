public static void main(String[] args) {

    //create an object of afm field and give them the correct type
    User user = new User("Babis","Tsagkalidis",123456789,1L,BigDecimal.valueOf(200000),false);
    System.out.println("Welcome το Lab01");
    //create object of the class
    UserTaxCalculationsService userTaxCalculationsService = new UserTaxCalculationsService();
    //call method
    BigDecimal monthlyCalculation = userTaxCalculationsService.monthlyIncomeCalculation(user);

    user.taxDeduction(0.25);
    System.out.println("--------------------------------------------------");
    System.out.println(user);
    System.out.println("Yearly Income After Taxes: "+ user.getYearlyIncome());
    System.out.println(monthlyCalculation);
}





