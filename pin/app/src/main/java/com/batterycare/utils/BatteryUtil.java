package com.batterycare.utils;

import android.content.Intent;
import android.os.BatteryManager;

public class BatteryUtil {

    public static int getBatteryLevel(Intent intent) {
        int level = intent.getIntExtra(BatteryManager.EXTRA_LEVEL, -1);
        int scale = intent.getIntExtra(BatteryManager.EXTRA_SCALE, -1);
        return (level * 100) / scale;
    }

    public static int getBatteryVoltage(Intent intent) {
        return intent.getIntExtra(BatteryManager.EXTRA_VOLTAGE, -1);
    }

    public static int getBatteryTemperature(Intent intent) {
        return intent.getIntExtra(BatteryManager.EXTRA_TEMPERATURE, -1) / 10;
    }

    public static int getBatteryStatus(Intent intent) {
        return intent.getIntExtra(BatteryManager.EXTRA_STATUS, -1);
    }

    public static int getBatteryHealth(Intent intent) {
        return intent.getIntExtra(BatteryManager.EXTRA_HEALTH, -1);
    }

    public static String getBatteryTechnology(Intent intent) {
        return intent.getStringExtra(BatteryManager.EXTRA_TECHNOLOGY);
    }

    public static boolean isCharging(Intent intent) {
        int status = getBatteryStatus(intent);
        return status == BatteryManager.BATTERY_STATUS_CHARGING || status == BatteryManager.BATTERY_STATUS_FULL;
    }
}