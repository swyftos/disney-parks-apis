package com.disney.wdpro.support.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.util.ViewUtil;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class DotsProgressBar extends View {
    private int heightSize;
    private int mDotCount;
    private int mIndex;
    private Paint mPaint;
    private Paint mPaintFill;
    private float mRadius;
    private int margin;
    private Orientation orientation;
    private int paintColor;
    private int paintFillColor;
    private int widthSize;

    private enum Orientation {
        HORIZONTAL,
        VERTICAL
    }

    public DotsProgressBar(Context context) {
        super(context);
        this.mPaintFill = new Paint(1);
        this.mPaint = new Paint(1);
        this.mIndex = 0;
        this.margin = 6;
        this.mDotCount = 3;
        this.orientation = Orientation.VERTICAL;
        this.paintFillColor = -1;
        this.paintColor = 855638016;
        init(context, null);
    }

    public DotsProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mPaintFill = new Paint(1);
        this.mPaint = new Paint(1);
        this.mIndex = 0;
        this.margin = 6;
        this.mDotCount = 3;
        this.orientation = Orientation.VERTICAL;
        this.paintFillColor = -1;
        this.paintColor = 855638016;
        init(context, attributeSet);
    }

    public DotsProgressBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mPaintFill = new Paint(1);
        this.mPaint = new Paint(1);
        this.mIndex = 0;
        this.margin = 6;
        this.mDotCount = 3;
        this.orientation = Orientation.VERTICAL;
        this.paintFillColor = -1;
        this.paintColor = 855638016;
        init(context, attributeSet);
    }

    private void init(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.DotsProgressBar, 0, 0);
        this.orientation = Orientation.values()[typedArrayObtainStyledAttributes.getInt(R.styleable.DotsProgressBar_orientation, Orientation.VERTICAL.ordinal())];
        this.paintFillColor = typedArrayObtainStyledAttributes.getColor(R.styleable.DotsProgressBar_paint_fill_color, -1);
        this.paintColor = typedArrayObtainStyledAttributes.getColor(R.styleable.DotsProgressBar_paint_color, 855638016);
        typedArrayObtainStyledAttributes.recycle();
        this.mRadius = context.getResources().getDimension(R.dimen.margin_xsmall);
        Paint paint = this.mPaintFill;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.mPaintFill.setColor(this.paintFillColor);
        this.mPaint.setStyle(style);
        this.mPaint.setColor(this.paintColor);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = 0;
        if (this.orientation == Orientation.VERTICAL) {
            float f = this.widthSize / 2.0f;
            float f2 = this.heightSize;
            int i2 = this.mDotCount;
            float fConvertDpToPixel = ((f2 - ((i2 * this.mRadius) * 2.0f)) - ((i2 - 1) * ViewUtil.convertDpToPixel(this.margin, getContext()))) / 2.0f;
            while (i < this.mDotCount) {
                if (i == this.mIndex) {
                    canvas.drawCircle(f, fConvertDpToPixel, this.mRadius, this.mPaintFill);
                } else {
                    canvas.drawCircle(f, fConvertDpToPixel, this.mRadius, this.mPaint);
                }
                fConvertDpToPixel += (this.mRadius * 2.0f) + ViewUtil.convertDpToPixel(this.margin, getContext());
                i++;
            }
            return;
        }
        float f3 = this.widthSize;
        int i3 = this.mDotCount;
        float fConvertDpToPixel2 = ((f3 - ((i3 * this.mRadius) * 2.0f)) - ((i3 - 1) * ViewUtil.convertDpToPixel(this.margin, getContext()))) / 2.0f;
        float f4 = this.heightSize - this.mRadius;
        while (i < this.mDotCount) {
            if (i == this.mIndex) {
                canvas.drawCircle(fConvertDpToPixel2, f4, this.mRadius, this.mPaintFill);
            } else {
                canvas.drawCircle(fConvertDpToPixel2, f4, this.mRadius, this.mPaint);
            }
            fConvertDpToPixel2 += (this.mRadius * 2.0f) + ViewUtil.convertDpToPixel(this.margin, getContext());
            i++;
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.orientation == Orientation.VERTICAL) {
            this.widthSize = (((int) this.mRadius) * 2) + getPaddingBottom() + getPaddingTop();
            this.heightSize = View.MeasureSpec.getSize(i2);
        } else {
            this.widthSize = View.MeasureSpec.getSize(i);
            this.heightSize = (((int) this.mRadius) * 2) + getPaddingBottom() + getPaddingTop();
        }
        setMeasuredDimension(this.widthSize, this.heightSize);
    }

    public void setActiveDot(int i) {
        this.mIndex = i;
        invalidate();
    }

    public void setDotsCount(int i) {
        this.mDotCount = i;
    }
}
