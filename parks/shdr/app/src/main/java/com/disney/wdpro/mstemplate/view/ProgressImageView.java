package com.disney.wdpro.mstemplate.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.disney.wdpro.mstemplate.R;
import com.disney.wdpro.mstemplate.utils.ExtendedKt;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u001d\u001a\u00020\u001eH\u0002J(\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u0007H\u0014J\u0010\u0010$\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020&H\u0014R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/disney/wdpro/mstemplate/view/ProgressImageView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "borderPaint", "Landroid/graphics/Paint;", "progressPaint", UIProperty.borderWidth, "", "progressWidth", UIProperty.borderColor, "progressColor", UIProperty.action_value, NotificationCompat.CATEGORY_PROGRESS, "getProgress", "()I", "setProgress", "(I)V", "borderPath", "Landroid/graphics/Path;", "progressPath", "pathMeasure", "Landroid/graphics/PathMeasure;", "setupPaints", "", "onSizeChanged", "w", "h", "oldw", "oldh", "onDraw", "canvas", "Landroid/graphics/Canvas;", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ProgressImageView extends View {
    private int borderColor;
    private final Paint borderPaint;
    private final Path borderPath;
    private float borderWidth;
    private final PathMeasure pathMeasure;
    private int progress;
    private int progressColor;
    private final Paint progressPaint;
    private final Path progressPath;
    private float progressWidth;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProgressImageView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProgressImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProgressImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.borderPaint = new Paint(1);
        this.progressPaint = new Paint(1);
        this.borderWidth = ExtendedKt.dpToPx(4.0f);
        this.progressWidth = ExtendedKt.dpToPx(6.0f);
        this.borderColor = Color.parseColor("#99FFFFFF");
        this.progressColor = Color.parseColor("#FFE9AC");
        this.borderPath = new Path();
        this.progressPath = new Path();
        this.pathMeasure = new PathMeasure();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ProgressImageView);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.borderWidth = typedArrayObtainStyledAttributes.getDimension(R.styleable.ProgressImageView_piv_borderWidth, this.borderWidth);
        this.borderColor = typedArrayObtainStyledAttributes.getColor(R.styleable.ProgressImageView_piv_borderColor, this.borderColor);
        this.progressColor = typedArrayObtainStyledAttributes.getColor(R.styleable.ProgressImageView_piv_progressColor, this.progressColor);
        setProgress(typedArrayObtainStyledAttributes.getInt(R.styleable.ProgressImageView_piv_progress, this.progress));
        typedArrayObtainStyledAttributes.recycle();
        setLayerType(1, null);
        setupPaints();
    }

    public /* synthetic */ ProgressImageView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final void setupPaints() {
        this.borderPaint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.borderPaint.setColor(this.borderColor);
        this.borderPaint.setStrokeWidth(this.borderWidth);
        this.progressPaint.setStyle(Paint.Style.STROKE);
        this.progressPaint.setColor(this.progressColor);
        this.progressPaint.setStrokeWidth(this.progressWidth);
        this.progressPaint.setStrokeCap(Paint.Cap.ROUND);
    }

    public final int getProgress() {
        return this.progress;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        canvas.drawPath(this.borderPath, this.borderPaint);
        if (this.progress > 0) {
            this.pathMeasure.setPath(this.borderPath, false);
            float length = this.pathMeasure.getLength();
            float fCoerceAtLeast = RangesKt.coerceAtLeast(0.0f - (((this.borderWidth / 2.0f) / length) * length), 0.0f);
            float f = (length * this.progress) / 100.0f;
            Paint paint = this.progressPaint;
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            Paint paint2 = this.progressPaint;
            Paint.Cap cap = Paint.Cap.ROUND;
            paint2.setStrokeCap(cap);
            this.progressPath.reset();
            this.pathMeasure.getSegment(fCoerceAtLeast, f, this.progressPath, true);
            canvas.drawPath(this.progressPath, this.progressPaint);
            if (this.progress >= 100) {
                this.progressPaint.setStyle(style);
                this.progressPaint.setStrokeCap(cap);
                canvas.drawPath(this.borderPath, this.progressPaint);
            }
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        float f = this.borderWidth / 2;
        RectF rectF = new RectF(f, f, w - f, h - f);
        this.borderPath.reset();
        this.borderPath.moveTo(rectF.left, rectF.top);
        this.borderPath.lineTo(rectF.right, rectF.top);
        this.borderPath.lineTo(rectF.right, rectF.bottom);
        this.borderPath.lineTo(rectF.left, rectF.bottom);
        this.borderPath.close();
    }

    public final void setProgress(int i) {
        if (i < 0) {
            i = 0;
        } else if (i > 100) {
            i = 100;
        }
        this.progress = i;
        invalidate();
    }
}
