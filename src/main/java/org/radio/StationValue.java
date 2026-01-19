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
    @Override
    public String toString() {
        String typeString = (stationType == Type.AM) ? "AM" : "FM";
        return String.format("%.1f %s", frequency, typeString);
    }
    // AM o FM
    Type stationType;
    // 205.2
    Double frequency;
}