import domain.FreelanceCompany;
import domain.User;
import repository.UserTaRepositoryImpl;
import repository.UserTaxesCalculationRepository;
import service.UserTaxCalculationsService;

public static void main(String[] args) {

    //create an object of afm field and give them the correct type
    User user = new User("Babis","Tsagkalidis",123456789,1L,BigDecimal.valueOf(200000),false);
    System.out.println("Welcome το Lab01");
    //create an object of repository
    UserTaRepositoryImpl taxImplemantion = new UserTaRepositoryImpl();
    //create object of the class
    UserTaxCalculationsService userTaxCalculationsService = new UserTaxCalculationsService(taxImplemantion);
    //call method
    BigDecimal monthlyCalculation = userTaxCalculationsService.monthlyIncomeCalculation(user);

    FreelanceCompany company = new FreelanceCompany();
    company.setSurname("Inheritence from Company");

    user.taxDeduction(0.25);
    System.out.println("--------------------------------------------------");
    System.out.println(user);
    System.out.println("Yearly Income After Taxes: "+ user.getYearlyIncome());
    System.out.println(monthlyCalculation);
    System.out.println("------------------------------------------------");
    System.out.println(company.getSurname());
    System.out.println("-------------------------------------------------");
    System.out.println("Calculation of User tax:  "+ userTaxCalculationsService.getUserYearlyIncome(25000));
}





