package Models;

public class Room extends AccommodationUnit {

    public Room(int unitId,
                String unitName,
                int capacity,
                int occupiedCount) {

        super(unitId, unitName, capacity, occupiedCount);
    }

    @Override
    public void displayInfo() {

        System.out.println(
                "ROOM -> " +
                unitName +
                " | Capacity: " + capacity +
                " | Occupied: " + occupiedCount
        );
    }
}