package com.disney.cruise.disneycruise.cache;

import android.app.Application;
import android.content.SharedPreferences;
import com.braze.Constants;
import com.couchbase.lite.internal.core.C4Constants;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.util.encrypt.CryptoSecurityUtils;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppOfflineCachePreferences.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0012\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/cruise/disneycruise/cache/AppOfflineCachePreferences;", "", "application", "Landroid/app/Application;", "cryptoSecurityUtils", "Lcom/go/disney/disneycruise/util/encrypt/CryptoSecurityUtils;", "appMetricsHelper", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "<init>", "(Landroid/app/Application;Lcom/go/disney/disneycruise/util/encrypt/CryptoSecurityUtils;Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;)V", "preferences", "Landroid/content/SharedPreferences;", "saveOfflineCachePreference", "", Constants.BRAZE_WEBVIEW_URL_EXTRA, "", "json", "getOfflineCachePreference", "clear", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class AppOfflineCachePreferences {
    private final AppMetricsHelper appMetricsHelper;
    private final Application application;
    private SharedPreferences preferences;

    @Inject
    public AppOfflineCachePreferences(Application application, CryptoSecurityUtils cryptoSecurityUtils, AppMetricsHelper appMetricsHelper) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(cryptoSecurityUtils, "cryptoSecurityUtils");
        Intrinsics.checkNotNullParameter(appMetricsHelper, "appMetricsHelper");
        this.application = application;
        this.appMetricsHelper = appMetricsHelper;
        this.preferences = cryptoSecurityUtils.getEncryptedSharedPreferences(application, "appOfflineCachePreferences");
    }

    public final void saveOfflineCachePreference(String url, String json) {
        Intrinsics.checkNotNullParameter(url, Constants.BRAZE_WEBVIEW_URL_EXTRA);
        Intrinsics.checkNotNullParameter(json, "json");
        this.preferences.edit().putString(url, json).apply();
    }

    public final String getOfflineCachePreference(String url) {
        Intrinsics.checkNotNullParameter(url, Constants.BRAZE_WEBVIEW_URL_EXTRA);
        return this.preferences.getString(url, null);
    }

    public final void clear() {
        try {
            this.preferences.edit().clear().apply();
        } catch (Exception e) {
            this.appMetricsHelper.recordHandledException(e);
            this.application.getSharedPreferences("appOfflineCachePreferences", 0).edit().clear().apply();
        }
    }
}
