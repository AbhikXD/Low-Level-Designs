package Entity;

public class Elevator {
    private int currentFloorNumber;
    private boolean isActive;
    private int weightLimit;
    private Direction direction;
    private ElevatorStatus elevatorStatus;

    public Elevator(int currentFloorNumber,boolean isActive,int weightLimit, ElevatorStatus elevatorStatus){
        this.currentFloorNumber = currentFloorNumber;
        this.isActive = isActive;
        this.weightLimit = weightLimit;
        this.elevatorStatus = elevatorStatus;
    }

    public void setDirectionUp(){
        direction = Direction.UP;
    }
    public void setDirectionDown(){
        direction = Direction.DOWN;
    }
    public void setDirectionIdeal(){
        direction = Direction.IDEAL;
    }

    public void setElevatorStatusToAcive(){
        elevatorStatus = ElevatorStatus.ACTIVE;
    }
    public void setElevatorStatusToMaintenance(){
        elevatorStatus = ElevatorStatus.MAINTENANCE;
    }
}
