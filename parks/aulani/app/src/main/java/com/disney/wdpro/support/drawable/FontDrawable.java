package com.disney.wdpro.support.drawable;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.util.AnimUtils;
import com.disney.wdpro.support.util.ViewUtil;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FontDrawable.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B7\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\nB5\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u000b\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\fB5\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020\u0005H\u0016J\b\u0010!\u001a\u00020\u0005H\u0016J\b\u0010\"\u001a\u00020\u0005H\u0016J\b\u0010#\u001a\u00020$H\u0016J\u0010\u0010%\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020\u0005H\u0016J\u0012\u0010'\u001a\u00020\u001d2\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\u0010\u0010*\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020$H\u0016J\u0012\u0010,\u001a\u00020\u001d2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u0012\u0010-\u001a\u00020\u001d2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u001e\u0010.\u001a\u0004\u0018\u00010\u00172\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0002R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/disney/wdpro/support/drawable/FontDrawable;", "Landroid/graphics/drawable/Drawable;", "context", "Landroid/content/Context;", "font", "", "str", "sizeInDp", "", TtmlNode.ATTR_TTS_COLOR, "(Landroid/content/Context;IIFLjava/lang/Integer;)V", "", "(Landroid/content/Context;ILjava/lang/String;FLjava/lang/Integer;)V", "char", "", "(Landroid/content/Context;ICFLjava/lang/Integer;)V", "paint", "Landroid/graphics/Paint;", "size", "text", "tint", "Landroid/content/res/ColorStateList;", "tintFilter", "Landroid/graphics/PorterDuffColorFilter;", "tintMode", "Landroid/graphics/PorterDuff$Mode;", "typeFace", "Landroid/graphics/Typeface;", "draw", "", "canvas", "Landroid/graphics/Canvas;", "getIntrinsicHeight", "getIntrinsicWidth", "getOpacity", "isFilterBitmap", "", "setAlpha", AnimUtils.ALPHA_PROPERTY_NAME, "setColorFilter", "colorFilter", "Landroid/graphics/ColorFilter;", "setFilterBitmap", "filter", "setTintList", "setTintMode", "updateTintFilter", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class FontDrawable extends Drawable {
    private final Paint paint;
    private final int size;
    private final String text;
    private ColorStateList tint;
    private PorterDuffColorFilter tintFilter;
    private PorterDuff.Mode tintMode;
    private final Typeface typeFace;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FontDrawable(Context context, char c, float f) {
        this(context, 0, c, f, (Integer) null, 18, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FontDrawable(Context context, int i, char c, float f) {
        this(context, i, c, f, (Integer) null, 16, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FontDrawable(Context context, int i, float f) {
        this(context, 0, i, f, (Integer) null, 18, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FontDrawable(Context context, int i, int i2, float f) {
        this(context, i, i2, f, (Integer) null, 16, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FontDrawable(Context context, int i, String str, float f) {
        this(context, i, str, f, (Integer) null, 16, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "str");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FontDrawable(Context context, String str, float f) {
        this(context, 0, str, f, (Integer) null, 18, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "str");
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public /* synthetic */ FontDrawable(Context context, int i, char c, float f, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? R.font.peptasia : i, c, f, (i2 & 16) != 0 ? null : num);
    }

    public FontDrawable(Context context, int i, char c, float f, Integer num) {
        Intrinsics.checkNotNullParameter(context, "context");
        Typeface font = ResourcesCompat.getFont(context, i);
        Intrinsics.checkNotNull(font);
        this.typeFace = font;
        Paint paint = new Paint();
        this.paint = paint;
        String string = new StringBuilder().append(c).toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().append(char).toString()");
        this.text = string;
        this.size = ViewUtil.convertDpToPixel(f, context);
        paint.setTypeface(font);
        paint.setStyle(Paint.Style.FILL);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setUnderlineText(false);
        paint.setAntiAlias(false);
        if (num != null) {
            setColorFilter(ContextCompat.getColor(context, num.intValue()), PorterDuff.Mode.SRC_ATOP);
        }
    }

    public /* synthetic */ FontDrawable(Context context, int i, int i2, float f, Integer num, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? R.font.peptasia : i, i2, f, (i3 & 16) != 0 ? null : num);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FontDrawable(Context context, int i, int i2, float f, Integer num) {
        this(context, i, context.getString(i2).charAt(0), f, num);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ FontDrawable(Context context, int i, String str, float f, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? R.font.peptasia : i, str, f, (i2 & 16) != 0 ? null : num);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FontDrawable(Context context, int i, String str, float f, Integer num) {
        this(context, i, str.charAt(0), f, num);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "str");
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Path path = new Path();
        Rect bounds = getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "bounds");
        this.paint.setTextSize(bounds.height());
        Paint paint = this.paint;
        paint.getTextPath(this.text, 0, 1, paint.getTextSize() / 2, this.paint.getTextSize(), path);
        path.close();
        canvas.drawPath(path, this.paint);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.size;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.size;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        if (alpha != this.paint.getAlpha()) {
            this.paint.setAlpha(alpha);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean filter) {
        if (this.paint.isFilterBitmap() != filter) {
            this.paint.setFilterBitmap(filter);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isFilterBitmap() {
        return this.paint.isFilterBitmap();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.paint.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList tint) {
        if (Intrinsics.areEqual(this.tint, tint)) {
            return;
        }
        this.tint = tint;
        this.tintFilter = updateTintFilter(tint, this.tintMode);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode tintMode) {
        if (this.tintMode != tintMode) {
            this.tintMode = tintMode;
            PorterDuffColorFilter porterDuffColorFilterUpdateTintFilter = updateTintFilter(this.tint, tintMode);
            this.tintFilter = porterDuffColorFilterUpdateTintFilter;
            this.paint.setColorFilter(porterDuffColorFilterUpdateTintFilter);
            invalidateSelf();
        }
    }

    private final PorterDuffColorFilter updateTintFilter(ColorStateList tint, PorterDuff.Mode tintMode) {
        if (tint == null || tintMode == null) {
            return null;
        }
        return new PorterDuffColorFilter(tint.getColorForState(getState(), 0), tintMode);
    }
}
