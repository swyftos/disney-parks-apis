package com.disney.wdpro.ma.support.core.deeplinks;

import android.content.Context;
import android.net.Uri;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import com.disney.wdpro.commons.deeplink.g0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0016\u0010\u0006\u001a\n \u0007*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/support/core/deeplinks/MADefaultDeepLinkSchemaProvider;", "Lcom/disney/wdpro/ma/support/core/deeplinks/MADeepLinkSchemaProvider;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "appContext", "kotlin.jvm.PlatformType", "addSchema", "Landroid/net/Uri;", "url", MMEConstants.EMPTY, "ma-core_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final class MADefaultDeepLinkSchemaProvider implements MADeepLinkSchemaProvider {
    private final Context appContext;

    public MADefaultDeepLinkSchemaProvider(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.appContext = context.getApplicationContext();
    }

    @Override // com.disney.wdpro.ma.support.core.deeplinks.MADeepLinkSchemaProvider
    public Uri addSchema(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Context context = this.appContext;
        Intrinsics.checkNotNullExpressionValue(context, "appContext");
        return g0.a(context, url);
    }
}
