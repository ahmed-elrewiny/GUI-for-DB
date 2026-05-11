package rentalsystem.model;

/**
 * Represents an equipment entity.
 */
public class Equipment {
    private int equipmentId;
    private int yardId;
    private String model;
    private int enginePower;
    private double pricePerHour;
    private String status;

    public Equipment() {
    }

    public Equipment(int equipmentId, int yardId, String model, int enginePower, double pricePerHour, String status) {
        this.equipmentId = equipmentId;
        this.yardId = yardId;
        this.model = model;
        this.enginePower = enginePower;
        this.pricePerHour = pricePerHour;
        this.status = status;
    }

    public int getEquipmentId() {
        return equipmentId;
    }

    public void setEquipmentId(int equipmentId) {
        this.equipmentId = equipmentId;
    }

    public int getYardId() {
        return yardId;
    }

    public void setYardId(int yardId) {
        this.yardId = yardId;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getEnginePower() {
        return enginePower;
    }

    public void setEnginePower(int enginePower) {
        this.enginePower = enginePower;
    }

    public double getPricePerHour() {
        return pricePerHour;
    }

    public void setPricePerHour(double pricePerHour) {
        this.pricePerHour = pricePerHour;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}