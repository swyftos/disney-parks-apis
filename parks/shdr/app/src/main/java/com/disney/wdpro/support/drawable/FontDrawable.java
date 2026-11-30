package com.disney.wdpro.support.drawable;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingConstants;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.util.ViewUtil;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0002\u0018\u00002\u00020\u0001BC\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rBE\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\u000fBC\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\u0011J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0016J\b\u0010\"\u001a\u00020\u0005H\u0016J\b\u0010#\u001a\u00020\u0005H\u0016J\u0010\u0010$\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\u0005H\u0016J\u0010\u0010&\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020(H\u0016J\b\u0010)\u001a\u00020(H\u0016J\b\u0010*\u001a\u00020\u0005H\u0016J\u0012\u0010+\u001a\u00020\u001f2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\n\u0010.\u001a\u0004\u0018\u00010-H\u0016J\u0012\u0010/\u001a\u00020\u001f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0012\u00100\u001a\u00020\u001f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u00101\u001a\u00020(H\u0016J\u0010\u00102\u001a\u00020(2\u0006\u00103\u001a\u000204H\u0014J\u001e\u00105\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0002R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/disney/wdpro/support/drawable/FontDrawable;", "Landroid/graphics/drawable/Drawable;", "context", "Landroid/content/Context;", UIProperty.font, "", "char", "", "sizeInDp", "", "colorRes", "colorInt", "<init>", "(Landroid/content/Context;ICFLjava/lang/Integer;Ljava/lang/Integer;)V", "str", "(Landroid/content/Context;IIFLjava/lang/Integer;Ljava/lang/Integer;)V", "", "(Landroid/content/Context;ILjava/lang/String;FLjava/lang/Integer;Ljava/lang/Integer;)V", "typeFace", "Landroid/graphics/Typeface;", "tintFilter", "Landroid/graphics/PorterDuffColorFilter;", "tint", "Landroid/content/res/ColorStateList;", "tintMode", "Landroid/graphics/PorterDuff$Mode;", "text", MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE, "paint", "Landroid/graphics/Paint;", "draw", "", "canvas", "Landroid/graphics/Canvas;", "getIntrinsicHeight", "getIntrinsicWidth", "setAlpha", "alpha", "setFilterBitmap", MyPlanTrackingConstants.TEMPLATE_LIST_FILTER_CAT_NAME, "", "isFilterBitmap", "getOpacity", "setColorFilter", "colorFilter", "Landroid/graphics/ColorFilter;", "getColorFilter", "setTintList", "setTintMode", "isStateful", "onStateChange", "state", "", "updateTintFilter", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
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
        this(context, 0, c, f, (Integer) null, (Integer) null, 50, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FontDrawable(Context context, int i, char c, float f) {
        this(context, i, c, f, (Integer) null, (Integer) null, 48, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FontDrawable(Context context, int i, char c, float f, Integer num) {
        this(context, i, c, f, num, (Integer) null, 32, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public FontDrawable(Context context, int i, char c, float f, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Typeface font = ResourcesCompat.getFont(context, i);
        Intrinsics.checkNotNull(font);
        this.typeFace = font;
        this.tintMode = PorterDuff.Mode.SRC_ATOP;
        StringBuilder sb = new StringBuilder();
        sb.append(c);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.text = string;
        this.size = ViewUtil.convertDpToPixel(f, context);
        Paint paint = new Paint();
        paint.setTypeface(font);
        paint.setStyle(Paint.Style.FILL);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setUnderlineText(false);
        paint.setAntiAlias(true);
        paint.setColor(-16777216);
        if (num != null) {
            paint.setColor(ContextCompat.getColor(context, num.intValue()));
        }
        if (num2 != null) {
            paint.setColor(num2.intValue());
        }
        this.paint = paint;
    }

    public /* synthetic */ FontDrawable(Context context, int i, char c, float f, Integer num, Integer num2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? R.font.peptasia : i, c, f, (i2 & 16) != 0 ? null : num, (i2 & 32) != 0 ? null : num2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FontDrawable(Context context, int i, float f) {
        this(context, 0, i, f, (Integer) null, (Integer) null, 50, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FontDrawable(Context context, int i, int i2, float f) {
        this(context, i, i2, f, (Integer) null, (Integer) null, 48, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FontDrawable(Context context, int i, int i2, float f, Integer num) {
        this(context, i, i2, f, num, (Integer) null, 32, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FontDrawable(Context context, int i, int i2, float f, Integer num, Integer num2) {
        this(context, i, context.getString(i2).charAt(0), f, num, num2);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ FontDrawable(Context context, int i, int i2, float f, Integer num, Integer num2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? R.font.peptasia : i, i2, f, (i3 & 16) != 0 ? null : num, (i3 & 32) != 0 ? null : num2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FontDrawable(Context context, int i, String str, float f) {
        this(context, i, str, f, (Integer) null, (Integer) null, 48, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "str");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FontDrawable(Context context, int i, String str, float f, Integer num) {
        this(context, i, str, f, num, (Integer) null, 32, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "str");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FontDrawable(Context context, int i, String str, float f, Integer num, Integer num2) {
        this(context, i, str.charAt(0), f, num, num2);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "str");
    }

    public /* synthetic */ FontDrawable(Context context, int i, String str, float f, Integer num, Integer num2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? R.font.peptasia : i, str, f, (i2 & 16) != 0 ? null : num, (i2 & 32) != 0 ? null : num2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FontDrawable(Context context, String str, float f) {
        this(context, 0, str, f, (Integer) null, (Integer) null, 50, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "str");
    }

    private final PorterDuffColorFilter updateTintFilter(ColorStateList tint, PorterDuff.Mode tintMode) {
        if (tint == null || tintMode == null) {
            return null;
        }
        return new PorterDuffColorFilter(tint.getColorForState(getState(), 0), tintMode);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Path path = new Path();
        Paint paint = this.paint;
        paint.setTextSize(getBounds().height());
        paint.getTextPath(this.text, 0, 1, paint.getTextSize() / 2, paint.getTextSize(), path);
        path.close();
        canvas.drawPath(path, this.paint);
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.paint.getColorFilter();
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
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isFilterBitmap() {
        return this.paint.isFilterBitmap();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.tint;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] state) {
        Intrinsics.checkNotNullParameter(state, "state");
        ColorStateList colorStateList = this.tint;
        if (colorStateList != null) {
            Paint paint = this.paint;
            int colorForState = colorStateList.getColorForState(state, 0);
            PorterDuff.Mode mode = this.tintMode;
            if (mode == null) {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
            paint.setColorFilter(new PorterDuffColorFilter(colorForState, mode));
        }
        return super.onStateChange(state);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        if (alpha != this.paint.getAlpha()) {
            this.paint.setAlpha(alpha);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.paint.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean filter) {
        if (this.paint.isFilterBitmap() != filter) {
            this.paint.setFilterBitmap(filter);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList tint) {
        if (Intrinsics.areEqual(this.tint, tint)) {
            return;
        }
        this.tint = tint;
        PorterDuffColorFilter porterDuffColorFilterUpdateTintFilter = updateTintFilter(tint, this.tintMode);
        this.tintFilter = porterDuffColorFilterUpdateTintFilter;
        setColorFilter(porterDuffColorFilterUpdateTintFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode tintMode) {
        super.setTintMode(tintMode);
        if (this.tintMode != tintMode) {
            this.tintMode = tintMode;
        }
    }
}
