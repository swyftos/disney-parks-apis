package com.disney.wdpro.support.chart;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import h70.m;
import h70.n;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001:\u00013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\u0017\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u001d\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0013\u001a\u0004\b\u001e\u0010\u0015\"\u0004\b\u001f\u0010 R$\u0010!\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010'\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010-\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010\u0018\u001a\u0004\b.\u0010\u001a\"\u0004\b/\u0010\u001cR\"\u00101\u001a\u0002008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u00107\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010\u0018\u001a\u0004\b8\u0010\u001a\"\u0004\b9\u0010\u001cR\"\u0010:\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010\u0013\u001a\u0004\b;\u0010\u0015\"\u0004\b<\u0010 R\u0016\u0010=\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006?"}, d2 = {"Lcom/disney/wdpro/support/chart/a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "styleId", "", "attributesFor", "Lcom/disney/wdpro/support/chart/a$a;", "i", "(Landroid/content/Context;I[I)Lcom/disney/wdpro/support/chart/a$a;", "Landroid/util/AttributeSet;", "attrs", "", "k", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "DEFAULT_STYLE", "I", "getDEFAULT_STYLE", "()I", "", "barWidth", "F", "f", "()F", "setBarWidth", "(F)V", "gridColor", "g", "setGridColor", "(I)V", "barTextStyle", "Lcom/disney/wdpro/support/chart/a$a;", "e", "()Lcom/disney/wdpro/support/chart/a$a;", "setBarTextStyle", "(Lcom/disney/wdpro/support/chart/a$a;)V", "barBackground", "Ljava/lang/Integer;", "b", "()Ljava/lang/Integer;", "setBarBackground", "(Ljava/lang/Integer;)V", "gridHeight", "h", "setGridHeight", "", "autoScrollEnabled", "Z", "a", "()Z", "l", "(Z)V", "barStrokeWidth", "d", "setBarStrokeWidth", "barStrokeColor", "c", "setBarStrokeColor", "findAttributesFor", "[I", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {
    public static final int $stable = 8;
    private boolean autoScrollEnabled;

    @Nullable
    private Integer barBackground;
    private int barStrokeColor;
    private float barStrokeWidth;

    @Nullable
    private TextStyle barTextStyle;
    private float barWidth;
    private int gridColor;
    private float gridHeight;
    private final int DEFAULT_STYLE = m.ForcastedWaitTimeViewDefaultStyle;

    @NotNull
    private int[] findAttributesFor = {R.attr.textSize, R.attr.textColor, R.attr.fontFamily};

    /* JADX INFO: renamed from: com.disney.wdpro.support.chart.a$a, reason: collision with other inner class name and from toString */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\u000e\"\u0004\b\u001d\u0010\u001bR\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u001e\u0010\u000e\"\u0004\b\u001f\u0010\u001b¨\u0006 "}, d2 = {"Lcom/disney/wdpro/support/chart/a$a;", "", "Landroid/graphics/Typeface;", "textTypeface", "", "textSize", "textUnit", "textColor", "<init>", "(Landroid/graphics/Typeface;III)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/graphics/Typeface;", "c", "()Landroid/graphics/Typeface;", "setTextTypeface", "(Landroid/graphics/Typeface;)V", "I", "b", "setTextSize", "(I)V", "d", "setTextUnit", "a", "setTextColor", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TextStyle {
        public static final int $stable = 8;
        private int textColor;
        private int textSize;

        @Nullable
        private Typeface textTypeface;
        private int textUnit;

        public TextStyle(@Nullable Typeface typeface, int i, int i2, int i3) {
            this.textTypeface = typeface;
            this.textSize = i;
            this.textUnit = i2;
            this.textColor = i3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getTextColor() {
            return this.textColor;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getTextSize() {
            return this.textSize;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final Typeface getTextTypeface() {
            return this.textTypeface;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getTextUnit() {
            return this.textUnit;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TextStyle)) {
                return false;
            }
            TextStyle textStyle = (TextStyle) other;
            return Intrinsics.areEqual(this.textTypeface, textStyle.textTypeface) && this.textSize == textStyle.textSize && this.textUnit == textStyle.textUnit && this.textColor == textStyle.textColor;
        }

        public int hashCode() {
            Typeface typeface = this.textTypeface;
            return ((((((typeface == null ? 0 : typeface.hashCode()) * 31) + Integer.hashCode(this.textSize)) * 31) + Integer.hashCode(this.textUnit)) * 31) + Integer.hashCode(this.textColor);
        }

        @NotNull
        public String toString() {
            return "TextStyle(textTypeface=" + this.textTypeface + ", textSize=" + this.textSize + ", textUnit=" + this.textUnit + ", textColor=" + this.textColor + ")";
        }
    }

    @SuppressLint({"ResourceType"})
    private final TextStyle i(Context context, int styleId, int[] attributesFor) {
        if (styleId <= 0) {
            return null;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(styleId, attributesFor);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        TextStyle textStyle = new TextStyle(ArraysKt.indexOf(attributesFor, R.attr.fontFamily) != -1 ? typedArrayObtainStyledAttributes.getFont(ArraysKt.indexOf(attributesFor, R.attr.fontFamily)) : null, ArraysKt.indexOf(attributesFor, R.attr.textSize) != -1 ? typedArrayObtainStyledAttributes.getDimensionPixelSize(ArraysKt.indexOf(attributesFor, R.attr.textSize), 0) : 0, 0, ArraysKt.indexOf(attributesFor, R.attr.textColor) != -1 ? typedArrayObtainStyledAttributes.getColor(ArraysKt.indexOf(attributesFor, R.attr.textColor), 0) : 0);
        typedArrayObtainStyledAttributes.recycle();
        return textStyle;
    }

    static /* synthetic */ TextStyle j(a aVar, Context context, int i, int[] iArr, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            iArr = aVar.findAttributesFor;
        }
        return aVar.i(context, i, iArr);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getAutoScrollEnabled() {
        return this.autoScrollEnabled;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final Integer getBarBackground() {
        return this.barBackground;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getBarStrokeColor() {
        return this.barStrokeColor;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final float getBarStrokeWidth() {
        return this.barStrokeWidth;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final TextStyle getBarTextStyle() {
        return this.barTextStyle;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final float getBarWidth() {
        return this.barWidth;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getGridColor() {
        return this.gridColor;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final float getGridHeight() {
        return this.gridHeight;
    }

    public final void k(@NotNull Context context, @Nullable AttributeSet attrs) {
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, n.ForcastedWaitTimeView, 0, this.DEFAULT_STYLE);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.barWidth = typedArrayObtainStyledAttributes.getDimension(n.ForcastedWaitTimeView_waitTimeBarWidth, 0.0f);
        this.gridColor = typedArrayObtainStyledAttributes.getColor(n.ForcastedWaitTimeView_waitTimeGridColor, 0);
        this.barStrokeWidth = typedArrayObtainStyledAttributes.getDimension(n.ForcastedWaitTimeView_waitTimeBarStrokeWidth, 0.0f);
        this.barStrokeColor = typedArrayObtainStyledAttributes.getColor(n.ForcastedWaitTimeView_waitTimeBarStrokeColor, 0);
        this.barBackground = Integer.valueOf(typedArrayObtainStyledAttributes.getResourceId(n.ForcastedWaitTimeView_waitTimeBarDrawable, -1));
        this.gridHeight = typedArrayObtainStyledAttributes.getDimension(n.ForcastedWaitTimeView_waitTimeGridHeight, 0.0f);
        this.autoScrollEnabled = typedArrayObtainStyledAttributes.getBoolean(n.ForcastedWaitTimeView_autoScrollEnabled, false);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(n.ForcastedWaitTimeView_waitTimeTextStyle, -1);
        if (resourceId > 0) {
            this.barTextStyle = j(this, context, resourceId, null, 4, null);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void l(boolean z) {
        this.autoScrollEnabled = z;
    }
}
