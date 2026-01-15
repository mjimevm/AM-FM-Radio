import java.util.HashMap;
import java.util.Map;

public class CarRadioA implements IRadio {
    private boolean isOn = false;
    private String type = "FM";
    private double frequency = 102.5;
    private Map<Integer, StationValue> savedStations = new HashMap<>();

    @Override
    public void turnOn() {
        isOn = true;
    }

    @Override
    public void turnOff() {
        isOn = false;
    }

    @Override
    public void toggleStationType() {
        if (!isOn) return;
        
        if (type. equals("FM")) {
            type = "AM";
            frequency = 530;
        } else {
            type = "FM";
            frequency = 87.9;
        }
    }

    @Override
    public StationValue getCurrentStation() {
        if (!isOn) return null;
        return new StationValue(type, frequency);
    }

    @Override
    public void goForward() {
        if (!isOn) return;
        
        if (type.equals("FM")) {
            frequency += 0.2;
            if (frequency > 107.9) {
                frequency = 87.9;
            }
        } else {
            frequency += 10;
            if (frequency > 1610) {
                frequency = 530;
            }
        }
    }

    @Override
    public void goBackwards() {
        if (!isOn) return;
        
        if (type. equals("FM")) {
            frequency -= 0.2;
            if (frequency < 87.9) {
                frequency = 107.9;
            }
        } else {
            frequency -= 10;
            if (frequency < 530) {
                frequency = 1610;
            }
        }
    }

    @Override
    public void saveStation(int position, StationValue station) {
        type type = station.stationType;
        if (position >= 1 && position <= 12) {
            station = new StationValue(type, frequency);
            savedStations.put(position, station);
        }
    }

    @Override
    public void selectStation(int position) {
        if (!isOn) return;
        
        StationValue station = savedStations. get(position);
        if (station != null) {
            type = station.type;
            frequency = station.frequency;
        }
    }

    @Override
    public Map<Integer, StationValue> getSavedStations() {
        return savedStations;
    }
}