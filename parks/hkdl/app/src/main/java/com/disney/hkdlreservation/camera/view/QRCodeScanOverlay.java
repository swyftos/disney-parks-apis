package com.disney.hkdlreservation.camera.view;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class QRCodeScanOverlay extends LinearLayout {
    public static double MARGIN_LEFT_PERCENT = 0.152d;
    public static double MARGIN_TOP_PERCENT = 0.32142857142857145d;
    public static double WIDTH_PERCENT = 0.696d;
    private Bitmap windowFrame;

    public QRCodeScanOverlay(Context context) {
        super(context);
    }

    protected void createWindowFrame() {
        this.windowFrame = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(this.windowFrame);
        RectF rectF = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        Paint paint = new Paint(1);
        paint.setColor(Color.argb(150, 44, 53, 61));
        canvas.drawRect(rectF, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OUT));
        int width = (int) (((double) getWidth()) * MARGIN_LEFT_PERCENT);
        int height = (int) (((double) getHeight()) * MARGIN_TOP_PERCENT);
        int width2 = (int) (((double) getWidth()) * WIDTH_PERCENT);
        canvas.drawRoundRect(new RectF(width, height, width + width2, height + width2), 20.0f, 20.0f, paint);
        new Paint(1).setStrokeWidth(5.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.windowFrame == null) {
            createWindowFrame();
        }
        canvas.drawBitmap(this.windowFrame, 0.0f, 0.0f, (Paint) null);
    }

    @Override // android.view.View
    public boolean isClickable() {
        return false;
    }

    @Override // android.view.View
    public boolean isEnabled() {
        return false;
    }

    @Override // android.view.View
    public boolean isInEditMode() {
        return true;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.windowFrame = null;
    }

    public QRCodeScanOverlay(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public QRCodeScanOverlay(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @TargetApi(21)
    public QRCodeScanOverlay(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
