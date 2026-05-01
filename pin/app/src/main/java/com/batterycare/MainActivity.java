package com.batterycare;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.ViewModelProvider;
import com.batterycare.databinding.ActivityMainBinding;
import com.batterycare.view.Dialogs;
import com.batterycare.viewmodel.BatteryViewModel;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private BatteryViewModel viewModel;

    private final ActivityResultLauncher<String> requestPermissionLauncher =
        registerForActivityResult(new ActivityResultContracts.RequestPermission(), isGranted -> {
            if (!isGranted) {
                // Handle denial
            }
        });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Request notification permission
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS);
            }
        }

        // Start service
        Intent serviceIntent = new Intent(this, BatteryMonitorService.class);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            startForegroundService(serviceIntent);
        } else {
            startService(serviceIntent);
        }

        // ViewModel
        viewModel = new ViewModelProvider(this).get(BatteryViewModel.class);

        // Observe LiveData
        viewModel.getBatteryLevel().observe(this, level -> binding.batteryLevelText.setText(String.valueOf(level) + "%"));
        viewModel.getBatteryVoltage().observe(this, voltage -> binding.voltageText.setText(voltage + " mV"));
        viewModel.getBatteryTemperature().observe(this, temp -> binding.temperatureText.setText(temp + " °C"));
        viewModel.getBatteryCurrent().observe(this, current -> binding.currentText.setText(current + " mA"));
        viewModel.getBatteryStatus().observe(this, status -> binding.statusText.setText(status));
        viewModel.getBatteryHealth().observe(this, health -> binding.healthText.setText(health));
        viewModel.getBatteryTechnology().observe(this, tech -> binding.technologyText.setText(tech));
        viewModel.getDiagnosisText().observe(this, diagnosis -> binding.diagnosisText.setText(diagnosis));

        // Click listeners for dialogs
        binding.batteryLevelText.setOnClickListener(v -> Dialogs.showInfoDialog(this, "level"));
        binding.voltageText.setOnClickListener(v -> Dialogs.showInfoDialog(this, "voltage"));
        binding.temperatureText.setOnClickListener(v -> Dialogs.showInfoDialog(this, "temperature"));
        binding.currentText.setOnClickListener(v -> Dialogs.showInfoDialog(this, "current"));
        binding.statusText.setOnClickListener(v -> Dialogs.showInfoDialog(this, "status"));
        binding.healthText.setOnClickListener(v -> Dialogs.showInfoDialog(this, "health"));
        binding.technologyText.setOnClickListener(v -> Dialogs.showInfoDialog(this, "technology"));
    }
}