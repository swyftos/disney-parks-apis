package com.disney.wdpro.ma.support.core.extensions;

import android.content.Context;
import android.content.res.Resources;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import com.disney.wdpro.ma.support.core.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0001\u0010\u0003\u001a\u00020\u0001\u001a\u0014\u0010\u0004\u001a\u00020\u0005*\u00020\u00022\b\b\u0001\u0010\u0003\u001a\u00020\u0001\u001a\u0014\u0010\u0006\u001a\u00020\u0005*\u00020\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u0001\u001a\n\u0010\b\u001a\u00020\t*\u00020\u0002\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\n2\b\b\u0001\u0010\u0003\u001a\u00020\u0001\u001a\u0014\u0010\u0004\u001a\u00020\u0005*\u00020\n2\b\b\u0001\u0010\u0003\u001a\u00020\u0001¨\u0006\u000b"}, d2 = {"px", MMEConstants.EMPTY, "Landroid/content/res/Resources;", "dimen", "dp", MMEConstants.EMPTY, "getRawDimension", "dimenRes", "getDeviceDpi", MMEConstants.EMPTY, "Landroid/content/Context;", "ma-core_release"}, k = InMobileRootLogCallback.f210442, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final class ResourcesExtensionsKt {
    public static final float dp(Resources resources, int i) {
        Intrinsics.checkNotNullParameter(resources, "<this>");
        return px(resources, i) / resources.getDisplayMetrics().density;
    }

    public static final String getDeviceDpi(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "<this>");
        String string = resources.getString(R.string.ma_screen_density);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final float getRawDimension(Resources resources, int i) {
        Intrinsics.checkNotNullParameter(resources, "<this>");
        return resources.getDimension(i) / resources.getDisplayMetrics().density;
    }

    public static final int px(Resources resources, int i) {
        Intrinsics.checkNotNullParameter(resources, "<this>");
        return (int) resources.getDimension(i);
    }

    public static final float dp(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return px(context, i) / context.getResources().getDisplayMetrics().density;
    }

    public static final int px(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return (int) context.getResources().getDimension(i);
    }
}
