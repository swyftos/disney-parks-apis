package com.go.disney.disneycruise.util;

import android.content.Context;
import android.util.TypedValue;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class ResourceUtils {
    private ResourceUtils() {
    }

    public static int getColorFromThemeAttribute(Context context, int i) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i, typedValue, true);
        return typedValue.resourceId;
    }

    public static int getStyleFromThemeAttribute(Context context, int i) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i, typedValue, true);
        return typedValue.data;
    }
}
