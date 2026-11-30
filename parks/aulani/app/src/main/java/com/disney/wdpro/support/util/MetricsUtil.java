package com.disney.wdpro.support.util;

import android.content.Context;
import android.content.res.Resources;
import kotlin.Metadata;

/* JADX INFO: compiled from: MetricsUtil.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/support/util/MetricsUtil;", "", "()V", "dpToPixel", "", "dp", "context", "Landroid/content/Context;", "pixelsToDp", "pixel", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MetricsUtil {
    public static final MetricsUtil INSTANCE = new MetricsUtil();

    private MetricsUtil() {
    }

    public final float dpToPixel(float dp, Context context) {
        int i;
        if (context != null) {
            i = context.getResources().getDisplayMetrics().densityDpi;
        } else {
            i = Resources.getSystem().getDisplayMetrics().densityDpi;
        }
        return dp * (i / 160);
    }

    public final float pixelsToDp(float pixel, Context context) {
        int i;
        if (context != null) {
            i = context.getResources().getDisplayMetrics().densityDpi;
        } else {
            i = Resources.getSystem().getDisplayMetrics().densityDpi;
        }
        return pixel / (i / 160);
    }
}
