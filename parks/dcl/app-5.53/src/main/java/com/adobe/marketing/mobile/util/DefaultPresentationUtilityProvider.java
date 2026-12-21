package com.adobe.marketing.mobile.util;

import android.app.Activity;
import android.app.Application;
import androidx.core.app.NotificationManagerCompat;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.services.caching.CacheResult;
import com.adobe.marketing.mobile.services.ui.PresentationUtilityProvider;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DefaultPresentationUtilityProvider.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0016J\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016J\n\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\bH\u0016¨\u0006\u000f"}, d2 = {"Lcom/adobe/marketing/mobile/util/DefaultPresentationUtilityProvider;", "Lcom/adobe/marketing/mobile/services/ui/PresentationUtilityProvider;", "()V", "getApplication", "Landroid/app/Application;", "getCachedContent", "Ljava/io/InputStream;", "cacheName", "", "key", "getCurrentActivity", "Landroid/app/Activity;", "openUri", "", "uri", "core_phoneRelease"}, k = 1, mv = {1, NotificationManagerCompat.IMPORTANCE_MAX, 1}, xi = 48)
public final class DefaultPresentationUtilityProvider implements PresentationUtilityProvider {
    public static final int $stable = 0;

    public Application getApplication() {
        return ServiceProvider.getInstance().getAppContextService().getApplication();
    }

    public Activity getCurrentActivity() {
        return ServiceProvider.getInstance().getAppContextService().getCurrentActivity();
    }

    public InputStream getCachedContent(String cacheName, String key) {
        Intrinsics.checkNotNullParameter(cacheName, "cacheName");
        Intrinsics.checkNotNullParameter(key, "key");
        CacheResult cacheResult = ServiceProvider.getInstance().getCacheService().get(cacheName, key);
        if (cacheResult != null) {
            return cacheResult.getData();
        }
        return null;
    }

    public boolean openUri(String uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return ServiceProvider.getInstance().getUriService().openUri(uri);
    }
}
