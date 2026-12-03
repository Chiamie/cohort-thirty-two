public class OffState implements SwitchState{

    @Override
    public SwitchState nextState() {
        return new AutoOffState();
    }

    @Override
    public String getName() {
        return "Off";
    }



}
