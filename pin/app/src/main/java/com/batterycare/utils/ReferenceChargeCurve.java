package com.batterycare.utils;

import android.content.Context;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;

public class ReferenceChargeCurve {

    private Context context;

    public ReferenceChargeCurve(Context context) {
        this.context = context;
    }

    public Map<Integer, Integer> loadReferenceCurve() throws IOException {
        InputStream is = context.getAssets().open("reference_curve.json");
        BufferedReader reader = new BufferedReader(new InputStreamReader(is));
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            sb.append(line);
        }
        reader.close();
        Gson gson = new Gson();
        Type type = new TypeToken<Map<String, Integer>>(){}.getType();
        Map<String, Integer> stringMap = gson.fromJson(sb.toString(), type);
        Map<Integer, Integer> intMap = new HashMap<>();
        for (Map.Entry<String, Integer> entry : stringMap.entrySet()) {
            intMap.put(Integer.parseInt(entry.getKey()), entry.getValue());
        }
        return intMap;
    }
}