package com.custom.squarefinder;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;

public class AspectOverlayView extends View {
    private final Paint paint = new Paint();

    public AspectOverlayView(Context context) {
        super(context);
        paint.setColor(0xFF000000);
        paint.setStyle(Paint.Style.FILL);
        setWillNotDraw(false);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        int squareSide = Math.min(width, height);
        int left = (width - squareSide) / 2;
        int right = left + squareSide;

        if (left > 0) {
            canvas.drawRect(0, 0, left, height, paint);
        }
        if (right < width) {
            canvas.drawRect(right, 0, width, height, paint);
        }
    }
}
