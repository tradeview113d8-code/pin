package com.batterycare.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.batterycare.utils.BatteryStateAnalyzer;
import java.util.Map;

public class BatteryViewModel extends AndroidViewModel {

    private static BatteryViewModel instance;

    private MutableLiveData<Integer> batteryLevel = new MutableLiveData<>();
    private MutableLiveData<Integer> batteryVoltage = new MutableLiveData<>();
    private MutableLiveData<Integer> batteryTemperature = new MutableLiveData<>();
    private MutableLiveData<Integer> batteryCurrent = new MutableLiveData<>();
    private MutableLiveData<String> batteryStatus = new MutableLiveData<>();
    private MutableLiveData<String> batteryHealth = new MutableLiveData<>();
    private MutableLiveData<String> batteryTechnology = new MutableLiveData<>();
    private MutableLiveData<String> diagnosisText = new MutableLiveData<>();
    private MutableLiveData<Map<Integer, Integer>> curveData = new MutableLiveData<>();

    private BatteryStateAnalyzer analyzer;

    public static BatteryViewModel getInstance() {
        if (instance == null) {
            instance = new BatteryViewModel(null); // Application context later
        }
        return instance;
    }

    public BatteryViewModel(Application application) {
        super(application);
        analyzer = new BatteryStateAnalyzer();
    }

    public void updateBatteryData(int level, int voltage, int temperature, int status, int health, String technology, boolean isCharging) {
        batteryLevel.setValue(level);
        batteryVoltage.setValue(voltage);
        batteryTemperature.setValue(temperature);
        batteryCurrent.setValue(0); // Placeholder, need to calculate
        batteryStatus.setValue(getStatusString(status));
        batteryHealth.setValue(getHealthString(health));
        batteryTechnology.setValue(technology);

        // Diagnosis
        String diagnosis = analyzer.analyze(level, temperature, voltage, isCharging);
        diagnosisText.setValue(diagnosis);

        // Curve data placeholder
        // Update curve
    }

    private String getStatusString(int status) {
        switch (status) {
            case 2: return "Đang sạc";
            case 3: return "Không sạc";
            case 4: return "Đầy";
            case 5: return "Không biết";
            default: return "Không xác định";
        }
    }

    private String getHealthString(int health) {
        switch (health) {
            case 2: return "Tốt";
            case 3: return "Quá nhiệt";
            case 4: return "Chết";
            case 5: return "Quá điện áp";
            case 6: return "Không xác định";
            case 7: return "Cold";
            default: return "Không biết";
        }
    }

    public LiveData<Integer> getBatteryLevel() { return batteryLevel; }
    public LiveData<Integer> getBatteryVoltage() { return batteryVoltage; }
    public LiveData<Integer> getBatteryTemperature() { return batteryTemperature; }
    public LiveData<Integer> getBatteryCurrent() { return batteryCurrent; }
    public LiveData<String> getBatteryStatus() { return batteryStatus; }
    public LiveData<String> getBatteryHealth() { return batteryHealth; }
    public LiveData<String> getBatteryTechnology() { return batteryTechnology; }
    public LiveData<String> getDiagnosisText() { return diagnosisText; }
    public LiveData<Map<Integer, Integer>> getCurveData() { return curveData; }
}