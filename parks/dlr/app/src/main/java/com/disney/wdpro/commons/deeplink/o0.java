package com.disney.wdpro.commons.deeplink;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001d\u0010\u000b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\f\u001a\u001d\u0010\u000e\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000f\u001a!\u0010\u0012\u001a\u00020\u0011*\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroid/net/Uri;", "uri", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "c", "(Landroid/net/Uri;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "", "d", "(Ljava/lang/String;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "Landroid/content/Context;", "context", "url", "a", "(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;", "deepLinkPath", "b", "(Landroid/content/Context;Ljava/lang/String;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "Lcom/disney/wdpro/aligator/c;", "", "e", "(Lcom/disney/wdpro/aligator/c;Landroid/content/Context;Ljava/lang/String;)V", "android-ref-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName(name = "DeepLinkUtils")
public final class o0 {
    @NotNull
    public static final Uri a(@NotNull Context context, @NotNull String str) {
        Intrinsics.checkNotNullParameter(context, "context");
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

    @NotNull
    public static final IntentNavigationEntry b(@NotNull Context context, @NotNull String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "deepLinkPath");
        return c(a(context, str));
    }

    @NotNull
    public static final IntentNavigationEntry c(@NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(intent).m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }

    @NotNull
    public static final IntentNavigationEntry d(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "uri");
        Uri uri = Uri.parse(str);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        return c(uri);
    }

    public static final void e(@NotNull com.disney.wdpro.aligator.c cVar, @NotNull Context context, @NotNull String str) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "deepLinkPath");
        cVar.o(b(context, str));
    }
}
