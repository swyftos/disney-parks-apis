package com.disney.wdpro.support.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.util.ViewUtil;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class DotsProgressBar extends View {
    private int heightSize;
    private int mDotCount;
    private int mIndex;
    private final Paint mPaint;
    private final Paint mPaintFill;
    public float mRadius;
    private int widthSize;

    public DotsProgressBar(Context context) {
        super(context);
        this.mPaintFill = new Paint(1);
        this.mPaint = new Paint(1);
        this.mIndex = 0;
        this.mDotCount = 3;
        init(context);
    }

    public DotsProgressBar(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mPaintFill = new Paint(1);
        this.mPaint = new Paint(1);
        this.mIndex = 0;
        this.mDotCount = 3;
        init(context);
    }

    public DotsProgressBar(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.mPaintFill = new Paint(1);
        this.mPaint = new Paint(1);
        this.mIndex = 0;
        this.mDotCount = 3;
        init(context);
    }

    private void init(Context context) {
        this.mRadius = context.getResources().getDimension(R.dimen.margin_xsmall);
        this.mPaintFill.setStyle(Paint.Style.FILL);
        this.mPaintFill.setColor(-1);
        this.mPaint.setStyle(Paint.Style.FILL);
        this.mPaint.setColor(855638016);
    }

    public void setDotsCount(int count) {
        this.mDotCount = count;
    }

    public void setActiveDot(int dot) {
        this.mIndex = dot;
        invalidate();
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        this.widthSize = (((int) this.mRadius) * 2) + getPaddingBottom() + getPaddingTop();
        int size = View.MeasureSpec.getSize(heightMeasureSpec);
        this.heightSize = size;
        setMeasuredDimension(this.widthSize, size);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f = this.widthSize / 2.0f;
        float f2 = this.heightSize;
        int i = this.mDotCount;
        float f3 = 6;
        float fConvertDpToPixel = ((f2 - ((i * this.mRadius) * 2.0f)) - ((i - 1) * ViewUtil.convertDpToPixel(f3, getContext()))) / 2.0f;
        for (int i2 = 0; i2 < this.mDotCount; i2++) {
            if (i2 == this.mIndex) {
                canvas.drawCircle(f, fConvertDpToPixel, this.mRadius, this.mPaintFill);
            } else {
                canvas.drawCircle(f, fConvertDpToPixel, this.mRadius, this.mPaint);
            }
            fConvertDpToPixel += (this.mRadius * 2.0f) + ViewUtil.convertDpToPixel(f3, getContext());
        }
    }
}
