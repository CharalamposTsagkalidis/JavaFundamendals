package repository;

public class UserTaRepositoryImpl implements  UserTaxesCalculationRepository {
    @Override
    public double calculateCompanyNetYearlyIncome(double grossYearlyIncome) {
        double companyNetYearlyIncome = grossYearlyIncome * 0.25;
        if(companyNetYearlyIncome < 10000) {
            return companyNetYearlyIncome;
        }
        return companyNetYearlyIncome * 0.20;
    }
}
