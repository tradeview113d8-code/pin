package com.batterycare.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "charging_sessions")
public class ChargingSession {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public long startTime;
    public long endTime;
    public int startLevel;
    public int endLevel;
    public String checkpointData;
}