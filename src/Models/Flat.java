package Models;

public class Flat extends AccommodationUnit {

    public Flat(int unitId,
                String unitName,
                int capacity,
                int occupiedCount) {

        super(unitId, unitName, capacity, occupiedCount);
    }

    @Override
    public void displayInfo() {

        System.out.println(
                "FLAT -> " +
                unitName +
                " | Capacity: " + capacity +
                " | Occupied: " + occupiedCount
        );
    }
}