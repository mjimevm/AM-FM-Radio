// Radio from Joao Castillo and Daniel Vásquez
// Compatible con el CUI

package org.radio;

import java.util.HashMap;
import java.util.Map;

public class CarRadioB implements IRadio {
    private Map<Integer, StationValue> favoriteStations = new HashMap<>();
    private boolean isOn;
    private StationValue currentStation;
    private StationValue nextStation = new StationValue(Type.AM, 560.0);

    @Override
    public void turnOn() {
        this.isOn = true;
        if (this.currentStation != null) return;

        this.currentStation = new StationValue(Type.FM, 102.5);

    }

    @Override
    public void turnOff() {
        this.isOn = false;
    }

    @Override
    public void toggleStationType() {

        if (!this.isOn) return;
        if (this.currentStation == null) return;

        StationValue previousStation = this.currentStation;

        this.currentStation = nextStation;
        this.nextStation = previousStation;

    }

    @Override
    public StationValue getCurrentStation() {
        if (!this.isOn) return null;

        return this.currentStation;
    }

    @Override
    public void goForward() {
        if (!this.isOn) return;
        if (this.currentStation == null) return;

        if (this.currentStation.stationType == Type.AM) {
            this.currentStation.frequency += 10;
        }
        if (this.currentStation.stationType == Type.FM) {
            this.currentStation.frequency += 0.2;
        }
    }

    @Override
    public void goBackwards() {
        if (!this.isOn) return;
        if (this.currentStation == null) return;

        if (this.currentStation.stationType == Type.AM) {
            this.currentStation.frequency -= 10;
        }
        if (this.currentStation.stationType == Type.FM) {
            this.currentStation.frequency -= 0.2;
        }

    }

    @Override
    public void saveStation(StationValue station, int position) {
        if (!this.isOn) return;

        this.favoriteStations.put(position, station);
    }

    @Override
    public Map<Integer, StationValue> getSavedStations() {
        return this.favoriteStations;
    }

    @Override
    public void selectStation(int position) {
        if (!this.isOn) return;
        if (!getSavedStations().containsKey(position)) return;
        this.currentStation = this.favoriteStations.get(position);
    }
}