public class AutoOnState implements SwitchState {
    @Override
    public SwitchState nextState() {
        return new OffState();
    }

    @Override
    public String getName() {
        return "AutoOn";
    }


}
