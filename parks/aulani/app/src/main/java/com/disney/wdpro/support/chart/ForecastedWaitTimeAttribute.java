package com.disney.wdpro.support.chart;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import com.disney.wdpro.support.R;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ForecastedWaitTimeAttribute.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0015\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u00017B\u0005¢\u0006\u0002\u0010\u0002J$\u0010.\u001a\u0004\u0018\u00010\u001e2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u00042\b\b\u0002\u00102\u001a\u00020'H\u0003J\u0018\u00103\u001a\u0002042\u0006\u0010/\u001a\u0002002\b\u00105\u001a\u0004\u0018\u000106R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0013\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0006\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010#\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001a\"\u0004\b%\u0010\u001cR\u000e\u0010&\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010(\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0006\"\u0004\b*\u0010\u0016R\u001a\u0010+\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u001a\"\u0004\b-\u0010\u001c¨\u00068"}, d2 = {"Lcom/disney/wdpro/support/chart/ForecastedWaitTimeAttribute;", "", "()V", "DEFAULT_STYLE", "", "getDEFAULT_STYLE", "()I", "autoScrollEnabled", "", "getAutoScrollEnabled", "()Z", "setAutoScrollEnabled", "(Z)V", "barBackground", "getBarBackground", "()Ljava/lang/Integer;", "setBarBackground", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "barStrokeColor", "getBarStrokeColor", "setBarStrokeColor", "(I)V", "barStrokeWidth", "", "getBarStrokeWidth", "()F", "setBarStrokeWidth", "(F)V", "barTextStyle", "Lcom/disney/wdpro/support/chart/ForecastedWaitTimeAttribute$TextStyle;", "getBarTextStyle", "()Lcom/disney/wdpro/support/chart/ForecastedWaitTimeAttribute$TextStyle;", "setBarTextStyle", "(Lcom/disney/wdpro/support/chart/ForecastedWaitTimeAttribute$TextStyle;)V", "barWidth", "getBarWidth", "setBarWidth", "findAttributesFor", "", "gridColor", "getGridColor", "setGridColor", "gridHeight", "getGridHeight", "setGridHeight", "getTextStyle", "context", "Landroid/content/Context;", "styleId", "attributesFor", "parseAttributes", "", "attrs", "Landroid/util/AttributeSet;", "TextStyle", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ForecastedWaitTimeAttribute {
    private boolean autoScrollEnabled;
    private Integer barBackground;
    private int barStrokeColor;
    private float barStrokeWidth;
    private TextStyle barTextStyle;
    private float barWidth;
    private int gridColor;
    private float gridHeight;
    private final int DEFAULT_STYLE = R.style.ForcastedWaitTimeViewDefaultStyle;
    private int[] findAttributesFor = {android.R.attr.textSize, android.R.attr.textColor, android.R.attr.fontFamily};

    public final int getDEFAULT_STYLE() {
        return this.DEFAULT_STYLE;
    }

    public final float getBarWidth() {
        return this.barWidth;
    }

    public final void setBarWidth(float f) {
        this.barWidth = f;
    }

    public final int getGridColor() {
        return this.gridColor;
    }

    public final void setGridColor(int i) {
        this.gridColor = i;
    }

    public final TextStyle getBarTextStyle() {
        return this.barTextStyle;
    }

    public final void setBarTextStyle(TextStyle textStyle) {
        this.barTextStyle = textStyle;
    }

    public final Integer getBarBackground() {
        return this.barBackground;
    }

    public final void setBarBackground(Integer num) {
        this.barBackground = num;
    }

    public final float getGridHeight() {
        return this.gridHeight;
    }

    public final void setGridHeight(float f) {
        this.gridHeight = f;
    }

    public final boolean getAutoScrollEnabled() {
        return this.autoScrollEnabled;
    }

    public final void setAutoScrollEnabled(boolean z) {
        this.autoScrollEnabled = z;
    }

    public final float getBarStrokeWidth() {
        return this.barStrokeWidth;
    }

    public final void setBarStrokeWidth(float f) {
        this.barStrokeWidth = f;
    }

    public final int getBarStrokeColor() {
        return this.barStrokeColor;
    }

    public final void setBarStrokeColor(int i) {
        this.barStrokeColor = i;
    }

    public final void parseAttributes(Context context, AttributeSet attrs) {
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.ForcastedWaitTimeView, 0, this.DEFAULT_STYLE);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…, DEFAULT_STYLE\n        )");
        this.barWidth = typedArrayObtainStyledAttributes.getDimension(R.styleable.ForcastedWaitTimeView_waitTimeBarWidth, 0.0f);
        this.gridColor = typedArrayObtainStyledAttributes.getColor(R.styleable.ForcastedWaitTimeView_waitTimeGridColor, 0);
        this.barStrokeWidth = typedArrayObtainStyledAttributes.getDimension(R.styleable.ForcastedWaitTimeView_waitTimeBarStrokeWidth, 0.0f);
        this.barStrokeColor = typedArrayObtainStyledAttributes.getColor(R.styleable.ForcastedWaitTimeView_waitTimeBarStrokeColor, 0);
        this.barBackground = Integer.valueOf(typedArrayObtainStyledAttributes.getResourceId(R.styleable.ForcastedWaitTimeView_waitTimeBarDrawable, -1));
        this.gridHeight = typedArrayObtainStyledAttributes.getDimension(R.styleable.ForcastedWaitTimeView_waitTimeGridHeight, 0.0f);
        this.autoScrollEnabled = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ForcastedWaitTimeView_autoScrollEnabled, false);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.ForcastedWaitTimeView_waitTimeTextStyle, -1);
        if (resourceId > 0) {
            this.barTextStyle = getTextStyle$default(this, context, resourceId, null, 4, null);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    static /* synthetic */ TextStyle getTextStyle$default(ForecastedWaitTimeAttribute forecastedWaitTimeAttribute, Context context, int i, int[] iArr, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            iArr = forecastedWaitTimeAttribute.findAttributesFor;
        }
        return forecastedWaitTimeAttribute.getTextStyle(context, i, iArr);
    }

    private final TextStyle getTextStyle(Context context, int styleId, int[] attributesFor) {
        Typeface font = null;
        if (styleId <= 0) {
            return null;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(styleId, attributesFor);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…s(styleId, attributesFor)");
        int dimensionPixelSize = ArraysKt.indexOf(attributesFor, android.R.attr.textSize) != -1 ? typedArrayObtainStyledAttributes.getDimensionPixelSize(ArraysKt.indexOf(attributesFor, android.R.attr.textSize), 0) : 0;
        int color = ArraysKt.indexOf(attributesFor, android.R.attr.textColor) != -1 ? typedArrayObtainStyledAttributes.getColor(ArraysKt.indexOf(attributesFor, android.R.attr.textColor), 0) : 0;
        if (ArraysKt.indexOf(attributesFor, android.R.attr.fontFamily) != -1) {
            font = typedArrayObtainStyledAttributes.getFont(ArraysKt.indexOf(attributesFor, android.R.attr.fontFamily));
        }
        TextStyle textStyle = new TextStyle(font, dimensionPixelSize, 0, color);
        typedArrayObtainStyledAttributes.recycle();
        return textStyle;
    }

    /* JADX INFO: compiled from: ForecastedWaitTimeAttribute.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0002\u0010\bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J3\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/support/chart/ForecastedWaitTimeAttribute$TextStyle;", "", "textTypeface", "Landroid/graphics/Typeface;", "textSize", "", "textUnit", "textColor", "(Landroid/graphics/Typeface;III)V", "getTextColor", "()I", "setTextColor", "(I)V", "getTextSize", "setTextSize", "getTextTypeface", "()Landroid/graphics/Typeface;", "setTextTypeface", "(Landroid/graphics/Typeface;)V", "getTextUnit", "setTextUnit", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class TextStyle {
        private int textColor;
        private int textSize;
        private Typeface textTypeface;
        private int textUnit;

        public TextStyle() {
            this(null, 0, 0, 0, 15, null);
        }

        public static /* synthetic */ TextStyle copy$default(TextStyle textStyle, Typeface typeface, int i, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                typeface = textStyle.textTypeface;
            }
            if ((i4 & 2) != 0) {
                i = textStyle.textSize;
            }
            if ((i4 & 4) != 0) {
                i2 = textStyle.textUnit;
            }
            if ((i4 & 8) != 0) {
                i3 = textStyle.textColor;
            }
            return textStyle.copy(typeface, i, i2, i3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Typeface getTextTypeface() {
            return this.textTypeface;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getTextSize() {
            return this.textSize;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getTextUnit() {
            return this.textUnit;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getTextColor() {
            return this.textColor;
        }

        public final TextStyle copy(Typeface textTypeface, int textSize, int textUnit, int textColor) {
            return new TextStyle(textTypeface, textSize, textUnit, textColor);
        }

        public boolean equals(Object other) {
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

        public String toString() {
            return "TextStyle(textTypeface=" + this.textTypeface + ", textSize=" + this.textSize + ", textUnit=" + this.textUnit + ", textColor=" + this.textColor + ')';
        }

        public TextStyle(Typeface typeface, int i, int i2, int i3) {
            this.textTypeface = typeface;
            this.textSize = i;
            this.textUnit = i2;
            this.textColor = i3;
        }

        public /* synthetic */ TextStyle(Typeface typeface, int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this((i4 & 1) != 0 ? null : typeface, (i4 & 2) != 0 ? 0 : i, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? 0 : i3);
        }

        public final Typeface getTextTypeface() {
            return this.textTypeface;
        }

        public final void setTextTypeface(Typeface typeface) {
            this.textTypeface = typeface;
        }

        public final int getTextSize() {
            return this.textSize;
        }

        public final void setTextSize(int i) {
            this.textSize = i;
        }

        public final int getTextUnit() {
            return this.textUnit;
        }

        public final void setTextUnit(int i) {
            this.textUnit = i;
        }

        public final int getTextColor() {
            return this.textColor;
        }

        public final void setTextColor(int i) {
            this.textColor = i;
        }
    }
}
