package com.adobe.marketing.mobile.services.uri;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceConstants;
import com.adobe.marketing.mobile.services.ServiceProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: UriService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/adobe/marketing/mobile/services/uri/UriService;", "Lcom/adobe/marketing/mobile/services/uri/UriOpening;", "()V", "uriHandler", "Lcom/adobe/marketing/mobile/services/uri/URIHandler;", "openUri", "", "uri", "", "setUriHandler", "", "handler", "Companion", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nUriService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UriService.kt\ncom/adobe/marketing/mobile/services/uri/UriService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,59:1\n1#2:60\n*E\n"})
public final class UriService implements UriOpening {
    private static final String LOG_TAG = "UriService";
    private URIHandler uriHandler;

    @Override // com.adobe.marketing.mobile.services.uri.UriOpening
    public boolean openUri(String uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (StringsKt.isBlank(uri)) {
            Log.debug(ServiceConstants.LOG_TAG, LOG_TAG, "Cannot open URI. URI is empty.", new Object[0]);
            return false;
        }
        Activity currentActivity = ServiceProvider.getInstance().getAppContextService().getCurrentActivity();
        if (currentActivity == null) {
            Log.debug(ServiceConstants.LOG_TAG, LOG_TAG, "Cannot open URI: " + uri + ". No current activity found.", new Object[0]);
            return false;
        }
        URIHandler uRIHandler = this.uriHandler;
        Intent uRIDestination = uRIHandler != null ? uRIHandler.getURIDestination(uri) : null;
        if (uRIDestination == null) {
            try {
                uRIDestination = new Intent("android.intent.action.VIEW");
                uRIDestination.setData(Uri.parse(uri));
            } catch (Exception e) {
                Log.debug(ServiceConstants.LOG_TAG, LOG_TAG, "Failed to open URI: " + uri + ". " + e.getMessage(), new Object[0]);
                return false;
            }
        }
        currentActivity.startActivity(uRIDestination);
        return true;
    }

    @Override // com.adobe.marketing.mobile.services.uri.UriOpening
    public void setUriHandler(URIHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.uriHandler = handler;
    }
}
