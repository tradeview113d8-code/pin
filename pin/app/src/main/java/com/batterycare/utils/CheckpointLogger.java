package com.batterycare.utils;

import android.content.Context;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;

public class CheckpointLogger {

    private Context context;

    public CheckpointLogger(Context context) {
        this.context = context;
    }

    public void saveCheckpoint(String data) {
        try {
            FileOutputStream fos = context.openFileOutput("checkpoint.txt", Context.MODE_PRIVATE);
            fos.write(data.getBytes());
            fos.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String loadCheckpoint() {
        try {
            FileInputStream fis = context.openFileInput("checkpoint.txt");
            BufferedReader reader = new BufferedReader(new InputStreamReader(fis));
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line);
            }
            reader.close();
            return sb.toString();
        } catch (IOException e) {
            return null;
        }
    }
}