package com.disney.wdpro.facilityui.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.disney.wdpro.facilityui.R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001b\u001cB'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ(\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007H\u0014J\b\u0010\u0011\u001a\u00020\fH\u0016J\b\u0010\u0012\u001a\u00020\fH\u0002J\u0010\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0014J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0007H\u0002J\u0010\u0010\u0019\u001a\u00020\f2\b\b\u0001\u0010\u001a\u001a\u00020\u0007R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/facilityui/views/CustomizeCropImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mScaleTypeMatrixExt", "onSizeChanged", "", "w", "h", "oldw", "oldh", "requestLayout", "handScaleTypeMatrixExt", "onDraw", "canvas", "Landroid/graphics/Canvas;", "dp2px", "", "dpValue", "setScaleTypeMatrixExt", "scaleTypeMatrixExt", "Companion", "ScaleTypeMatrixExt", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CustomizeCropImageView extends AppCompatImageView {
    public static final int SCALE_TYPE_MATRIX_CENTER_CROP = 3;
    public static final int SCALE_TYPE_MATRIX_LEFT_CROP = 1;
    public static final int SCALE_TYPE_MATRIX_RIGHT_CROP = 2;
    private int mScaleTypeMatrixExt;

    @Retention(RetentionPolicy.RUNTIME)
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/disney/wdpro/facilityui/views/CustomizeCropImageView$ScaleTypeMatrixExt;", "", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public @interface ScaleTypeMatrixExt {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomizeCropImageView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomizeCropImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomizeCropImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ImageViewExt);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.mScaleTypeMatrixExt = typedArrayObtainStyledAttributes.getInt(R.styleable.ImageViewExt_ive_scale_type_matrix_ext, -1);
        typedArrayObtainStyledAttributes.recycle();
    }

    public /* synthetic */ CustomizeCropImageView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final float dp2px(int dpValue) {
        return TypedValue.applyDimension(1, dpValue, getResources().getDisplayMetrics());
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005b  */
    private final void handScaleTypeMatrixExt() {
        float f;
        if (getScaleType() != ImageView.ScaleType.MATRIX || this.mScaleTypeMatrixExt == -1 || getDrawable() == null) {
            return;
        }
        int intrinsicWidth = getDrawable().getIntrinsicWidth();
        int intrinsicHeight = getDrawable().getIntrinsicHeight();
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
        Matrix matrix = new Matrix();
        int i = intrinsicWidth * height;
        int i2 = width * intrinsicHeight;
        if (i <= i2) {
            if (i >= i2) {
                setScaleType(ImageView.ScaleType.CENTER);
                return;
            }
            float f2 = height / intrinsicHeight;
            matrix.setScale(f2, f2);
            int i3 = (int) (intrinsicWidth * f2);
            matrix.postTranslate(i3 > width ? i3 - width : width - i3, 0.0f);
            setImageMatrix(matrix);
            return;
        }
        float f3 = height / intrinsicHeight;
        int i4 = this.mScaleTypeMatrixExt;
        if (i4 == 1) {
            f = 0.0f;
        } else if (i4 == 2) {
            f = width - (intrinsicWidth * f3);
        } else if (i4 != 3) {
            f = 0.0f;
        } else {
            f = (width - (intrinsicWidth * f3)) * 0.5f;
        }
        matrix.setScale(f3, f3);
        matrix.postTranslate(MathKt.roundToInt(f), MathKt.roundToInt(0.0f));
        setImageMatrix(matrix);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (getDrawable() == null) {
            super.onDraw(canvas);
            return;
        }
        Path path = new Path();
        path.addRoundRect(new RectF(0.0f, 0.0f, getWidth(), getHeight()), new float[]{0.0f, 0.0f, dp2px(12), dp2px(12), dp2px(12), dp2px(12), 0.0f, 0.0f}, Path.Direction.CW);
        int iSave = canvas.save();
        canvas.clipPath(path);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        handScaleTypeMatrixExt();
    }

    @Override // android.view.View
    public void requestLayout() {
        super.requestLayout();
        handScaleTypeMatrixExt();
    }

    public final void setScaleTypeMatrixExt(@ScaleTypeMatrixExt int scaleTypeMatrixExt) {
        this.mScaleTypeMatrixExt = scaleTypeMatrixExt;
        requestLayout();
    }
}
