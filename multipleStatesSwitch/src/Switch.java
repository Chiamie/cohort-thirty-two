public class Switch {
    private SwitchState currentState = new OffState();



    public String getCurrentState() {

        return currentState.getName();
    }

    public String toggle() {
        currentState = currentState.nextState();
        return currentState.getName();
    }
}
