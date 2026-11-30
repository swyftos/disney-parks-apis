package com.disney.wdpro.support.util;

import android.content.res.Resources;
import android.util.TypedValue;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class ResourcesUtil {
    private ResourcesUtil() {
    }

    public static int getDimen(Resources res, int resId) {
        return (int) (res.getDimension(resId) / res.getDisplayMetrics().density);
    }

    public static float getFloat(Resources res, int resId) {
        TypedValue typedValue = new TypedValue();
        res.getValue(resId, typedValue, true);
        return typedValue.getFloat();
    }
}
