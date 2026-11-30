package com.disney.wdpro.support.views;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.baidu.platform.comapi.map.MapBundleKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0014J\u000e\u0010\u001f\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\rJ\u000e\u0010!\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u0007J\u000e\u0010#\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020\u0013J\u000e\u0010%\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020\u0013R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0013X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/disney/wdpro/support/views/WatermarkView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "paint", "Landroid/graphics/Paint;", "watermarkText", "", "getWatermarkText", "()Ljava/lang/String;", "setWatermarkText", "(Ljava/lang/String;)V", "watermarkRotation", "", "getWatermarkRotation", "()F", "setWatermarkRotation", "(F)V", "minGapRatio", "MAX_COLUMNS", "MAX_ROWS", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "updateText", "text", "updateAlpha", "alpha", "updateTextSize", MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE, "updateRotationAngle", "angle", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WatermarkView extends View {
    private final int MAX_COLUMNS;
    private final int MAX_ROWS;
    private final float minGapRatio;
    private final Paint paint;
    private float watermarkRotation;
    private String watermarkText;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WatermarkView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WatermarkView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WatermarkView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        paint.setColor(436207616);
        paint.setTextSize(48.0f);
        paint.setAntiAlias(true);
        paint.setTextAlign(Paint.Align.CENTER);
        this.paint = paint;
        this.watermarkText = "Android H5";
        this.watermarkRotation = -45.0f;
        this.minGapRatio = 1.5f;
        this.MAX_COLUMNS = 60;
        this.MAX_ROWS = 60;
    }

    public /* synthetic */ WatermarkView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final float getWatermarkRotation() {
        return this.watermarkRotation;
    }

    public final String getWatermarkText() {
        return this.watermarkText;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00a3  */
    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        float f;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0.0f || measuredHeight <= 0.0f) {
            return;
        }
        float fMeasureText = this.paint.measureText(this.watermarkText) * this.minGapRatio;
        double radians = (float) Math.toRadians(this.watermarkRotation);
        float fAbs = (Math.abs((float) Math.cos(radians)) * fMeasureText) + 50.0f;
        float fAbs2 = fMeasureText * Math.abs((float) Math.sin(radians));
        int iMin = Math.min(((int) (measuredWidth / fAbs)) + 5, this.MAX_COLUMNS);
        int iMin2 = Math.min(((int) (measuredHeight / fAbs2)) + 5, this.MAX_ROWS);
        float f2 = (-fAbs) * 5.0f;
        float f3 = 1.0f * fAbs2;
        canvas.save();
        canvas.rotate(this.watermarkRotation, 0.0f, 0.0f);
        for (int i = 0; i < iMin2; i++) {
            int i2 = 0;
            while (i2 < iMin) {
                float f4 = (i2 * fAbs) + f2;
                float f5 = (i * fAbs2) + f3;
                float f6 = 2;
                if (f4 > (-measuredWidth) * f6) {
                    float f7 = 3;
                    if (f4 < measuredWidth * f7) {
                        f = measuredWidth;
                        if (f5 > (-measuredHeight) * f6 && f5 < f7 * measuredHeight) {
                            canvas.drawText(this.watermarkText, f4, f5, this.paint);
                        }
                    } else {
                        f = measuredWidth;
                    }
                } else {
                    f = measuredWidth;
                }
                i2++;
                measuredWidth = f;
            }
        }
        canvas.restore();
    }

    public final void setWatermarkRotation(float f) {
        this.watermarkRotation = f;
    }

    public final void setWatermarkText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.watermarkText = str;
    }

    public final void updateAlpha(int alpha) {
        this.paint.setColor((alpha << 24) | (this.paint.getColor() & 16777215));
        invalidate();
    }

    public final void updateRotationAngle(float angle) {
        this.watermarkRotation = angle;
        invalidate();
    }

    public final void updateText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.watermarkText = text;
        invalidate();
    }

    public final void updateTextSize(float size) {
        this.paint.setTextSize(size);
        invalidate();
    }
}
