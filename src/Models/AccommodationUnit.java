package Models;

public abstract class AccommodationUnit {

    protected int unitId;
    protected String unitName;
    protected int capacity;
    protected int occupiedCount;

    // CONSTRUCTOR
    public AccommodationUnit(int unitId,
                             String unitName,
                             int capacity,
                             int occupiedCount) {

        this.unitId = unitId;
        this.unitName = unitName;
        this.capacity = capacity;
        this.occupiedCount = occupiedCount;
    }

    // GETTERS
    public int getUnitId() {
        return unitId;
    }

    public String getUnitName() {
        return unitName;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getOccupiedCount() {
        return occupiedCount;
    }

    // ABSTRACT METHOD
    public abstract void displayInfo();
}