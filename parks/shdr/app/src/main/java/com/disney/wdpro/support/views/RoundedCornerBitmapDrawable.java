package com.disney.wdpro.support.views;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class RoundedCornerBitmapDrawable extends BitmapDrawable {
    private final BitmapShader bitmapShader;
    private final float borderRadius;
    final int height;
    private final Paint p;
    private final RectF rect;
    private boolean squareBottom;
    final int width;

    public RoundedCornerBitmapDrawable(Resources resources, Bitmap bitmap, float f) {
        super(resources, bitmap);
        Bitmap bitmap2 = getBitmap();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
        this.bitmapShader = bitmapShader;
        Bitmap bitmap3 = getBitmap();
        Paint paint = getPaint();
        this.p = paint;
        paint.setAntiAlias(true);
        paint.setShader(bitmapShader);
        int width = bitmap3.getWidth();
        this.width = width;
        int height = bitmap3.getHeight();
        this.height = height;
        this.rect = new RectF(0.0f, 0.0f, width, height);
        this.borderRadius = convertToIndependentRadius(resources, f);
    }

    private float convertToIndependentRadius(Resources resources, float f) {
        return (f * resources.getDisplayMetrics().density) + 0.5f;
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        RectF rectF = this.rect;
        float f = this.borderRadius;
        canvas.drawRoundRect(rectF, f, f, this.p);
        if (this.squareBottom) {
            int i = this.height;
            canvas.drawRect(0.0f, i / 2, this.width, i, this.p);
        }
    }

    public void setSquareBottom(boolean z) {
        this.squareBottom = z;
    }
}
