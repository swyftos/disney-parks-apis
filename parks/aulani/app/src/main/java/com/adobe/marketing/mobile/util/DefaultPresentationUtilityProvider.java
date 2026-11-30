package com.adobe.marketing.mobile.util;

import android.app.Activity;
import android.app.Application;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.services.caching.CacheResult;
import com.adobe.marketing.mobile.services.ui.PresentationUtilityProvider;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DefaultPresentationUtilityProvider.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0016J\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016J\n\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\bH\u0016¨\u0006\u000f"}, d2 = {"Lcom/adobe/marketing/mobile/util/DefaultPresentationUtilityProvider;", "Lcom/adobe/marketing/mobile/services/ui/PresentationUtilityProvider;", "()V", "getApplication", "Landroid/app/Application;", "getCachedContent", "Ljava/io/InputStream;", "cacheName", "", "key", "getCurrentActivity", "Landroid/app/Activity;", "openUri", "", "uri", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class DefaultPresentationUtilityProvider implements PresentationUtilityProvider {
    public static final int $stable = 0;

    @Override // com.adobe.marketing.mobile.services.ui.PresentationUtilityProvider
    public Application getApplication() {
        return ServiceProvider.getInstance().getAppContextService().getApplication();
    }

    @Override // com.adobe.marketing.mobile.services.ui.PresentationUtilityProvider
    public Activity getCurrentActivity() {
        return ServiceProvider.getInstance().getAppContextService().getCurrentActivity();
    }

    @Override // com.adobe.marketing.mobile.services.ui.PresentationUtilityProvider
    public InputStream getCachedContent(String cacheName, String key) {
        Intrinsics.checkNotNullParameter(cacheName, "cacheName");
        Intrinsics.checkNotNullParameter(key, "key");
        CacheResult cacheResult = ServiceProvider.getInstance().getCacheService().get(cacheName, key);
        if (cacheResult != null) {
            return cacheResult.getData();
        }
        return null;
    }

    @Override // com.adobe.marketing.mobile.services.ui.PresentationUtilityProvider
    public boolean openUri(String uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return ServiceProvider.getInstance().getUriService().openUri(uri);
    }
}
