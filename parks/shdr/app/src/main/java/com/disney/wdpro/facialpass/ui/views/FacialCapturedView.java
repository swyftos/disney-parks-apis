package com.disney.wdpro.facialpass.ui.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FacialCapturedView extends View {
    private Bitmap previewBitmap;

    public FacialCapturedView(Context context) {
        super(context);
    }

    public FacialCapturedView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public FacialCapturedView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public FacialCapturedView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    public void clearPreviewBitmap() {
        Bitmap bitmap = this.previewBitmap;
        if (bitmap != null) {
            bitmap.recycle();
            this.previewBitmap = null;
        }
    }

    public Bitmap getPreviewSizeBitmap(Bitmap bitmap, int i, int i2) {
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(i / width, i2 / height);
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.previewBitmap != null) {
            Matrix matrix = new Matrix();
            matrix.postScale(1.0f, 1.0f, 0.0f, 0.0f);
            canvas.drawBitmap(this.previewBitmap, matrix, new Paint());
        }
    }

    public void setPreviewBitmap(Bitmap bitmap, int i, int i2) {
        this.previewBitmap = getPreviewSizeBitmap(bitmap, i, i2);
    }
}
