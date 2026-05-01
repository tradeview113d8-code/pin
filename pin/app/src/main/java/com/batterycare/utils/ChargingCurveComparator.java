package com.batterycare.utils;

import java.util.Map;

public class ChargingCurveComparator {

    private Map<Integer, Integer> referenceCurve;

    public ChargingCurveComparator(Map<Integer, Integer> reference) {
        this.referenceCurve = reference;
    }

    public boolean isChargingNormal(int currentLevel, long actualChargingTime) {
        Integer expectedTime = referenceCurve.get(currentLevel);
        if (expectedTime == null) return true;
        // Allow 20% tolerance
        return actualChargingTime <= expectedTime * 1.2;
    }

    public long getExpectedTime(int level) {
        return referenceCurve.getOrDefault(level, 0);
    }
}