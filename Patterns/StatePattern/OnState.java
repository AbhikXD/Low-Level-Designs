package Patterns.StatePattern;

public class OnState implements State {

    @Override
    public void pressButton(Laptop laptop) {
        // TODO Auto-generated method stub
        //throw new UnsupportedOperationException("Unimplemented method 'pressButton'");
        System.out.println("The laptop is switched on");
        laptop.setState(new OffState());
    }

}
