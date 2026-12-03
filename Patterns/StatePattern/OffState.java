package Patterns.StatePattern;

public class OffState implements State {

    @Override
    public void pressButton(Laptop laptop) {
        // TODO Auto-generated method stub
        //throw new UnsupportedOperationException("Unimplemented method 'pressButton'");
        System.out.println("Laptop is now Off");
        laptop.setState(new OnState());
    }

}
