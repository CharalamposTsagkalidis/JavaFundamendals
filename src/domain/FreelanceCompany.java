package domain;

public class FreelanceCompany extends User{
    private Long id;
    private String companyName;
    private Long revenue;
    private Integer companyAfm;

    public FreelanceCompany() {}

    public FreelanceCompany(Long id, String companyName, Long revenue, Integer companyAfm) {
        super();
        this.id = id;
        this.companyName = companyName;
        this.revenue = revenue;
        this.companyAfm = companyAfm;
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
}
