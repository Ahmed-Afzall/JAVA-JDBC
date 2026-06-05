package Models;

public class Villa extends AccommodationUnit {

    public Villa(int unitId,
                 String unitName,
                 int capacity,
                 int occupiedCount) {

        super(unitId, unitName, capacity, occupiedCount);
    }

    @Override
    public void displayInfo() {

        System.out.println(
                "VILLA -> " +
                unitName +
                " | Capacity: " + capacity +
                " | Occupied: " + occupiedCount
        );
    }
}