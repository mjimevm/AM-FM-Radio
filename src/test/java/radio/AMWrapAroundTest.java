package radio;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.radio.CarRadioA;
import org.radio.IRadio;
import org.radio.StationValue;
import org.radio.Type;

class AMWrapAroundTest {
    
    private IRadio radio;

    @BeforeEach
    void setUp() {
        radio = new CarRadioA();
        radio.turnOn();
    }

    @Test
    void amShouldWrapToStartWhenAdvancingPastEnd() {
        setUp();
        StationValue maxAM = new StationValue(Type.AM, 1610.0);
        radio.saveStation(maxAM, 1);
        radio.selectStation(1);
        assertEquals(1610.0, radio.getCurrentStation().getFrequency());
        radio.goForward();
        StationValue result = radio.getCurrentStation();
        assertEquals(Type.AM, result.getStationType());
        assertEquals(530.0, result.getFrequency());
    }
    
    @Test
    void amShouldWrapToEndWhenGoingBackwardPastStart() {
        setUp();
        assertEquals(530.0, radio.getCurrentStation().getFrequency());
        radio.goBackwards();
        StationValue result = radio.getCurrentStation();
        assertEquals(Type.AM, result.getStationType());
        assertEquals(1610.0, result. getFrequency());
    }
}