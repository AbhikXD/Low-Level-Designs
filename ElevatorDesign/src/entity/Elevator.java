package entity;

import java.util.TreeSet;

public class Elevator {
    private int currentFloorNumber;

    private int weightLimit;
    private Direction direction;
    private ElevatorStatus elevatorStatus;
    private int currentWeight;

    //Using TreeSet so that Floor numbers stays in insertion order
    private TreeSet<Integer> pendingUpStops;
    private TreeSet<Integer> pendingDownStops;

    public Elevator(int currentFloorNumber,int weightLimit){
        this.currentFloorNumber = currentFloorNumber;
        this.direction = Direction.IDLE;
        this.weightLimit = weightLimit;
        this.elevatorStatus = ElevatorStatus.ACTIVE;
        currentWeight = 0;
        pendingDownStops = new TreeSet<>();
        pendingUpStops = new TreeSet<>();
    }

    public void setDirection(Direction direction){
        this.direction = direction;
    }

    public void addFloorNumber(int floorNumber){
        if(floorNumber > currentFloorNumber){
            pendingUpStops.add(floorNumber);
        }
        if(floorNumber<currentFloorNumber){
            pendingDownStops.add(floorNumber);
        }
    }

    public void setElevatorStatus(ElevatorStatus elevatorStatus){
       this.elevatorStatus = elevatorStatus;
    }

    public boolean setCurrentWeight(int weight){
        if(weight >0 && weight <= weightLimit){
            currentWeight = weight;
            return true;
        }
        return false;
    }

    public TreeSet<Integer> getPendingUpStops() {
        return pendingUpStops;
    }

    public TreeSet<Integer> getPendingDownStops() {
        return pendingDownStops;
    }
    public Direction getDirection(){
        return direction;
    }
    public ElevatorStatus getElevatorStatus(){
        return elevatorStatus;
    }
}
