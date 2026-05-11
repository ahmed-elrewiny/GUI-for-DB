package rentalsystem.model;
import java.math.BigDecimal;
/**
 * Represents a contractor entity.
 */
public class Contractor {
    private int contractorId;
    private String companyName;
    private BigDecimal creditLimit;

    public Contractor() {
    }

    public Contractor(int contractorId, String companyName, BigDecimal creditLimit) {
        this.contractorId = contractorId;
        this.companyName = companyName;
        this.creditLimit = creditLimit;
    }

    public int getContractorId() {
        return contractorId;
    }

    public void setContractorId(int contractorId) {
        this.contractorId = contractorId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public BigDecimal getCreditLimit() {
        return creditLimit;
    }

    public void setCreditLimit(BigDecimal creditLimit) {
        this.creditLimit = creditLimit;
    }
}