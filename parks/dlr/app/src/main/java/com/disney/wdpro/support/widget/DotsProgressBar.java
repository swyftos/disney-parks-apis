package com.disney.wdpro.support.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.disney.wdpro.facility.flex.e0;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class DotsProgressBar extends View {
    private int heightSize;
    private int mDotCount;
    private int mIndex;
    private final Paint mPaint;
    private final Paint mPaintFill;
    public float mRadius;
    private int widthSize;

    public DotsProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mPaintFill = new Paint(1);
        this.mPaint = new Paint(1);
        this.mIndex = 0;
        this.mDotCount = 3;
        a(context);
    }

    private void a(Context context) {
        this.mRadius = context.getResources().getDimension(h70.d.margin_xsmall);
        Paint paint = this.mPaintFill;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.mPaintFill.setColor(-1);
        this.mPaint.setStyle(style);
        this.mPaint.setColor(855638016);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f = this.widthSize / 2.0f;
        float f2 = this.heightSize;
        int i = this.mDotCount;
        float f3 = 6;
        float fD = ((f2 - ((i * this.mRadius) * 2.0f)) - ((i - 1) * e0.d(f3, getContext()))) / 2.0f;
        for (int i2 = 0; i2 < this.mDotCount; i2++) {
            if (i2 == this.mIndex) {
                canvas.drawCircle(f, fD, this.mRadius, this.mPaintFill);
            } else {
                canvas.drawCircle(f, fD, this.mRadius, this.mPaint);
            }
            fD += (this.mRadius * 2.0f) + e0.d(f3, getContext());
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.widthSize = (((int) this.mRadius) * 2) + getPaddingBottom() + getPaddingTop();
        int size = View.MeasureSpec.getSize(i2);
        this.heightSize = size;
        setMeasuredDimension(this.widthSize, size);
    }

    public void setActiveDot(int i) {
        this.mIndex = i;
        invalidate();
    }

    public void setDotsCount(int i) {
        this.mDotCount = i;
    }
}
