package org.radio;

public class StationValue {
    public StationValue(Type stationType, Double frequency) {
        this.stationType = stationType;
        this.frequency = frequency;
    }
    public Type getStationType() {
        return stationType;
    }
    public Double getFrequency() {
        return frequency;
    }
    // AM o FM
    Type stationType;
    // 205.2
    Double frequency;
}