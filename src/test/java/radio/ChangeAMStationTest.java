package radio;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org. junit.jupiter.api.Test;
import org.radio.CarRadioA;
import org. radio.IRadio;

class ChangeAMStationTest {
    
    private IRadio radio;
    
    @BeforeEach
    @SuppressWarnings("unused")
    void setUp() {
        radio = new CarRadioA();
        radio.turnOn();
    }
    
    @Test
    void radioShouldBeAbleToChangeAMStationForward() {
        var startingFrequency = radio.getCurrentStation().getFrequency();
        var expected = startingFrequency + 10;
        radio.goForward();
        assertEquals(expected, radio.getCurrentStation().getFrequency());
    }
}