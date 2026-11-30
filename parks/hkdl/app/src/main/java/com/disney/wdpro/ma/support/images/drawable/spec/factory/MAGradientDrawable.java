package com.disney.wdpro.ma.support.images.drawable.spec.factory;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0014J\u0014\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u0013H\u0002J\u0010\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0012\u0010\u001b\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u001aH\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MAGradientDrawable;", "Landroid/graphics/drawable/Drawable;", "type", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MAGradientDrawableSpec$GradientType;", "orientation", "Landroid/graphics/drawable/GradientDrawable$Orientation;", "colors", MMEConstants.EMPTY, "positions", MMEConstants.EMPTY, "<init>", "(Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MAGradientDrawableSpec$GradientType;Landroid/graphics/drawable/GradientDrawable$Orientation;[I[F)V", "paint", "Landroid/graphics/Paint;", "onBoundsChange", MMEConstants.EMPTY, "bounds", "Landroid/graphics/Rect;", "getPointsBasedOnOrientation", "Lkotlin/Pair;", "Landroid/graphics/PointF;", "draw", "canvas", "Landroid/graphics/Canvas;", "setAlpha", "alpha", MMEConstants.EMPTY, "setColorFilter", "colorFilter", "Landroid/graphics/ColorFilter;", "getOpacity", "ma-images_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final class MAGradientDrawable extends Drawable {
    private final int[] colors;
    private final GradientDrawable.Orientation orientation;
    private final Paint paint;
    private final float[] positions;
    private final MAGradientDrawableSpec.GradientType type;

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GradientDrawable.Orientation.values().length];
            try {
                iArr[GradientDrawable.Orientation.TOP_BOTTOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GradientDrawable.Orientation.TR_BL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GradientDrawable.Orientation.RIGHT_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[GradientDrawable.Orientation.BR_TL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[GradientDrawable.Orientation.BOTTOM_TOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[GradientDrawable.Orientation.BL_TR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[GradientDrawable.Orientation.LEFT_RIGHT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public MAGradientDrawable(MAGradientDrawableSpec.GradientType gradientType, GradientDrawable.Orientation orientation, int[] iArr, float[] fArr) {
        Intrinsics.checkNotNullParameter(gradientType, "type");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        Intrinsics.checkNotNullParameter(iArr, "colors");
        this.type = gradientType;
        this.orientation = orientation;
        this.colors = iArr;
        this.positions = fArr;
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        this.paint = paint;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x002d. Please report as an issue. */
    private final Pair<PointF, PointF> getPointsBasedOnOrientation() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        RectF rectF = new RectF(getBounds().left, getBounds().top, getBounds().right, getBounds().bottom);
        switch (WhenMappings.$EnumSwitchMapping$0[this.orientation.ordinal()]) {
            case 1:
                f = rectF.left;
                f2 = rectF.top;
                f3 = rectF.bottom;
                f7 = f3 * 1.0f;
                f4 = f;
                break;
            case InMobileRootLogCallback.f210442 /* 2 */:
                f = rectF.right;
                f2 = rectF.top;
                f4 = rectF.left * 1.0f;
                f5 = rectF.bottom;
                f7 = f5 * 1.0f;
                break;
            case 3:
                f = rectF.right;
                f2 = rectF.top;
                f6 = rectF.left;
                f4 = f6 * 1.0f;
                f7 = f2;
                break;
            case 4:
                f = rectF.right;
                f2 = rectF.bottom;
                f4 = rectF.left * 1.0f;
                f5 = rectF.top;
                f7 = f5 * 1.0f;
                break;
            case 5:
                f = rectF.left;
                f2 = rectF.bottom;
                f3 = rectF.top;
                f7 = f3 * 1.0f;
                f4 = f;
                break;
            case 6:
                f = rectF.left;
                f2 = rectF.bottom;
                f4 = rectF.right * 1.0f;
                f5 = rectF.top;
                f7 = f5 * 1.0f;
                break;
            case 7:
                f = rectF.left;
                f2 = rectF.top;
                f6 = rectF.right;
                f4 = f6 * 1.0f;
                f7 = f2;
                break;
            default:
                f = rectF.left;
                f2 = rectF.top;
                f4 = rectF.right * 1.0f;
                f5 = rectF.bottom;
                f7 = f5 * 1.0f;
                break;
        }
        return new Pair<>(new PointF(f, f2), new PointF(f4, f7));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.drawRect(getBounds(), this.paint);
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated(message = "Deprecated in Java")
    public int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        super.onBoundsChange(bounds);
        Pair<PointF, PointF> pointsBasedOnOrientation = getPointsBasedOnOrientation();
        PointF pointF = (PointF) pointsBasedOnOrientation.component1();
        PointF pointF2 = (PointF) pointsBasedOnOrientation.component2();
        this.paint.setShader(new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, this.colors, this.positions, Shader.TileMode.CLAMP));
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        this.paint.setAlpha(alpha);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.paint.setColorFilter(colorFilter);
    }

    public /* synthetic */ MAGradientDrawable(MAGradientDrawableSpec.GradientType gradientType, GradientDrawable.Orientation orientation, int[] iArr, float[] fArr, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? MAGradientDrawableSpec.GradientType.AXIAL : gradientType, (i & 2) != 0 ? GradientDrawable.Orientation.TOP_BOTTOM : orientation, iArr, (i & 8) != 0 ? null : fArr);
    }
}
