package com.disney.wdpro.ma.support.images.drawable;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import androidx.core.content.res.ResourcesCompat;
import com.disney.wdpro.ma.support.images.R$font;
import com.disney.wdpro.support.util.ViewUtil;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MAFontDrawable.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\t\u0012\b\b\u0003\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\tH\u0016J\b\u0010\u0018\u001a\u00020\tH\u0016J\b\u0010\u0019\u001a\u00020\tH\u0017J\u0010\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\tH\u0016J\u0012\u0010\u001c\u001a\u00020\u00142\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/support/images/drawable/MAFontDrawable;", "Landroid/graphics/drawable/Drawable;", "context", "Landroid/content/Context;", "text", "", "sizeInDp", "", "color", "", "font", "cropStrategy", "Lcom/disney/wdpro/ma/support/images/drawable/MAFontDrawableCropStrategy;", "(Landroid/content/Context;Ljava/lang/String;FIILcom/disney/wdpro/ma/support/images/drawable/MAFontDrawableCropStrategy;)V", "drawingPath", "Landroid/graphics/Path;", "drawingSize", "fontPaint", "Landroid/graphics/Paint;", "draw", "", "canvas", "Landroid/graphics/Canvas;", "getIntrinsicHeight", "getIntrinsicWidth", "getOpacity", "setAlpha", "alpha", "setColorFilter", "colorFilter", "Landroid/graphics/ColorFilter;", "ma-images_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MAFontDrawable extends Drawable {
    private final MAFontDrawableCropStrategy cropStrategy;
    private final Path drawingPath;
    private final int drawingSize;
    private final Paint fontPaint;
    private final String text;

    @Override // android.graphics.drawable.Drawable
    @Deprecated(message = "Deprecated in Java")
    public int getOpacity() {
        return -3;
    }

    public /* synthetic */ MAFontDrawable(Context context, String str, float f, int i, int i2, MAFontDrawableCropStrategy mAFontDrawableCropStrategy, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, f, i, (i3 & 16) != 0 ? R$font.peptasia : i2, mAFontDrawableCropStrategy);
    }

    public MAFontDrawable(Context context, String text, float f, int i, int i2, MAFontDrawableCropStrategy cropStrategy) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(cropStrategy, "cropStrategy");
        this.text = text;
        this.cropStrategy = cropStrategy;
        Paint paint = new Paint();
        this.fontPaint = paint;
        this.drawingSize = ViewUtil.convertDpToPixel(f, context);
        this.drawingPath = new Path();
        paint.setTypeface(ResourcesCompat.getFont(context, i2));
        paint.setStyle(Paint.Style.FILL);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setUnderlineText(false);
        paint.setAntiAlias(false);
        paint.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_ATOP));
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.drawingSize;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.drawingSize;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        if (alpha != this.fontPaint.getAlpha()) {
            this.fontPaint.setAlpha(alpha);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.fontPaint.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.drawingPath.reset();
        this.cropStrategy.crop(canvas, getBounds().height(), getBounds().height());
        this.fontPaint.setTextSize(getBounds().height());
        Paint paint = this.fontPaint;
        paint.getTextPath(this.text, 0, 1, paint.getTextSize() / 2, this.fontPaint.getTextSize(), this.drawingPath);
        this.drawingPath.close();
        canvas.drawPath(this.drawingPath, this.fontPaint);
    }
}
