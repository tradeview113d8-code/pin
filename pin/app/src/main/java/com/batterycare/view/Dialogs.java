package com.batterycare.view;

import android.content.Context;
import androidx.appcompat.app.AlertDialog;

public class Dialogs {

    public static void showInfoDialog(Context context, String type) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle("Giải thích");
        String message = getExplanationMessage(type);
        builder.setMessage(message);
        builder.setPositiveButton("Đóng", null);
        builder.show();
    }

    private static String getExplanationMessage(String type) {
        switch (type) {
            case "level":
                return "Mức pin hiện tại, tính bằng phần trăm. 100% là đầy pin.";
            case "voltage":
                return "Điện áp của pin, đo bằng mili volt (mV). Thường từ 3000-4500 mV.";
            case "temperature":
                return "Nhiệt độ pin, đo bằng độ C. Bình thường dưới 40°C.";
            case "current":
                return "Dòng điện sạc hoặc xả, tính bằng mili ampe (mA).";
            case "status":
                return "Trạng thái sạc: Đang sạc, Không sạc, Đầy.";
            case "health":
                return "Tình trạng pin: Tốt, Yếu, Quá nhiệt, v.v.";
            case "technology":
                return "Công nghệ pin, ví dụ Li-ion.";
            default:
                return "Không có thông tin chi tiết.";
        }
    }
}