package com.adobe.marketing.mobile.internal.configuration;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NamedCollection;
import com.adobe.marketing.mobile.services.ServiceProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AppIdManager.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0002J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0002\b\bJ\u000f\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0002\b\nJ\r\u0010\u000b\u001a\u00020\fH\u0000¢\u0006\u0002\b\rJ\u0015\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u0010R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/adobe/marketing/mobile/internal/configuration/AppIdManager;", "", "()V", "configStateStoreCollection", "Lcom/adobe/marketing/mobile/services/NamedCollection;", "getAppIDFromManifest", "", "getAppIDFromPersistence", "getAppIDFromPersistence$core_phoneRelease", "loadAppId", "loadAppId$core_phoneRelease", "removeAppIdFromPersistence", "", "removeAppIdFromPersistence$core_phoneRelease", "saveAppIdToPersistence", "appId", "saveAppIdToPersistence$core_phoneRelease", "Companion", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class AppIdManager {
    private static final String LOG_TAG = "AppIdManager";
    private final NamedCollection configStateStoreCollection = ServiceProvider.getInstance().getDataStoreService().getNamedCollection("AdobeMobile_ConfigState");

    public final void saveAppIdToPersistence$core_phoneRelease(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        if (StringsKt.isBlank(appId)) {
            Log.trace(ConfigurationExtension.TAG, LOG_TAG, "Attempting to set empty App Id into persistence.", new Object[0]);
            return;
        }
        NamedCollection namedCollection = this.configStateStoreCollection;
        if (namedCollection != null) {
            namedCollection.setString(ConfigurationStateManager.PERSISTED_APPID, appId);
        }
    }

    public final void removeAppIdFromPersistence$core_phoneRelease() {
        Log.trace(ConfigurationExtension.TAG, LOG_TAG, "Attempting to set empty App Id into persistence.", new Object[0]);
        NamedCollection namedCollection = this.configStateStoreCollection;
        if (namedCollection != null) {
            namedCollection.remove(ConfigurationStateManager.PERSISTED_APPID);
        }
    }

    public final String loadAppId$core_phoneRelease() {
        String appIDFromPersistence$core_phoneRelease = getAppIDFromPersistence$core_phoneRelease();
        if (appIDFromPersistence$core_phoneRelease != null) {
            Log.trace(ConfigurationExtension.TAG, LOG_TAG, "Retrieved AppId from persistence.", new Object[0]);
        }
        if (appIDFromPersistence$core_phoneRelease == null && (appIDFromPersistence$core_phoneRelease = getAppIDFromManifest()) != null) {
            Log.trace(ConfigurationExtension.TAG, LOG_TAG, "Retrieved AppId from manifest.", new Object[0]);
            saveAppIdToPersistence$core_phoneRelease(appIDFromPersistence$core_phoneRelease);
        }
        return appIDFromPersistence$core_phoneRelease;
    }

    public final String getAppIDFromPersistence$core_phoneRelease() {
        NamedCollection namedCollection = this.configStateStoreCollection;
        if (namedCollection != null) {
            return namedCollection.getString(ConfigurationStateManager.PERSISTED_APPID, null);
        }
        return null;
    }

    private final String getAppIDFromManifest() {
        return ServiceProvider.getInstance().getDeviceInfoService().getPropertyFromManifest(ConfigurationStateManager.CONFIG_MANIFEST_APPID_KEY);
    }
}
