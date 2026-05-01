package com.batterycare.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import java.util.Map;

public class BatteryCurveView extends View {

    private Paint paint;
    private Map<Integer, Integer> referenceCurve;
    private Map<Integer, Integer> actualCurve;

    public BatteryCurveView(Context context) {
        super(context);
        init();
    }

    public BatteryCurveView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        paint = new Paint();
        paint.setStrokeWidth(5);
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();

        if (referenceCurve != null) {
            paint.setColor(Color.GREEN);
            drawCurve(canvas, referenceCurve, width, height);
        }

        if (actualCurve != null) {
            paint.setColor(Color.RED);
            drawCurve(canvas, actualCurve, width, height);
        }
    }

    private void drawCurve(Canvas canvas, Map<Integer, Integer> curve, int width, int height) {
        float prevX = 0, prevY = height;
        for (int level = 0; level <= 100; level += 5) {
            Integer time = curve.get(level);
            if (time != null) {
                float x = (level / 100f) * width;
                float y = height - (time / 6000f) * height; // Assume max 6000s
                if (prevX != 0) {
                    canvas.drawLine(prevX, prevY, x, y, paint);
                }
                prevX = x;
                prevY = y;
            }
        }
    }

    public void setReferenceCurve(Map<Integer, Integer> curve) {
        this.referenceCurve = curve;
        invalidate();
    }

    public void setActualCurve(Map<Integer, Integer> curve) {
        this.actualCurve = curve;
        invalidate();
    }
}