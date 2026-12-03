public class OnState implements SwitchState {

    @Override
    public SwitchState nextState() {
        return new AutoOnState();
    }

    @Override
    public String getName() {
        return "On";
    }
}
