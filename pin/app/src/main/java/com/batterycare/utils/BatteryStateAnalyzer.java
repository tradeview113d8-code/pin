package com.batterycare.utils;

public class BatteryStateAnalyzer {

    public String analyze(int level, int temperature, int voltage, boolean isCharging) {
        if (temperature > 45) {
            return "Nhiệt độ pin cao, hãy rút sạc.";
        }
        if (voltage > 4500 || voltage < 3000) {
            return "Điện áp pin bất thường.";
        }
        if (level < 20 && !isCharging) {
            return "Pin yếu, nên thay.";
        }
        if (isCharging && level >= 95) {
            return "Pin sắp đầy.";
        }
        if (isCharging) {
            // Check charging curve, but for now
            return "Đang sạc bình thường.";
        }
        return "Pin còn tốt.";
    }

    public String analyzeChargingAnomaly(boolean isNormal) {
        if (!isNormal) {
            return "Quá trình sạc bất thường - kiểm tra cáp sạc.";
        }
        return "Sạc bình thường.";
    }
}