package com.disney.id.android.core.scalp;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.telemetry.TelemetryEventKey;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: SiteConfigController.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b`\u0018\u00002\u00020\u0001J\u001a\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH¦@¢\u0006\u0002\u0010\nJ\u001c\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH&J\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH&J\b\u0010\u0010\u001a\u00020\fH&J\u001a\u0010\u0011\u001a\u00020\u00072\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\tH¦@¢\u0006\u0002\u0010\nR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/disney/id/android/core/scalp/SiteConfigController;", "", "cachedConfigExists", "", "getCachedConfigExists", "()Z", "initializeSiteConfigHolder", "Lcom/disney/id/android/core/scalp/SiteConfigResult;", "telemetryEventKey", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cacheConfig", "", "configJSON", "", "readCachedConfig", "removeCachedConfig", "fetchSiteConfig", "passedInTelemetryEventKey", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public interface SiteConfigController {
    void cacheConfig(String configJSON, TelemetryEventKey telemetryEventKey);

    Object fetchSiteConfig(TelemetryEventKey telemetryEventKey, Continuation<? super SiteConfigResult> continuation);

    boolean getCachedConfigExists();

    Object initializeSiteConfigHolder(TelemetryEventKey telemetryEventKey, Continuation<? super SiteConfigResult> continuation);

    String readCachedConfig(TelemetryEventKey telemetryEventKey);

    void removeCachedConfig();

    /* JADX INFO: compiled from: SiteConfigController.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object initializeSiteConfigHolder$default(SiteConfigController siteConfigController, TelemetryEventKey telemetryEventKey, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initializeSiteConfigHolder");
        }
        if ((i & 1) != 0) {
            telemetryEventKey = null;
        }
        return siteConfigController.initializeSiteConfigHolder(telemetryEventKey, continuation);
    }

    static /* synthetic */ void cacheConfig$default(SiteConfigController siteConfigController, String str, TelemetryEventKey telemetryEventKey, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cacheConfig");
        }
        if ((i & 2) != 0) {
            telemetryEventKey = null;
        }
        siteConfigController.cacheConfig(str, telemetryEventKey);
    }

    static /* synthetic */ String readCachedConfig$default(SiteConfigController siteConfigController, TelemetryEventKey telemetryEventKey, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readCachedConfig");
        }
        if ((i & 1) != 0) {
            telemetryEventKey = null;
        }
        return siteConfigController.readCachedConfig(telemetryEventKey);
    }

    static /* synthetic */ Object fetchSiteConfig$default(SiteConfigController siteConfigController, TelemetryEventKey telemetryEventKey, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchSiteConfig");
        }
        if ((i & 1) != 0) {
            telemetryEventKey = null;
        }
        return siteConfigController.fetchSiteConfig(telemetryEventKey, continuation);
    }
}
