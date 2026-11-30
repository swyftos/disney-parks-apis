package com.disney.wdpro.tangram.dataparser.concrete;

import android.graphics.Color;
import com.disney.wdpro.tangram.config.model.SimpleStyle;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.disney.wdpro.tangram.util.TangramViewMetrics;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u0000 B2\u00020\u0001:\u0001BB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u0019J\u0010\u00103\u001a\u0002042\b\u00106\u001a\u0004\u0018\u00010(J\u000e\u00107\u001a\u0002042\u0006\u00108\u001a\u00020\u0019J\u0010\u00107\u001a\u0002042\b\u00109\u001a\u0004\u0018\u00010(J\u0012\u0010:\u001a\u0004\u0018\u00010(2\u0006\u0010;\u001a\u00020\u0019H\u0002J\u001a\u0010<\u001a\u0002042\b\u0010=\u001a\u0004\u0018\u00010(2\u0006\u0010>\u001a\u00020(H\u0002J\u0012\u0010?\u001a\u0002042\b\u0010@\u001a\u0004\u0018\u00010AH\u0017R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0014\u0010\u000e\u001a\u00020\u000fX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000fX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u001e\u0010\u0014\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0011\"\u0004\b \u0010\u0017R\u001a\u0010!\u001a\u00020\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0011\u0010'\u001a\u00020(¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010+\u001a\u00020(¢\u0006\b\n\u0000\u001a\u0004\b,\u0010*R\u001a\u0010-\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0011\"\u0004\b/\u0010\u0017R\u001a\u00100\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0011\"\u0004\b2\u0010\u0017¨\u0006C"}, d2 = {"Lcom/disney/wdpro/tangram/dataparser/concrete/Style;", "", "<init>", "()V", "defaultMarginLeft", "", "getDefaultMarginLeft", "()D", "defaultMarginTop", "getDefaultMarginTop", "defaultMarginRight", "getDefaultMarginRight", "defaultMarginBottom", "getDefaultMarginBottom", "defaultHeight", "", "getDefaultHeight", "()I", "defaultWidth", "getDefaultWidth", "bgColor", "getBgColor", "setBgColor", "(I)V", "bgImgUrl", "", "getBgImgUrl", "()Ljava/lang/String;", "setBgImgUrl", "(Ljava/lang/String;)V", "zIndex", "getZIndex", "setZIndex", "aspectRatio", "", "getAspectRatio", "()F", "setAspectRatio", "(F)V", UIProperty.margin, "", "getMargin", "()[I", UIProperty.padding, "getPadding", UIProperty.width, "getWidth", "setWidth", UIProperty.height, "getHeight", "setHeight", "setMargin", "", "marginString", "newMargin", "setPadding", "paddingString", "newPadding", "stringToArray", "arrayStr", "setArray", "newArray", "targetArray", "parseWith", "simpleStyle", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle;", "Companion", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class Style {
    public static final int BOTTOM_INDEX = 3;
    public static final int COMPLETE_SIZE = 4;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int LEFT_INDEX = 0;
    public static final int QUICK_SET_SIZE = 2;
    public static final int RIGHT_INDEX = 2;
    public static final int TOP_INDEX = 1;
    private int bgColor;
    private String bgImgUrl;
    private final double defaultMarginBottom;
    private final double defaultMarginLeft;
    private final double defaultMarginRight;
    private final double defaultMarginTop;
    private int zIndex;
    private final int defaultHeight = -2;
    private final int defaultWidth = -1;
    private float aspectRatio = Float.NaN;
    private final int[] margin = {0, 0, 0, 0};
    private final int[] padding = {0, 0, 0, 0};
    private int width = -1;
    private int height = -2;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u000b\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u0005H\u0007J\u001a\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u0005H\u0007J\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0014H\u0007J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0007¢\u0006\u0002\u0010\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/tangram/dataparser/concrete/Style$Companion;", "", "<init>", "()V", "LEFT_INDEX", "", "TOP_INDEX", "RIGHT_INDEX", "BOTTOM_INDEX", "COMPLETE_SIZE", "QUICK_SET_SIZE", "parseSize", "sourceValue", "", "defaultValue", "parseColor", "colorStr", "defaultColor", "dp2px", "dpValue", "", "dp2pxWithNUll", "(Ljava/lang/Double;)Ljava/lang/Integer;", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ int parseColor$default(Companion companion, String str, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = 0;
            }
            return companion.parseColor(str, i);
        }

        public final int dp2px(double dpValue) {
            float fScreenDensity = TangramViewMetrics.screenDensity();
            if (fScreenDensity < 0.0f) {
                fScreenDensity = 1.0f;
            }
            return dpValue >= TangramUtils.DEFAULT_ZERO_MARGIN ? (int) ((dpValue * ((double) fScreenDensity)) + ((double) 0.5f)) : -((int) (((-dpValue) * ((double) fScreenDensity)) + ((double) 0.5f)));
        }

        public final Integer dp2pxWithNUll(Double dpValue) {
            if (dpValue != null) {
                return Integer.valueOf(dp2px(dpValue.doubleValue()));
            }
            return null;
        }

        public final int parseColor(String colorStr) {
            Intrinsics.checkNotNullParameter(colorStr, "colorStr");
            return parseColor$default(this, colorStr, 0, 2, null);
        }

        public final int parseColor(String colorStr, int defaultColor) {
            Intrinsics.checkNotNullParameter(colorStr, "colorStr");
            try {
                return Color.parseColor(colorStr);
            } catch (Exception unused) {
                return defaultColor;
            }
        }

        public final int parseSize(String sourceValue, int defaultValue) {
            if (sourceValue == null || StringsKt.isBlank(sourceValue)) {
                return dp2px(defaultValue);
            }
            Double doubleOrNull = StringsKt.toDoubleOrNull(StringsKt.trim(sourceValue).toString());
            return doubleOrNull != null ? dp2px(doubleOrNull.doubleValue()) : dp2px(defaultValue);
        }
    }

    public static final int dp2px(double d) {
        return INSTANCE.dp2px(d);
    }

    public static final Integer dp2pxWithNUll(Double d) {
        return INSTANCE.dp2pxWithNUll(d);
    }

    public static final int parseColor(String str) {
        return INSTANCE.parseColor(str);
    }

    public static final int parseColor(String str, int i) {
        return INSTANCE.parseColor(str, i);
    }

    public static final int parseSize(String str, int i) {
        return INSTANCE.parseSize(str, i);
    }

    private final void setArray(int[] newArray, int[] targetArray) {
        if (newArray == null) {
            return;
        }
        int i = 0;
        if (newArray.length < 4) {
            if (newArray.length == 2) {
                targetArray[0] = newArray[0];
                targetArray[1] = newArray[1];
                targetArray[2] = newArray[0];
                targetArray[3] = newArray[1];
                return;
            }
            return;
        }
        int length = newArray.length;
        int i2 = 0;
        while (i < length) {
            int i3 = newArray[i];
            int i4 = i2 + 1;
            if (i2 > targetArray.length - 1) {
                return;
            }
            targetArray[i2] = i3;
            i++;
            i2 = i4;
        }
    }

    private final int[] stringToArray(String arrayStr) {
        Integer[] numArr = (Integer[]) TangramUtils.gson.fromJson(arrayStr, Integer[].class);
        if (numArr != null) {
            return ArraysKt.toIntArray(numArr);
        }
        return null;
    }

    public final float getAspectRatio() {
        return this.aspectRatio;
    }

    public final int getBgColor() {
        return this.bgColor;
    }

    public final String getBgImgUrl() {
        return this.bgImgUrl;
    }

    public int getDefaultHeight() {
        return this.defaultHeight;
    }

    public double getDefaultMarginBottom() {
        return this.defaultMarginBottom;
    }

    public double getDefaultMarginLeft() {
        return this.defaultMarginLeft;
    }

    public double getDefaultMarginRight() {
        return this.defaultMarginRight;
    }

    public double getDefaultMarginTop() {
        return this.defaultMarginTop;
    }

    public int getDefaultWidth() {
        return this.defaultWidth;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int[] getMargin() {
        return this.margin;
    }

    public final int[] getPadding() {
        return this.padding;
    }

    public final int getWidth() {
        return this.width;
    }

    public final int getZIndex() {
        return this.zIndex;
    }

    public void parseWith(SimpleStyle simpleStyle) {
        Integer bottom;
        Integer right;
        Integer top;
        Integer left;
        SimpleStyle.MarginWrap margin;
        Integer width;
        Integer height;
        SimpleStyle.Margin section = null;
        SimpleStyle.LayoutParam section2 = simpleStyle != null ? simpleStyle.getSection() : null;
        Companion companion = INSTANCE;
        Integer numDp2pxWithNUll = companion.dp2pxWithNUll((section2 == null || (height = section2.getHeight()) == null) ? null : Double.valueOf(height.intValue()));
        this.height = numDp2pxWithNUll != null ? numDp2pxWithNUll.intValue() : getDefaultHeight();
        Integer numDp2pxWithNUll2 = companion.dp2pxWithNUll((section2 == null || (width = section2.getWidth()) == null) ? null : Double.valueOf(width.intValue()));
        this.width = numDp2pxWithNUll2 != null ? numDp2pxWithNUll2.intValue() : getDefaultWidth();
        if (simpleStyle != null && (margin = simpleStyle.getMargin()) != null) {
            section = margin.getSection();
        }
        this.margin[0] = companion.dp2px((section == null || (left = section.getLeft()) == null) ? getDefaultMarginLeft() : left.intValue());
        this.margin[1] = companion.dp2px((section == null || (top = section.getTop()) == null) ? getDefaultMarginTop() : top.intValue());
        this.margin[2] = companion.dp2px((section == null || (right = section.getRight()) == null) ? getDefaultMarginRight() : right.intValue());
        this.margin[3] = companion.dp2px((section == null || (bottom = section.getBottom()) == null) ? getDefaultMarginBottom() : bottom.intValue());
    }

    public final void setAspectRatio(float f) {
        this.aspectRatio = f;
    }

    public final void setBgColor(int i) {
        this.bgColor = i;
    }

    public final void setBgImgUrl(String str) {
        this.bgImgUrl = str;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setMargin(String marginString) {
        Intrinsics.checkNotNullParameter(marginString, "marginString");
        setMargin(stringToArray(marginString));
    }

    public final void setMargin(int[] newMargin) {
        setArray(newMargin, this.margin);
    }

    public final void setPadding(String paddingString) {
        Intrinsics.checkNotNullParameter(paddingString, "paddingString");
        int[] iArrStringToArray = stringToArray(paddingString);
        if (iArrStringToArray == null) {
            return;
        }
        setPadding(iArrStringToArray);
    }

    public final void setPadding(int[] newPadding) {
        setArray(newPadding, this.padding);
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public final void setZIndex(int i) {
        this.zIndex = i;
    }
}
