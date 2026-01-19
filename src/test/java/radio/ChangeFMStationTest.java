package radio;

import static org.junit.jupiter. api.Assertions.assertEquals;
import static org.junit. jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter. api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.radio.CarRadioA;
import org.radio.IRadio;
import org.radio.StationValue;
import org.radio.Type;

class ChangeFMStationTest {  // ✅ Cambiar nombre de clase
    
    private IRadio radio;

    @BeforeEach
    @SuppressWarnings("unused")
    void setUp() {
        radio = new CarRadioA();
        radio.turnOn();
        radio.toggleStationType();
        
        StationValue initial = radio.getCurrentStation();
        assertNotNull(initial, "El radio debe estar encendido");
        assertEquals(Type.FM, initial.getStationType());
    }

    @Test
    void radioShouldBeAbleToChangeFMStationForward() {
        double startingFrequency = radio.getCurrentStation().getFrequency();
        double expected = startingFrequency + 0.2;
        radio.goForward();
        double actual = radio.getCurrentStation().getFrequency();
        assertEquals(expected, actual, 0.01);
    }
    
    @Test
    void radioShouldBeAbleToChangeFMStationBackward() {
        double startingFrequency = radio.getCurrentStation().getFrequency();
        double expected = startingFrequency - 0.2;
        radio. goBackwards();
        double actual = radio. getCurrentStation().getFrequency();
        assertEquals(expected, actual, 0.01);
    }
}