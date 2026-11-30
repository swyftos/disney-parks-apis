package com.disney.id.android.core.scalp;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.model.SiteConfig;
import com.disney.id.android.telemetry.TelemetryEventKey;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u001a\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH¦@¢\u0006\u0002\u0010\nJ\u001c\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH&J\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH&J\b\u0010\u0010\u001a\u00020\fH&J\u001a\u0010\u0011\u001a\u00020\u00072\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\tH¦@¢\u0006\u0002\u0010\nJ\b\u0010\u0013\u001a\u00020\u0003H&J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0015H&J\b\u0010\u0016\u001a\u00020\u0003H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/disney/id/android/core/scalp/SiteConfigController;", C4Constants.LogDomain.DEFAULT, "cachedConfigExists", C4Constants.LogDomain.DEFAULT, "getCachedConfigExists", "()Z", "initializeSiteConfigHolder", "Lcom/disney/id/android/core/scalp/SiteConfigResult;", "telemetryEventKey", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cacheConfig", C4Constants.LogDomain.DEFAULT, "siteConfig", "Lcom/disney/id/android/model/SiteConfig;", "readCachedConfig", "removeCachedConfig", "fetchSiteConfig", "passedInTelemetryEventKey", "isBiometricEnabledForClient", "recaptchaSiteKey", C4Constants.LogDomain.DEFAULT, "isRecaptchaEnabled", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface SiteConfigController {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void cacheConfig$default(SiteConfigController siteConfigController, SiteConfig siteConfig, TelemetryEventKey telemetryEventKey, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cacheConfig");
        }
        if ((i & 2) != 0) {
            telemetryEventKey = null;
        }
        siteConfigController.cacheConfig(siteConfig, telemetryEventKey);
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

    static /* synthetic */ Object initializeSiteConfigHolder$default(SiteConfigController siteConfigController, TelemetryEventKey telemetryEventKey, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initializeSiteConfigHolder");
        }
        if ((i & 1) != 0) {
            telemetryEventKey = null;
        }
        return siteConfigController.initializeSiteConfigHolder(telemetryEventKey, continuation);
    }

    static /* synthetic */ SiteConfig readCachedConfig$default(SiteConfigController siteConfigController, TelemetryEventKey telemetryEventKey, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readCachedConfig");
        }
        if ((i & 1) != 0) {
            telemetryEventKey = null;
        }
        return siteConfigController.readCachedConfig(telemetryEventKey);
    }

    void cacheConfig(@NotNull SiteConfig siteConfig, @Nullable TelemetryEventKey telemetryEventKey);

    @Nullable
    Object fetchSiteConfig(@Nullable TelemetryEventKey telemetryEventKey, @NotNull Continuation<? super SiteConfigResult> continuation);

    boolean getCachedConfigExists();

    @Nullable
    Object initializeSiteConfigHolder(@Nullable TelemetryEventKey telemetryEventKey, @NotNull Continuation<? super SiteConfigResult> continuation);

    boolean isBiometricEnabledForClient();

    boolean isRecaptchaEnabled();

    @Nullable
    SiteConfig readCachedConfig(@Nullable TelemetryEventKey telemetryEventKey);

    @Nullable
    String recaptchaSiteKey();

    void removeCachedConfig();
}
