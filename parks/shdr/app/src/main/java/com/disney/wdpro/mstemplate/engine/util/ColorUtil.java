package com.disney.wdpro.mstemplate.engine.util;

import android.graphics.Color;
import com.meicam.sdk.NvsColor;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006H\u0007J\u0014\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0010H\u0007J\u0010\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\rJ\u0012\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\rH\u0007J\u0012\u0010\u0015\u001a\u00020\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\rH\u0007R\"\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/mstemplate/engine/util/ColorUtil;", "", "<init>", "()V", "code", "", "", "getCode", "()[Ljava/lang/String;", "setCode", "([Ljava/lang/String;)V", "[Ljava/lang/String;", "colorToNvsColor", "Lcom/meicam/sdk/NvsColor;", "colorString", "colorFloatToNvsColor", "", "nvsColorToRgba", "", "color", "nvsColorToHexString", "getColorArray", "nvsColor", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ColorUtil {
    public static final ColorUtil INSTANCE = new ColorUtil();
    private static String[] code = {"0", "1", "2", "3", "4", "5", "6", "7", "8", DbParams.GZIP_DATA_ENCRYPT, "a", "b", "c", "d", "e", "f"};

    private ColorUtil() {
    }

    public static final NvsColor colorFloatToNvsColor(float[] colorString) {
        if (colorString == null || colorString.length != 4) {
            return null;
        }
        return new NvsColor(colorString[0], colorString[1], colorString[2], colorString[3]);
    }

    public static final NvsColor colorToNvsColor(String colorString) {
        if (colorString == null || colorString.length() == 0) {
            return null;
        }
        NvsColor nvsColor = new NvsColor(1.0f, 1.0f, 1.0f, 1.0f);
        int color = Color.parseColor(colorString);
        float f = 255;
        nvsColor.a = (((-16777216) & color) >>> 24) / f;
        nvsColor.r = ((16711680 & color) >> 16) / f;
        nvsColor.g = ((65280 & color) >> 8) / f;
        nvsColor.b = (color & 255) / f;
        return nvsColor;
    }

    public static final float[] getColorArray(NvsColor nvsColor) {
        return nvsColor == null ? new float[]{1.0f, 1.0f, 1.0f, 1.0f} : new float[]{nvsColor.r, nvsColor.g, nvsColor.b, nvsColor.a};
    }

    public static final String nvsColorToHexString(NvsColor color) {
        int[] iArrNvsColorToRgba = INSTANCE.nvsColorToRgba(color);
        StringBuilder sb = new StringBuilder();
        sb.append("#");
        for (int i : iArrNvsColorToRgba) {
            sb.append(code[i / 16]);
            sb.append(code[i % 16]);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String[] getCode() {
        return code;
    }

    public final int[] nvsColorToRgba(NvsColor color) {
        int[] iArr = {255, 255, 255, 255};
        if (color != null) {
            float f = 255;
            int iFloor = (int) Math.floor(((double) (color.r * f)) + 0.5d);
            int iFloor2 = (int) Math.floor(((double) (color.g * f)) + 0.5d);
            int iFloor3 = (int) Math.floor(((double) (color.b * f)) + 0.5d);
            iArr[0] = (int) Math.floor(((double) (color.a * f)) + 0.5d);
            iArr[1] = iFloor;
            iArr[2] = iFloor2;
            iArr[3] = iFloor3;
            for (int i = 0; i < 4; i++) {
                int i2 = iArr[i];
                if (i2 < 0) {
                    iArr[i] = 0;
                } else if (i2 > 255) {
                    iArr[i] = 255;
                }
            }
        }
        return iArr;
    }

    public final void setCode(String[] strArr) {
        Intrinsics.checkNotNullParameter(strArr, "<set-?>");
        code = strArr;
    }
}
