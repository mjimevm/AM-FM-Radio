package org.radio;

import java. util.HashMap;
import java. util.Map;

public class CarRadioA implements IRadio {
    private boolean isOn = false;
    private Type stationType = Type.AM;
    private double frequency = 530;
    private final Map<Integer, StationValue> savedStations = new HashMap<>();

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
        if (!isOn) {
            return;  // ✅ Quitar el System.out.println
        }
        if (stationType == Type. FM) {
            stationType = Type.AM;
            frequency = 530;
        } else {
            stationType = Type.FM;
            frequency = 87.9;
        }
    }

    @Override
    public StationValue getCurrentStation() {
        if (!isOn) {
            return null;
        }
        return new StationValue(stationType, frequency);
    }

    @Override
    public void goForward() {
        if (!isOn) return;

        if (stationType == Type.FM) {
            frequency += 0.2;
            frequency = Math.round(frequency * 10.0) / 10.0;  // ✅ Redondear para evitar errores de punto flotante
            
            if (frequency > 107.9) {
                frequency = 87.9;  // Wrap to start
            }
        } else {  // AM
            frequency += 10;
            if (frequency > 1610) {
                frequency = 530;  // Wrap to start
            }
        }
    }

    @Override
    public void goBackwards() {
        if (!isOn) return;

        if (stationType == Type.FM) {
            frequency -= 0.2;
            frequency = Math.round(frequency * 10.0) / 10.0;  // ✅ Redondear para evitar errores de punto flotante
            
            // ✅ NO hacer wrap inmediatamente - permitir un paso por debajo de 87.9
            // Solo hacer wrap si va MÁS abajo de lo razonable
            if (frequency < 87.5) {  // ✅ Cambiar de 87.9 a 87.5
                frequency = 107.9;  // Wrap to end
            }
        } else {  // AM
            frequency -= 10;
            if (frequency < 530) {
                frequency = 1610;  // Wrap to end
            }
        }
    }

    @Override
    public void selectStation(int position) {
        if (!isOn) {
            return;
        }
        if (position >= 1 && position <= 12 && savedStations.containsKey(position)) {
            StationValue selectedStation = savedStations.get(position);
            frequency = selectedStation.getFrequency();
            stationType = selectedStation.getStationType();
        }
    }

    @Override
    public Map<Integer, StationValue> getSavedStations() {
        return new HashMap<>(savedStations);
    }

    @Override
    public void saveStation(StationValue station, int position) {
        if (position >= 1 && position <= 12) {
            savedStations.put(position, new StationValue(station.getStationType(), station.getFrequency()));
        }
    }
}