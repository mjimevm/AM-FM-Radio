
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.radio.IRadio;
import org.radio.CarRadioA;
import org.radio.Type;
import org.radio.StationValue;

public class ChangeAMStation {
    private IRadio radio;

    @BeforeEach
    void setUp() throws Exception {
        radio = new CarRadioA();
        radio.turnOn();
        assertTrue(radio.getCurrentStation().getStationType() == Type.AM);
    }

    @Test
    void radioShouldBeAbleToChangeAMStationForward() {
        var startingFrequency = radio.getCurrentStation().getFrequency();
        var expected = startingFrequency + 10;
        radio.goForward();
        assertEquals(radio.getCurrentStation().getFrequency(), expected);
    }
}