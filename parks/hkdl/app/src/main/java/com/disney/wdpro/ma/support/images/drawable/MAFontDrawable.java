package com.disney.wdpro.ma.support.images.drawable;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import com.disney.wdpro.ma.support.images.R;
import h4.h;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import v80.b0;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\t\u0012\b\b\u0003\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0014\u001a\u00020\tH\u0016J\b\u0010\u0015\u001a\u00020\tH\u0016J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\tH\u0016J\u0012\u0010\u0019\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010\u001c\u001a\u00020\tH\u0017J\u0010\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001fH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/support/images/drawable/MAFontDrawable;", "Landroid/graphics/drawable/Drawable;", "context", "Landroid/content/Context;", "text", MMEConstants.EMPTY, "sizeInDp", MMEConstants.EMPTY, "color", MMEConstants.EMPTY, "font", "cropStrategy", "Lcom/disney/wdpro/ma/support/images/drawable/MAFontDrawableCropStrategy;", "<init>", "(Landroid/content/Context;Ljava/lang/String;FIILcom/disney/wdpro/ma/support/images/drawable/MAFontDrawableCropStrategy;)V", "fontPaint", "Landroid/graphics/Paint;", "drawingSize", "drawingPath", "Landroid/graphics/Path;", "getIntrinsicHeight", "getIntrinsicWidth", "setAlpha", MMEConstants.EMPTY, "alpha", "setColorFilter", "colorFilter", "Landroid/graphics/ColorFilter;", "getOpacity", "draw", "canvas", "Landroid/graphics/Canvas;", "ma-images_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final class MAFontDrawable extends Drawable {
    private final MAFontDrawableCropStrategy cropStrategy;
    private final Path drawingPath;
    private final int drawingSize;
    private final Paint fontPaint;
    private final String text;

    public MAFontDrawable(Context context, String str, float f, int i, int i2, MAFontDrawableCropStrategy mAFontDrawableCropStrategy) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "text");
        Intrinsics.checkNotNullParameter(mAFontDrawableCropStrategy, "cropStrategy");
        this.text = str;
        this.cropStrategy = mAFontDrawableCropStrategy;
        Paint paint = new Paint();
        this.fontPaint = paint;
        this.drawingSize = b0.d(f, context);
        this.drawingPath = new Path();
        paint.setTypeface(h.h(context, i2));
        paint.setStyle(Paint.Style.FILL);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setUnderlineText(false);
        paint.setAntiAlias(false);
        paint.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_ATOP));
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

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.drawingSize;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.drawingSize;
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated(message = "Deprecated in Java")
    public int getOpacity() {
        return -3;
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

    public /* synthetic */ MAFontDrawable(Context context, String str, float f, int i, int i2, MAFontDrawableCropStrategy mAFontDrawableCropStrategy, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, f, i, (i3 & 16) != 0 ? R.font.peptasia : i2, mAFontDrawableCropStrategy);
    }
}
