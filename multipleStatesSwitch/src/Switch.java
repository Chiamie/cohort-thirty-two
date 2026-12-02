public class Switch {
    private String currentState = "Off";
    public String getCurrentState() {
        return currentState;
    }

    public String toggle() {
        if (currentState.equals("AutoOff")) {
            currentState = "On";
            return currentState;
        } else if (currentState.equals("On")) {
            currentState = "AutoOn";
            return currentState;
        } else if (currentState.equals("AutoOn")) {
            currentState = "Off";
            return currentState;
        }
        currentState = "AutoOff";
        return currentState;
    }
}
