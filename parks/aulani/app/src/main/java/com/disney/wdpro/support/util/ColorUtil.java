package com.disney.wdpro.support.util;

import android.graphics.Color;
import com.disney.wdpro.dlog.DLog;
import kotlin.Metadata;

/* JADX INFO: compiled from: ColorUtil.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0004H\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/support/util/ColorUtil;", "", "()V", "parseColor", "", "hexColor", "", "defaultColor", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ColorUtil {
    public static final ColorUtil INSTANCE = new ColorUtil();

    private ColorUtil() {
    }

    public static /* synthetic */ int parseColor$default(ColorUtil colorUtil, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return colorUtil.parseColor(str, i);
    }

    public final int parseColor(String hexColor, int defaultColor) {
        if (hexColor != null) {
            try {
                return Color.parseColor(hexColor.charAt(0) == '#' ? hexColor : "#" + hexColor);
            } catch (IllegalArgumentException unused) {
                DLog.e("Failed to parse hex color string: " + hexColor, new Object[0]);
            }
        }
        return defaultColor;
    }
}
