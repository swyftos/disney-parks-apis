package com.microblink.blinkcard.view.viewfinder;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.view.View;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class SimpleRectangleView extends View {
    private Rect[] IlIllIlIIl;
    private final Paint llIIlIlIIl;

    public SimpleRectangleView(Context context) {
        super(context);
        this.llIIlIlIIl = null;
        this.IlIllIlIIl = null;
        setBackgroundColor(0);
        Paint paint = new Paint(1);
        this.llIIlIlIIl = paint;
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.ADD));
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth((context.getResources().getDisplayMetrics().densityDpi + 79) / 80);
    }

    @Override // android.view.View
    protected final void onDraw(Canvas canvas) {
        Rect[] rectArr = this.IlIllIlIIl;
        if (rectArr != null) {
            for (Rect rect : rectArr) {
                canvas.drawRect(rect, this.llIIlIlIIl);
            }
        }
    }

    public void setRectangles(Rect[] rectArr) {
        this.IlIllIlIIl = rectArr;
        invalidate();
    }
}
