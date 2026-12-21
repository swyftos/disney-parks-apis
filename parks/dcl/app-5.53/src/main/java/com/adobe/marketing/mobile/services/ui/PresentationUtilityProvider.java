package com.adobe.marketing.mobile.services.ui;

import android.app.Activity;
import android.app.Application;
import java.io.InputStream;
import kotlin.Metadata;

/* JADX INFO: compiled from: PresentationUtilityProvider.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H&J\n\u0010\t\u001a\u0004\u0018\u00010\nH&J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0007H&¨\u0006\u000e"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/PresentationUtilityProvider;", "", "getApplication", "Landroid/app/Application;", "getCachedContent", "Ljava/io/InputStream;", "cacheName", "", "key", "getCurrentActivity", "Landroid/app/Activity;", "openUri", "", "uri", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface PresentationUtilityProvider {
    Application getApplication();

    InputStream getCachedContent(String cacheName, String key);

    Activity getCurrentActivity();

    boolean openUri(String uri);
}
