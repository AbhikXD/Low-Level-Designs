package Patterns.StatePattern;

public class Laptop {
    State state  = new OffState();

    public void setState(State state){
        this.state = state;
    }
    public void pressPowerButton (){
        state.pressButton(this);
    }
}
