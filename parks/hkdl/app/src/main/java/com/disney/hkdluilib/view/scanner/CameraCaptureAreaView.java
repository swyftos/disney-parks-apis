package com.disney.hkdluilib.view.scanner;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.disney.hkdluilib.R;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0014J\u0006\u0010\u0016\u001a\u00020\fJ\u0006\u0010\u0017\u001a\u00020\fJ\u000e\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0007R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/disney/hkdluilib/view/scanner/CameraCaptureAreaView;", "Landroid/view/View;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "viewStyle", "rectangleSize", "", "isWithBorder", "", "borderColorRes", "transparentPaint", "Landroid/graphics/Paint;", "dispatchDraw", "", "canvas", "Landroid/graphics/Canvas;", "getRectangleBottom", "getRectangleTop", "setBorderColor", "colorRes", "Companion", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CameraCaptureAreaView extends View {
    public static final int STYLE_MIDDLE = 0;
    public static final int STYLE_TOP = 1;
    private int borderColorRes;
    private boolean isWithBorder;
    private float rectangleSize;
    private final Paint transparentPaint;
    private int viewStyle;
    public static final int $stable = 8;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CameraCaptureAreaView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
    }

    @Override // android.view.View
    protected void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.dispatchDraw(canvas);
        float width = getWidth() / 2.0f;
        float f = this.rectangleSize;
        float f2 = 2;
        RectF rectF = new RectF(width - (f / f2), getRectangleTop(), width + (f / f2), getRectangleBottom());
        if (this.isWithBorder) {
            Paint paint = new Paint();
            paint.setColor(this.borderColorRes);
            paint.setStyle(Paint.Style.STROKE);
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            paint.setStrokeWidth(CameraCaptureAreaViewKt.dpToPx(2, context));
            paint.setAntiAlias(true);
            canvas.drawRoundRect(rectF, 20.0f, 20.0f, paint);
        }
        canvas.drawRoundRect(rectF, 20.0f, 20.0f, this.transparentPaint);
    }

    public final float getRectangleBottom() {
        return this.viewStyle == 1 ? getHeight() / 2.0f : (getHeight() / 2.0f) + (this.rectangleSize / 2);
    }

    public final float getRectangleTop() {
        float height;
        float f;
        float f2;
        if (this.viewStyle == 1) {
            float height2 = getHeight() / 2.0f;
            f = this.rectangleSize;
            f2 = 2;
            height = height2 - (f / f2);
        } else {
            height = getHeight() / 2.0f;
            f = this.rectangleSize;
            f2 = 2;
        }
        return height - (f / f2);
    }

    public final void setBorderColor(int colorRes) {
        this.borderColorRes = androidx.core.content.a.getColor(getContext(), colorRes);
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CameraCaptureAreaView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CameraCaptureAreaView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        this.borderColorRes = -1;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.CameraCaptureAreaView, i, 0);
        try {
            this.rectangleSize = CameraCaptureAreaViewKt.dpToPx(typedArrayObtainStyledAttributes.getInteger(R.styleable.CameraCaptureAreaView_rectangleSize, 260), context);
            this.viewStyle = typedArrayObtainStyledAttributes.getInteger(R.styleable.CameraCaptureAreaView_viewStyle, 0);
            this.isWithBorder = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CameraCaptureAreaView_isWithBorder, false);
            typedArrayObtainStyledAttributes.recycle();
            Paint paint = new Paint();
            paint.setColor(0);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            this.transparentPaint = paint;
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public /* synthetic */ CameraCaptureAreaView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
