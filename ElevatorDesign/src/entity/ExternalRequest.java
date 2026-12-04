package entity;

public class ExternalRequest {
    private int fromFloor;
    private Direction direction;

    public ExternalRequest(int fromFloor,Direction direction){
        this.fromFloor = fromFloor;
        this.direction = direction;
    }
}
