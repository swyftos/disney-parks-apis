package com.disney.wdpro.support.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.disney.wdpro.support.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class BadgeViewUtil {
    public static final int MAX_UNREAD_NUMBER = 99;
    private int badgeHeight;
    private int badgeWidth;
    private Context context;
    private int count;
    private int defaultBackgroundColor;
    private int defaultRadius;
    private int defaultRadiusDp;
    private int defaultRightPadding;
    private int defaultTextColor;
    private int defaultTextSize;
    private int defaultTopPadding;
    boolean isShowBadge;
    private String message;
    private Paint paint;
    private RectF rectF;
    private Paint textPaint;
    private View view;
    private int viewHeight;
    private int viewWidth;

    public BadgeViewUtil(View view, Context context) {
        this.defaultRadiusDp = 8;
        this.defaultRadius = 0;
        this.defaultBackgroundColor = Color.parseColor("#FF4605");
        this.defaultTextColor = -1;
        this.defaultTextSize = 11;
        this.isShowBadge = true;
        this.message = "";
        this.view = view;
        this.context = context;
        init();
    }

    public BadgeViewUtil(View view, Context context, AttributeSet attributeSet) {
        this.defaultRadiusDp = 8;
        this.defaultRadius = 0;
        this.defaultBackgroundColor = Color.parseColor("#FF4605");
        this.defaultTextColor = -1;
        this.defaultTextSize = 11;
        this.isShowBadge = true;
        this.message = "";
        this.view = view;
        this.context = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.BadgeViewUtil);
        this.defaultTopPadding = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.BadgeViewUtil_badge_padding_top, 0);
        this.defaultRightPadding = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.BadgeViewUtil_badge_padding_right, 0);
        this.count = typedArrayObtainStyledAttributes.getInteger(R.styleable.BadgeViewUtil_badge_count, 0);
        this.isShowBadge = typedArrayObtainStyledAttributes.getBoolean(R.styleable.BadgeViewUtil_badge_none_show, true);
        this.defaultBackgroundColor = typedArrayObtainStyledAttributes.getColor(R.styleable.BadgeViewUtil_badge_color, this.defaultBackgroundColor);
        init();
        typedArrayObtainStyledAttributes.recycle();
    }

    private void init() {
        Paint paint = new Paint(1);
        this.paint = paint;
        paint.setColor(this.defaultBackgroundColor);
        Paint paint2 = new Paint(1);
        this.textPaint = paint2;
        paint2.setColor(this.defaultTextColor);
        this.textPaint.setTextAlign(Paint.Align.CENTER);
        this.textPaint.setTextSize(12.0f);
        this.textPaint.setAntiAlias(true);
        this.textPaint.setFakeBoldText(true);
        resetCount();
    }

    private void resetCount() {
        resetCalculate();
        this.view.invalidate();
    }

    public int dip2px(float f) {
        return (int) ((f * this.context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void draw(Canvas canvas) {
        if (!this.isShowBadge || this.count <= 0) {
            return;
        }
        canvas.drawCircle((this.viewWidth - (this.badgeWidth / 2)) - this.defaultRightPadding, (this.badgeHeight / 2) + this.defaultTopPadding, this.defaultRadius, this.paint);
        this.message = this.count + "";
        if (this.count > 99) {
            this.message = "99+";
        }
        Paint.FontMetricsInt fontMetricsInt = this.textPaint.getFontMetricsInt();
        canvas.drawText(this.message, ((this.viewWidth - (this.badgeWidth / 2)) - this.defaultRightPadding) - 1.0f, ((((this.badgeHeight - fontMetricsInt.bottom) - fontMetricsInt.top) / 2) + this.defaultTopPadding) - 1, this.textPaint);
    }

    public int getBadgeHeight() {
        return this.badgeHeight;
    }

    public int getBadgeWidth() {
        return this.badgeWidth;
    }

    public int getCircleHeight() {
        return this.context.getResources().getDisplayMetrics().densityDpi <= 240 ? dip2px(this.defaultRadiusDp) + 2 : dip2px(this.defaultRadiusDp * 2);
    }

    public int getCount() {
        return this.count;
    }

    public int getNone() {
        return this.context.getResources().getDisplayMetrics().densityDpi <= 240 ? dip2px(this.defaultRadiusDp) : dip2px(this.defaultRadiusDp + 1);
    }

    public int getRectWidth() {
        return this.context.getResources().getDisplayMetrics().densityDpi <= 240 ? dip2px(this.defaultRadiusDp * 2) : dip2px((this.defaultRadiusDp * 2) + 9);
    }

    public void onSizeChanged(int i, int i2) {
        onSizeChanged(i, i2, true);
    }

    public void onSizeChanged(int i, int i2, boolean z) {
        if (z) {
            resetCalculate();
        }
        if (z) {
            i = this.badgeWidth;
        }
        this.viewWidth = i;
        if (z) {
            i2 = this.badgeHeight;
        }
        this.viewHeight = i2;
        int i3 = this.viewWidth;
        int i4 = i3 - this.badgeWidth;
        int i5 = this.defaultRightPadding;
        int i6 = this.defaultTopPadding;
        this.rectF = new RectF(i4 - i5, i6, i3 - i5, this.badgeHeight + i6);
    }

    public void resetCalculate() {
        if (this.count > 0) {
            this.badgeWidth = getCircleHeight();
            this.badgeHeight = getCircleHeight();
            this.textPaint.setTextSize(this.count >= 10 ? this.context.getResources().getDimension(R.dimen.font_size_10) : this.context.getResources().getDimension(R.dimen.font_size_12));
        } else {
            int none = getNone();
            this.badgeWidth = none;
            this.badgeHeight = none;
        }
        this.defaultRadius = this.badgeWidth / 2;
    }

    public BadgeViewUtil setBackgroundColor(int i) {
        this.paint.setColor(i);
        this.view.invalidate();
        return this;
    }

    public BadgeViewUtil setCount(int i) {
        this.count = i;
        resetCount();
        return this;
    }

    public BadgeViewUtil setDefaultRadius(int i) {
        this.defaultRadiusDp = i;
        this.view.invalidate();
        return this;
    }

    public BadgeViewUtil setDefaultRightPadding(int i) {
        this.defaultRightPadding = i;
        this.view.invalidate();
        return this;
    }

    public BadgeViewUtil setDefaultTextColor(int i) {
        this.defaultTextColor = i;
        this.view.invalidate();
        return this;
    }

    public BadgeViewUtil setDefaultTopPadding(int i) {
        this.defaultTopPadding = i;
        this.view.invalidate();
        return this;
    }

    public BadgeViewUtil setShown(boolean z) {
        this.isShowBadge = z;
        this.view.invalidate();
        return this;
    }

    public BadgeViewUtil setTextColor(int i) {
        this.textPaint.setColor(i);
        this.view.invalidate();
        return this;
    }
}
