package com.disney.wdpro.ma.support.extensions;

import android.content.Context;
import android.content.res.Resources;
import com.disney.wdpro.ma.support.core.R;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0001\u0010\u0003\u001a\u00020\u0001H\u0007\u001a\u0016\u0010\u0004\u001a\u00020\u0005*\u00020\u00022\b\b\u0001\u0010\u0003\u001a\u00020\u0001H\u0007\u001a\u0016\u0010\u0006\u001a\u00020\u0005*\u00020\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u0001H\u0007\u001a\f\u0010\b\u001a\u00020\t*\u00020\u0002H\u0007\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u00020\n2\b\b\u0001\u0010\u0003\u001a\u00020\u0001H\u0007\u001a\u0016\u0010\u0004\u001a\u00020\u0005*\u00020\n2\b\b\u0001\u0010\u0003\u001a\u00020\u0001H\u0007¨\u0006\u000b"}, d2 = {ComposeSessionReplayConstants.CSS.PX_UNIT, "", "Landroid/content/res/Resources;", "dimen", "dp", "", "getRawDimension", "dimenRes", "getDeviceDpi", "", "Landroid/content/Context;", "ma-support-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ResourcesExtensionsKt {
    @Deprecated(message = "Use ResourceExtensions in ma-core", replaceWith = @ReplaceWith(expression = "com.disney.wdpro.ma.support.core.extensions.dp", imports = {}))
    public static final float dp(Resources resources, int i) {
        Intrinsics.checkNotNullParameter(resources, "<this>");
        return px(resources, i) / resources.getDisplayMetrics().density;
    }

    @Deprecated(message = "Use ResourceExtensions in ma-core", replaceWith = @ReplaceWith(expression = "com.disney.wdpro.ma.support.core.extensions.getDeviceDpi", imports = {}))
    public static final String getDeviceDpi(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "<this>");
        String string = resources.getString(R.string.ma_screen_density);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Deprecated(message = "Use ResourceExtensions in ma-core", replaceWith = @ReplaceWith(expression = "com.disney.wdpro.ma.support.core.extensions.getRawDimension", imports = {}))
    public static final float getRawDimension(Resources resources, int i) {
        Intrinsics.checkNotNullParameter(resources, "<this>");
        return resources.getDimension(i) / resources.getDisplayMetrics().density;
    }

    @Deprecated(message = "Use ResourceExtensions in ma-core", replaceWith = @ReplaceWith(expression = "com.disney.wdpro.ma.support.core.extensions.px", imports = {}))
    public static final int px(Resources resources, int i) {
        Intrinsics.checkNotNullParameter(resources, "<this>");
        return (int) resources.getDimension(i);
    }

    @Deprecated(message = "Use ResourceExtensions in ma-core", replaceWith = @ReplaceWith(expression = "com.disney.wdpro.ma.support.core.extensions.dp", imports = {}))
    public static final float dp(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return px(context, i) / context.getResources().getDisplayMetrics().density;
    }

    @Deprecated(message = "Use ResourceExtensions in ma-core", replaceWith = @ReplaceWith(expression = "com.disney.wdpro.ma.support.core.extensions.px", imports = {}))
    public static final int px(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return (int) context.getResources().getDimension(i);
    }
}
