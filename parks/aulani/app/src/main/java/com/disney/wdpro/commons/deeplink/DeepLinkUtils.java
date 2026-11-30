package com.disney.wdpro.commons.deeplink;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.commons.R;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: DeepLinkUtils.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005\u001a\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0005\u001a\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0001\u001a\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005\u001a\u001a\u0010\n\u001a\u00020\u000b*\u00020\f2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0005¨\u0006\r"}, d2 = {"addDeepLinkSchema", "Landroid/net/Uri;", "context", "Landroid/content/Context;", "url", "", "getDeepLinkNavigation", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "deepLinkPath", "uri", "navigateToDeepLink", "", "Lcom/disney/wdpro/aligator/Navigator;", "android-ref-commons_release"}, k = 2, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class DeepLinkUtils {
    /* JADX WARN: Type inference failed for: r2v2, types: [com.disney.wdpro.aligator.IntentNavigationEntry, java.lang.Object] */
    public static final IntentNavigationEntry getDeepLinkNavigation(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        ?? Build2 = new IntentNavigationEntry.Builder(intent).build2();
        Intrinsics.checkNotNullExpressionValue((Object) Build2, "Builder(intent).build()");
        return Build2;
    }

    public static final IntentNavigationEntry getDeepLinkNavigation(String str) {
        Intrinsics.checkNotNullParameter(str, "uri");
        Uri uri = Uri.parse(str);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(uri)");
        return getDeepLinkNavigation(uri);
    }

    public static final Uri addDeepLinkSchema(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "url");
        Uri uri = Uri.parse(str);
        if (!uri.isAbsolute()) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str2 = String.format("%s://%s", Arrays.copyOf(new Object[]{context.getString(R.string.deeplink_schema), str}, 2));
            Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
            uri = Uri.parse(str2);
        }
        Intrinsics.checkNotNullExpressionValue(uri, "parse(url).run {\n       …)\n            }\n        }");
        return uri;
    }

    public static final IntentNavigationEntry getDeepLinkNavigation(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "deepLinkPath");
        return getDeepLinkNavigation(addDeepLinkSchema(context, str));
    }

    public static final void navigateToDeepLink(Navigator navigator, Context context, String str) {
        Intrinsics.checkNotNullParameter(navigator, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "deepLinkPath");
        navigator.navigateTo((NavigationEntry<?>) getDeepLinkNavigation(context, str));
    }
}
