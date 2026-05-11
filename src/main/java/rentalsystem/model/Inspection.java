package rentalsystem.model;

import java.time.LocalDate;

/**
 * Represents an inspection entity.
 */
public class Inspection {
    private int inspectionId;
    private int contractId;
    private int equipmentId;
    private LocalDate inspectionDate;
    private String inspectionType;
    private String checklistStatus;
    private String maintenancePerformed;

    public Inspection() {
    }

    public Inspection(int inspectionId, int contractId, int equipmentId, LocalDate inspectionDate,
            String inspectionType, String checklistStatus, String maintenancePerformed) {
        this.inspectionId = inspectionId;
        this.contractId = contractId;
        this.equipmentId = equipmentId;
        this.inspectionDate = inspectionDate;
        this.inspectionType = inspectionType;
        this.checklistStatus = checklistStatus;
        this.maintenancePerformed = maintenancePerformed;
    }

    public int getInspectionId() {
        return inspectionId;
    }

    public void setInspectionId(int inspectionId) {
        this.inspectionId = inspectionId;
    }

    public int getContractId() {
        return contractId;
    }

    public void setContractId(int contractId) {
        this.contractId = contractId;
    }

    public int getEquipmentId() {
        return equipmentId;
    }

    public void setEquipmentId(int equipmentId) {
        this.equipmentId = equipmentId;
    }

    public LocalDate getInspectionDate() {
        return inspectionDate;
    }

    public void setInspectionDate(LocalDate inspectionDate) {
        this.inspectionDate = inspectionDate;
    }

    public String getInspectionType() {
        return inspectionType;
    }

    public void setInspectionType(String inspectionType) {
        this.inspectionType = inspectionType;
    }

    public String getChecklistStatus() {
        return checklistStatus;
    }

    public void setChecklistStatus(String checklistStatus) {
        this.checklistStatus = checklistStatus;
    }

    public String getMaintenancePerformed() {
        return maintenancePerformed;
    }

    public void setMaintenancePerformed(String maintenancePerformed) {
        this.maintenancePerformed = maintenancePerformed;
    }
}