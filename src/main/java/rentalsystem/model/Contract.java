package rentalsystem.model;

import java.time.LocalDate;

/**
 * Represents a rental contract entity.
 */
public class Contract {
    private int contractId;
    private int contractorId;
    private LocalDate startDate;
    private LocalDate endDate;

    public Contract() {
    }

    public Contract(int contractId, int contractorId, LocalDate startDate, LocalDate endDate) {
        this.contractId = contractId;
        this.contractorId = contractorId;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public int getContractId() {
        return contractId;
    }

    public void setContractId(int contractId) {
        this.contractId = contractId;
    }

    public int getContractorId() {
        return contractorId;
    }

    public void setContractorId(int contractorId) {
        this.contractorId = contractorId;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
}