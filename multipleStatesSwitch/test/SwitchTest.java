import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SwitchTest {

    @Test
    void createNewSwitch_newSwitchCurrentStateIsOffTest() {
        Switch newSwitch = new Switch();
        String actual = "Off";
        assertEquals(actual, newSwitch.getCurrentState());
    }

    @Test
    void createNewSwitch_newSwitchIsOff_toggleNewSwitch_newSwitchCurrentStateIsAutoOffTest() {
        Switch newSwitch = new Switch();
        String actual = "Off";
        assertEquals(actual,  newSwitch.getCurrentState());

        newSwitch.toggle();
        assertEquals("AutoOff", newSwitch.getCurrentState());
    }

    @Test
    void createNewSwitch_newSwitchIsOff_toggleNewSwitchTwice_newSwitchCurrentStateIsOnTest() {
        Switch newSwitch = new Switch();
        String actual = "Off";
        assertEquals(actual,  newSwitch.getCurrentState());
        newSwitch.toggle();
        newSwitch.toggle();
        assertEquals("On", newSwitch.getCurrentState());

    }

    @Test
    void createNewSwitch_newSwitchIsOff_toggleNewSwitchThrice_newSwitchCurrentStateIsAutoOnTest() {
        Switch newSwitch = new Switch();
        String actual = "Off";
        assertEquals(actual,  newSwitch.getCurrentState());
        newSwitch.toggle();
        newSwitch.toggle();
        newSwitch.toggle();
        assertEquals("AutoOn", newSwitch.getCurrentState());
    }

    @Test
    void createNewSwitch_newSwitchIsOff_toggleNewSwitchFourTimes_newSwitchCurrentStateIsOffTest() {
        Switch newSwitch = new Switch();
        String actual = "Off";
        assertEquals(actual,  newSwitch.getCurrentState());
        newSwitch.toggle();
        newSwitch.toggle();
        newSwitch.toggle();
        newSwitch.toggle();
        assertEquals("Off", newSwitch.getCurrentState());

    }


}