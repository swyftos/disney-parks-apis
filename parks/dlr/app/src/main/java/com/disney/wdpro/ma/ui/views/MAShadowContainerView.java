package com.disney.wdpro.ma.ui.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import com.disney.wdpro.ma.ui.R;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \f2\u00020\u0001:\u0003\n\u000b\fB'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/ui/views/MAShadowContainerView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "ShadowConfig", "MAShadowView", "Companion", "ma-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAShadowContainerView extends FrameLayout {

    @NotNull
    private static final String DEFAULT_SHADOW_CENTER_COLOR = "#DDDDDD";

    @NotNull
    private static final String DEFAULT_SHADOW_START_COLOR = "#7F7F7F";

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ(\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0007H\u0014J\u0010\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\"H\u0014J\n\u0010#\u001a\u0004\u0018\u00010\u0016H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ma/ui/views/MAShadowContainerView$MAShadowView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "paint", "Landroid/graphics/Paint;", "shadowStartColor", "shadowCenterColor", "shadowEndColor", "blurRadius", "", "blurMaskFilter", "Landroid/graphics/BlurMaskFilter;", "rect", "Landroid/graphics/RectF;", "gradient", "Landroid/graphics/RadialGradient;", "initConfig", "", "shadowConfig", "Lcom/disney/wdpro/ma/ui/views/MAShadowContainerView$ShadowConfig;", "onSizeChanged", "w", "h", "oldw", "oldh", "onDraw", "canvas", "Landroid/graphics/Canvas;", "getRadialGradient", "ma-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class MAShadowView extends View {

        @NotNull
        private BlurMaskFilter blurMaskFilter;
        private float blurRadius;

        @Nullable
        private RadialGradient gradient;

        @NotNull
        private final Paint paint;

        @NotNull
        private RectF rect;
        private int shadowCenterColor;
        private int shadowEndColor;
        private int shadowStartColor;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public MAShadowView(@NotNull Context context) {
            this(context, null, 0, 6, null);
            Intrinsics.checkNotNullParameter(context, "context");
        }

        private final RadialGradient getRadialGradient() {
            if (getHeight() == 0 || getWidth() == 0) {
                return null;
            }
            return new RadialGradient(getWidth() / 2, getHeight() / 2, getWidth() + (getWidth() / 2), new int[]{this.shadowStartColor, this.shadowCenterColor, this.shadowEndColor}, new float[]{0.0f, 0.3f, 1.0f}, Shader.TileMode.CLAMP);
        }

        public final void initConfig(@NotNull ShadowConfig shadowConfig) {
            Intrinsics.checkNotNullParameter(shadowConfig, "shadowConfig");
            this.shadowStartColor = ((Number) ResultKt.successOr(shadowConfig.getShadowStartColor().toColorInt(getContext()), Integer.valueOf(this.shadowStartColor))).intValue();
            this.shadowCenterColor = ((Number) ResultKt.successOr(shadowConfig.getShadowCenterColor().toColorInt(getContext()), Integer.valueOf(this.shadowCenterColor))).intValue();
            this.shadowEndColor = ((Number) ResultKt.successOr(shadowConfig.getShadowEndColor().toColorInt(getContext()), Integer.valueOf(this.shadowEndColor))).intValue();
            this.blurRadius = shadowConfig.getBlurRadius();
            this.blurMaskFilter = new BlurMaskFilter(this.blurRadius, BlurMaskFilter.Blur.NORMAL);
            this.gradient = getRadialGradient();
            invalidate();
            requestLayout();
        }

        @Override // android.view.View
        protected void onDraw(@NotNull Canvas canvas) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            this.paint.setColor(this.shadowStartColor);
            this.paint.setMaskFilter(this.blurMaskFilter);
            this.paint.setShader(this.gradient);
            canvas.drawOval(this.rect, this.paint);
        }

        @Override // android.view.View
        protected void onSizeChanged(int w, int h, int oldw, int oldh) {
            super.onSizeChanged(w, h, oldw, oldh);
            this.rect = new RectF(0.0f, 0.0f, getWidth(), getHeight());
            this.gradient = getRadialGradient();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public MAShadowView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
            this(context, attributeSet, 0, 4, null);
            Intrinsics.checkNotNullParameter(context, "context");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public MAShadowView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
            super(context, attributeSet, i);
            Intrinsics.checkNotNullParameter(context, "context");
            Paint paint = new Paint(1);
            paint.setStyle(Paint.Style.FILL);
            this.paint = paint;
            this.shadowStartColor = Color.parseColor(MAShadowContainerView.DEFAULT_SHADOW_START_COLOR);
            this.shadowCenterColor = Color.parseColor(MAShadowContainerView.DEFAULT_SHADOW_CENTER_COLOR);
            this.shadowEndColor = -1;
            this.blurRadius = 24.0f;
            this.blurMaskFilter = new BlurMaskFilter(this.blurRadius, BlurMaskFilter.Blur.NORMAL);
            this.rect = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        }

        public /* synthetic */ MAShadowView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\t\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/ui/views/MAShadowContainerView$ShadowConfig;", "", "shadowStartColor", "Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "shadowCenterColor", "shadowEndColor", "blurRadius", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;F)V", "getShadowStartColor", "()Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "getShadowCenterColor", "getShadowEndColor", "getBlurRadius", "()F", "ma-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ShadowConfig {
        private final float blurRadius;

        @NotNull
        private final MAColorType shadowCenterColor;

        @NotNull
        private final MAColorType shadowEndColor;

        @NotNull
        private final MAColorType shadowStartColor;

        public ShadowConfig() {
            this(null, null, null, 0.0f, 15, null);
        }

        public final float getBlurRadius() {
            return this.blurRadius;
        }

        @NotNull
        public final MAColorType getShadowCenterColor() {
            return this.shadowCenterColor;
        }

        @NotNull
        public final MAColorType getShadowEndColor() {
            return this.shadowEndColor;
        }

        @NotNull
        public final MAColorType getShadowStartColor() {
            return this.shadowStartColor;
        }

        public ShadowConfig(@NotNull MAColorType mAColorType, @NotNull MAColorType mAColorType2, @NotNull MAColorType mAColorType3, float f) {
            Intrinsics.checkNotNullParameter(mAColorType, "shadowStartColor");
            Intrinsics.checkNotNullParameter(mAColorType2, "shadowCenterColor");
            Intrinsics.checkNotNullParameter(mAColorType3, "shadowEndColor");
            this.shadowStartColor = mAColorType;
            this.shadowCenterColor = mAColorType2;
            this.shadowEndColor = mAColorType3;
            this.blurRadius = f;
        }

        public /* synthetic */ ShadowConfig(MAColorType mAColorType, MAColorType mAColorType2, MAColorType mAColorType3, float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? new MAColorType.MAHexColor(MAShadowContainerView.DEFAULT_SHADOW_START_COLOR) : mAColorType, (i & 2) != 0 ? new MAColorType.MAHexColor(MAShadowContainerView.DEFAULT_SHADOW_CENTER_COLOR) : mAColorType2, (i & 4) != 0 ? new MAColorType.MAIntColor(-1) : mAColorType3, (i & 8) != 0 ? 24.0f : f);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAShadowContainerView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAShadowContainerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAShadowContainerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setClipChildren(false);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MAShadowView, 0, 0);
        try {
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.MAShadowView_shadowHeight, 0);
            int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.MAShadowView_shadowWidth, 0);
            int color = typedArrayObtainStyledAttributes.getColor(R.styleable.MAShadowView_shadowStartColor, Color.parseColor(DEFAULT_SHADOW_START_COLOR));
            int color2 = typedArrayObtainStyledAttributes.getColor(R.styleable.MAShadowView_shadowCenterColor, Color.parseColor(DEFAULT_SHADOW_CENTER_COLOR));
            int color3 = typedArrayObtainStyledAttributes.getColor(R.styleable.MAShadowView_shadowEndColor, -1);
            typedArrayObtainStyledAttributes.recycle();
            MAShadowView mAShadowView = new MAShadowView(context, attributeSet, i);
            mAShadowView.initConfig(new ShadowConfig(new MAColorType.MAIntColor(color), new MAColorType.MAIntColor(color2), new MAColorType.MAIntColor(color3), 0.0f, 8, null));
            FrameLayout.LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            layoutParamsGenerateDefaultLayoutParams.width = dimensionPixelSize2;
            layoutParamsGenerateDefaultLayoutParams.height = dimensionPixelSize;
            layoutParamsGenerateDefaultLayoutParams.gravity = 17;
            addView(mAShadowView, layoutParamsGenerateDefaultLayoutParams);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public /* synthetic */ MAShadowContainerView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
