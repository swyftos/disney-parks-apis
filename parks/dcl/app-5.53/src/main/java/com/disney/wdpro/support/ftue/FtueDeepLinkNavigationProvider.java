package com.disney.wdpro.support.ftue;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.deeplink.BaseDeepLinkNavigationProvider;
import com.disney.wdpro.commons.deeplink.DeepLinkFtue;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FtueDeepLinkNavigationProvider.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0005\u001a\u00020\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/support/ftue/FtueDeepLinkNavigationProvider;", "Lcom/disney/wdpro/commons/deeplink/BaseDeepLinkNavigationProvider;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "registerAll", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class FtueDeepLinkNavigationProvider extends BaseDeepLinkNavigationProvider {
    private final Context context;

    public FtueDeepLinkNavigationProvider(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final FtueDeepLinkNavigationProvider registerAll() {
        register(DeepLinkFtue.FLOW.getLink(), new Function1<Uri, IntentNavigationEntry>() { // from class: com.disney.wdpro.support.ftue.FtueDeepLinkNavigationProvider.registerAll.1
            {
                super(1);
            }

            /* JADX WARN: Type inference failed for: r3v8, types: [com.disney.wdpro.aligator.IntentNavigationEntry] */
            public final IntentNavigationEntry invoke(Uri uri) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intent intent = new Intent(FtueDeepLinkNavigationProvider.this.context, (Class<?>) FtueActivity.class);
                intent.setAction("ftue_start_lob");
                intent.putExtra("feature", uri.getQueryParameter("feature"));
                String queryParameter = uri.getQueryParameter("success");
                if (queryParameter != null) {
                    intent.putExtra("success", queryParameter);
                }
                String queryParameter2 = uri.getQueryParameter("ignoreOptionals");
                if (queryParameter2 != null) {
                    Locale locale = Locale.US;
                    Intrinsics.checkNotNullExpressionValue(locale, "US");
                    String lowerCase = queryParameter2.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    boolean z = true;
                    if (!Intrinsics.areEqual(lowerCase, "true") && Intrinsics.areEqual(lowerCase, "false")) {
                        z = false;
                    }
                    intent.putExtra("ignoreOptionals", z);
                }
                return new IntentNavigationEntry.Builder(intent).build2();
            }
        });
        return this;
    }
}
