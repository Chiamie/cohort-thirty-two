public class AutoOffState implements SwitchState {

    @Override
    public SwitchState nextState() {
        return new OnState();
    }

    @Override
    public String getName() {
        return "AutoOff";
    }
}
