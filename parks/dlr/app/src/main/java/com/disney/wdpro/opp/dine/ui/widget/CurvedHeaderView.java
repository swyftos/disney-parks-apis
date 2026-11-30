package com.disney.wdpro.opp.dine.ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import com.disney.wdpro.opp.dine.ui.util.AnimUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020 2\u0006\u0010*\u001a\u00020 H\u0014J(\u0010+\u001a\u00020(2\u0006\u0010,\u001a\u00020 2\u0006\u0010-\u001a\u00020 2\u0006\u0010.\u001a\u00020 2\u0006\u0010/\u001a\u00020 H\u0014J\u0010\u00100\u001a\u00020(2\u0006\u00101\u001a\u000202H\u0014J\u001a\u00103\u001a\u00020(2\b\b\u0001\u00104\u001a\u00020 2\b\b\u0001\u00105\u001a\u00020 J\u001a\u00106\u001a\u00020(2\b\b\u0001\u00104\u001a\u00020 2\b\b\u0001\u00105\u001a\u00020 J\b\u00107\u001a\u00020(H\u0002R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0015@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001f\u001a\u00020 8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010!\u001a\u00020 8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\"\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0083\u000e¢\u0006\u0004\n\u0002\u0010#R\u0016\u0010$\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0083\u000e¢\u0006\u0004\n\u0002\u0010#R\u000e\u0010%\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/widget/CurvedHeaderView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "path", "Landroid/graphics/Path;", "getPath", "()Landroid/graphics/Path;", "setPath", "(Landroid/graphics/Path;)V", "paint", "Landroid/graphics/Paint;", "getPaint", "()Landroid/graphics/Paint;", "setPaint", "(Landroid/graphics/Paint;)V", "value", OppStringUtils.EMPTY_STRING, "curvatureHeight", "getCurvatureHeight", "()F", "setCurvatureHeight", "(F)V", "viewWidth", "viewHeight", "controlPointX", "controlPointY", "gradientStartColor", OppStringUtils.EMPTY_STRING, "gradientEndColor", "appliedStartColor", "Ljava/lang/Integer;", "appliedEndColor", "useDiagonalGradient", OppStringUtils.EMPTY_STRING, "onMeasure", OppStringUtils.EMPTY_STRING, "widthMeasureSpec", "heightMeasureSpec", "onSizeChanged", "w", "h", "oldw", "oldh", "onDraw", "canvas", "Landroid/graphics/Canvas;", "setGradient", "startColor", "endColor", "setMobileOrderPurpleHeaderGradient", "applyGradientShader", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CurvedHeaderView extends View {
    public static final int $stable = 8;

    @Nullable
    private Integer appliedEndColor;

    @Nullable
    private Integer appliedStartColor;
    private float controlPointX;
    private float controlPointY;
    private float curvatureHeight;
    private int gradientEndColor;
    private int gradientStartColor;

    @NotNull
    private Paint paint;

    @NotNull
    private Path path;
    private boolean useDiagonalGradient;
    private float viewHeight;
    private float viewWidth;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CurvedHeaderView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.path = new Path();
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setFlags(1);
        this.paint = paint;
        this.curvatureHeight = TypedValue.applyDimension(1, 32.0f, context.getResources().getDisplayMetrics());
        this.gradientStartColor = androidx.core.content.a.getColor(context, R.color.opp_dine_order_header_blue);
        this.gradientEndColor = androidx.core.content.a.getColor(context, R.color.opp_dine_order_header_purple);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.CurvedHeaderView, 0, 0);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.gradientStartColor = typedArrayObtainStyledAttributes.getColor(R.styleable.CurvedHeaderView_curvedHeaderViewGradientStartColor, this.gradientStartColor);
            this.gradientEndColor = typedArrayObtainStyledAttributes.getColor(R.styleable.CurvedHeaderView_curvedHeaderViewGradientEndColor, this.gradientEndColor);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private final void applyGradientShader() {
        if (this.viewWidth <= AnimUtils.SCALE_DOWN || this.viewHeight <= AnimUtils.SCALE_DOWN) {
            return;
        }
        Integer num = this.appliedStartColor;
        int iIntValue = num != null ? num.intValue() : this.gradientStartColor;
        Integer num2 = this.appliedEndColor;
        int iIntValue2 = num2 != null ? num2.intValue() : this.gradientEndColor;
        this.paint.setShader(this.useDiagonalGradient ? new LinearGradient(AnimUtils.SCALE_DOWN, this.viewHeight, this.viewWidth, AnimUtils.SCALE_DOWN, iIntValue, iIntValue2, Shader.TileMode.CLAMP) : new LinearGradient(AnimUtils.SCALE_DOWN, AnimUtils.SCALE_DOWN, this.viewWidth, AnimUtils.SCALE_DOWN, iIntValue, iIntValue2, Shader.TileMode.CLAMP));
    }

    public final float getCurvatureHeight() {
        return this.curvatureHeight;
    }

    @NotNull
    public final Paint getPaint() {
        return this.paint;
    }

    @NotNull
    public final Path getPath() {
        return this.path;
    }

    @Override // android.view.View
    protected void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        this.path.reset();
        this.path.moveTo(AnimUtils.SCALE_DOWN, AnimUtils.SCALE_DOWN);
        this.path.lineTo(AnimUtils.SCALE_DOWN, this.viewHeight);
        this.path.quadTo(this.controlPointX, this.controlPointY, this.viewWidth, this.viewHeight);
        this.path.lineTo(this.viewWidth, AnimUtils.SCALE_DOWN);
        this.path.lineTo(AnimUtils.SCALE_DOWN, AnimUtils.SCALE_DOWN);
        this.path.close();
        canvas.drawPath(this.path, this.paint);
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        this.viewWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        this.viewHeight = measuredHeight;
        this.controlPointX = this.viewWidth / 2;
        this.controlPointY = measuredHeight - this.curvatureHeight;
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        float f = w;
        this.viewWidth = f;
        float f2 = h;
        this.viewHeight = f2;
        this.controlPointX = f / 2;
        this.controlPointY = f2 - this.curvatureHeight;
        applyGradientShader();
    }

    public final void setCurvatureHeight(float f) {
        this.curvatureHeight = f;
        this.controlPointY = this.viewHeight - f;
        invalidate();
    }

    public final void setGradient(int startColor, int endColor) {
        setMobileOrderPurpleHeaderGradient(startColor, endColor);
    }

    public final void setMobileOrderPurpleHeaderGradient(int startColor, int endColor) {
        this.appliedStartColor = Integer.valueOf(startColor);
        this.appliedEndColor = Integer.valueOf(endColor);
        this.useDiagonalGradient = true;
        applyGradientShader();
        invalidate();
    }

    public final void setPaint(@NotNull Paint paint) {
        Intrinsics.checkNotNullParameter(paint, "<set-?>");
        this.paint = paint;
    }

    public final void setPath(@NotNull Path path) {
        Intrinsics.checkNotNullParameter(path, "<set-?>");
        this.path = path;
    }
}
