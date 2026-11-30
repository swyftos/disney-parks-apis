package com.disney.wdpro.commons.deeplink;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\t\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u001d\u0010\f\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\r\u001a!\u0010\u0010\u001a\u00020\u000f*\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroid/net/Uri;", "uri", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "c", "(Landroid/net/Uri;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "", "url", "a", "(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;", "deepLinkPath", "b", "(Landroid/content/Context;Ljava/lang/String;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "Lcom/disney/wdpro/aligator/c;", "", "d", "(Lcom/disney/wdpro/aligator/c;Landroid/content/Context;Ljava/lang/String;)V", "android-ref-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName(name = "DeepLinkUtils")
public final class g0 {
    public static final Uri a(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(str, "url");
        Uri uri = Uri.parse(str);
        if (!uri.isAbsolute()) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str2 = String.format("%s://%s", Arrays.copyOf(new Object[]{context.getString(com.disney.wdpro.commons.s.deeplink_schema), str}, 2));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            uri = Uri.parse(str2);
        }
        Intrinsics.checkNotNullExpressionValue(uri, "run(...)");
        return uri;
    }

    public static final IntentNavigationEntry b(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(str, "deepLinkPath");
        return c(a(context, str));
    }

    public static final IntentNavigationEntry c(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        IntentNavigationEntry intentNavigationEntryBuild = new IntentNavigationEntry.b(intent).build();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryBuild, "build(...)");
        return intentNavigationEntryBuild;
    }

    public static final void d(com.disney.wdpro.aligator.c cVar, Context context, String str) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(str, "deepLinkPath");
        cVar.o(b(context, str));
    }
}
