package com.disney.wdpro.ma.support.colorpicker.view.verticalseekbar;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import com.disney.wdpro.opp.dine.ui.util.AnimUtils;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u000e\u001a\u00020\u0003H\u0016J\b\u0010\u000f\u001a\u00020\u0003H\u0016J\b\u0010\u0010\u001a\u00020\u0003H\u0016J\b\u0010\u0011\u001a\u00020\u0003H\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000bH\u0014J\u0010\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0003H\u0016J\u0010\u0010\u001a\u001a\u00020\u00132\b\b\u0001\u0010\u001b\u001a\u00020\u0003J\u0012\u0010\u001c\u001a\u00020\u00132\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u0003H\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/support/colorpicker/view/verticalseekbar/MAColorThumbSelectorDrawable;", "Landroid/graphics/drawable/Drawable;", "colorSelectorSize", OppStringUtils.EMPTY_STRING, "borderSize", "borderInsetSize", "<init>", "(III)V", "colorSquarePaint", "Landroid/graphics/Paint;", "colorBounds", "Landroid/graphics/Rect;", "borderPaint", "borderBounds", "getIntrinsicWidth", "getIntrinsicHeight", "getMinimumHeight", "getMinimumWidth", "onBoundsChange", OppStringUtils.EMPTY_STRING, "bounds", "draw", "canvas", "Landroid/graphics/Canvas;", "setAlpha", "alpha", "setColor", "color", "setColorFilter", "colorFilter", "Landroid/graphics/ColorFilter;", "getOpacity", "ma-color-picker_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAColorThumbSelectorDrawable extends Drawable {

    @NotNull
    private Rect borderBounds;
    private final int borderInsetSize;

    @NotNull
    private final Paint borderPaint;
    private final int borderSize;

    @NotNull
    private Rect colorBounds;
    private final int colorSelectorSize;

    @NotNull
    private final Paint colorSquarePaint;

    public MAColorThumbSelectorDrawable(int i, int i2, int i3) {
        this.colorSelectorSize = i;
        this.borderSize = i2;
        this.borderInsetSize = i3;
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        this.colorSquarePaint = paint;
        Rect bounds = getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
        this.colorBounds = bounds;
        Paint paint2 = new Paint();
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(i2);
        paint2.setColor(-1);
        paint2.setShadowLayer(i2 / 2, AnimUtils.SCALE_DOWN, AnimUtils.SCALE_DOWN, -12303292);
        this.borderPaint = paint2;
        Rect bounds2 = getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds2, "getBounds(...)");
        this.borderBounds = bounds2;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.drawRect(this.colorBounds, this.colorSquarePaint);
        canvas.drawRect(getBounds(), this.borderPaint);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.colorSelectorSize;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.colorSelectorSize;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.colorSelectorSize;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.colorSelectorSize;
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated(message = "Deprecated in Java")
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(@NotNull Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        super.onBoundsChange(bounds);
        int i = bounds.left;
        int i2 = this.borderSize;
        int i3 = i + i2;
        int i4 = bounds.right - i2;
        int i5 = bounds.top + i2;
        int i6 = bounds.bottom - i2;
        this.colorBounds = bounds;
        int i7 = this.borderInsetSize;
        bounds.left = i3 + i7;
        bounds.right = i4 - i7;
        bounds.top = i5 + i7;
        bounds.bottom = i6 - i7;
        this.borderBounds = bounds;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        this.colorSquarePaint.setAlpha(alpha);
        invalidateSelf();
    }

    public final void setColor(int color) {
        this.colorSquarePaint.setColor(color);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
    }
}
