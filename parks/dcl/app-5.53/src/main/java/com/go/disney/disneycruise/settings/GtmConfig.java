package com.go.disney.disneycruise.settings;

import android.content.Context;
import com.disney.wdpro.commons.security.DecryptionHandler;
import com.disney.wdpro.dlog.DLog;
import com.go.disney.disneycruise.R$raw;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.di.DclCommonsComponentProvider;
import com.go.disney.disneycruise.util.encrypt.CryptoSecurityUtilsImpl;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.tagmanager.ContainerHolder;
import com.google.android.gms.tagmanager.TagManager;
import javax.inject.Inject;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class GtmConfig {
    private static final String TAG = "GtmConfig";
    private static GtmConfig instance;
    private final AppMetricsHelper appMetricsHelper;
    private final Context context;
    private final DclSettings dclSettings;
    private final DecryptionHandler decryptionHandler;
    private JSONObject jsonDefaultGtmValues;
    private final RemoteGtmKeysRepeatingStore remoteGtmKeysRepeatingStore;
    private final TagManager tagManager;

    public interface OnFetchListener {
        void onFinished();
    }

    @Deprecated
    private GtmConfig(Context context, RemoteGtmKeysRepeatingStore remoteGtmKeysRepeatingStore) {
        this(TagManager.getInstance(context), new DclSettings(new CryptoSecurityUtilsImpl().getEncryptedSharedPreferences(context, "dclSettings"), remoteGtmKeysRepeatingStore), context, ((DclCommonsComponentProvider) context.getApplicationContext()).getDclCommonsComponent().provideDecryptionHandler(), ((DclCommonsComponentProvider) context.getApplicationContext()).getDclCommonsComponent().provideAppMetricsHelper(), remoteGtmKeysRepeatingStore);
    }

    @Inject
    public GtmConfig(TagManager tagManager, DclSettings dclSettings, Context context, DecryptionHandler decryptionHandler, AppMetricsHelper appMetricsHelper, RemoteGtmKeysRepeatingStore remoteGtmKeysRepeatingStore) {
        this.tagManager = tagManager;
        this.dclSettings = dclSettings;
        this.context = context;
        this.decryptionHandler = decryptionHandler;
        this.appMetricsHelper = appMetricsHelper;
        this.remoteGtmKeysRepeatingStore = remoteGtmKeysRepeatingStore;
        initialize();
    }

    private void initialize() {
        try {
            this.jsonDefaultGtmValues = new JSONObject(readEncryptedFile("default_gtm_values.bin"));
        } catch (JSONException e) {
            DLog.e(e, TAG + " Cannot get decrypted values: " + e.getMessage(), new Object[0]);
            this.appMetricsHelper.recordHandledException(e);
        }
    }

    @Deprecated
    public static void init(Context context) {
        instance = new GtmConfig(context.getApplicationContext(), new RemoteGtmKeysRepeatingStore(new CryptoSecurityUtilsImpl().getEncryptedSharedPreferences(context, "RemoteGtmKeysRepeatingStore")));
    }

    @Deprecated
    public static GtmConfig getInstance() {
        GtmConfig gtmConfig = instance;
        if (gtmConfig != null) {
            return gtmConfig;
        }
        throw new RuntimeException("Did you forget to call init?");
    }

    public void fetch(final OnFetchListener onFetchListener) {
        this.tagManager.loadContainerPreferNonDefault(this.context.getString(R$string.gtm_container_id), R$raw.gtm_default_container).setResultCallback(new ResultCallback() { // from class: com.go.disney.disneycruise.settings.GtmConfig$$ExternalSyntheticLambda0
            @Override // com.google.android.gms.common.api.ResultCallback
            public final void onResult(Result result) {
                this.f$0.lambda$fetch$0(onFetchListener, (ContainerHolder) result);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fetch$0(OnFetchListener onFetchListener, ContainerHolder containerHolder) {
        this.dclSettings.putGtmValues(containerHolder.getContainer());
        onFetchListener.onFinished();
    }

    private String readEncryptedFile(String str) {
        return this.decryptionHandler.decryptAssetFile(str);
    }

    private String getSetting(GtmSetting gtmSetting) {
        return this.dclSettings.getSetting(gtmSetting.code, gtmSetting.defaultValue);
    }

    private String getSettingOrDecryptedDefaultValue(GtmSetting gtmSetting) {
        return this.dclSettings.getSetting(gtmSetting.code, getDecryptedDefaultValue(gtmSetting));
    }

    private String getDecryptedDefaultValue(GtmSetting gtmSetting) {
        JSONObject jSONObject = this.jsonDefaultGtmValues;
        if (jSONObject == null) {
            return null;
        }
        try {
            return jSONObject.getString(gtmSetting.code);
        } catch (JSONException e) {
            DLog.e(e, TAG + "There is no decrypted value: " + e.getMessage(), new Object[0]);
            this.appMetricsHelper.recordHandledException(e);
            return null;
        }
    }

    private String getSetting(RemoteGtmKeysRepeatingStore remoteGtmKeysRepeatingStore, GtmSetting gtmSetting) {
        return remoteGtmKeysRepeatingStore.getSetting(gtmSetting.code, gtmSetting.defaultValue);
    }

    private void putSetting(GtmSetting gtmSetting, String str) {
        this.dclSettings.putSetting(gtmSetting.code, str);
    }

    public String getAppMinSupportedVersionName() {
        return getSetting(GtmSetting.APP_MIN_SUPPORTED_VERSION_NAME);
    }

    public String getAppPlayStoreUrl() {
        return getSetting(GtmSetting.APP_PLAY_STORE_URL);
    }

    public boolean isShipNetworkRequired() {
        return Boolean.parseBoolean(getSetting(GtmSetting.SHIP_NETWORK_REQUIRED));
    }

    public long getHttpRequestConnectionTimeout() {
        return Long.parseLong(getSetting(GtmSetting.HTTP_REQUEST_CONNECTION_TIMEOUT));
    }

    public long getHttpRequestRetryAttempts() {
        return Long.parseLong(getSetting(GtmSetting.HTTP_REQUEST_RETRY_ATTEMPTS));
    }

    public long getHttpRequestRetryDelay() {
        return Long.parseLong(getSetting(GtmSetting.HTTP_REQUEST_RETRY_DELAY));
    }

    public String getBaseUrl() {
        String staticBaseUrl = isStaticEnvEnabled() ? getStaticBaseUrl() : getSetting(GtmSetting.BASE_URL);
        return staticBaseUrl != null ? staticBaseUrl : this.context.getString(R$string.base_url);
    }

    public String getBaseImageUrl() {
        String setting = getSetting(GtmSetting.BASE_IMAGE_URL);
        return setting != null ? setting : this.context.getString(R$string.base_image_url);
    }

    public String getConfigEndpointPath() {
        return isStaticEnvEnabled() ? getStaticConfigEndpointPath() : getSetting(GtmSetting.ENDPOINT_PATH_CONFIG);
    }

    public boolean isStaticEnvEnabled() {
        return Boolean.parseBoolean(getSetting(GtmSetting.STATIC_ENV_TOGGLE));
    }

    public String getStaticBaseUrl() {
        return this.context.getString(R$string.static_base_url);
    }

    public String getStaticConfigEndpointPath() {
        return "/static-service/megalodon/v2/service/config";
    }

    public String getChatUserDomain() {
        return getSetting(GtmSetting.CHAT_USER_DOMAIN);
    }

    public String getChatGroupDomain() {
        return getSetting(GtmSetting.CHAT_GROUP_DOMAIN);
    }

    public String getOpenfireChatDomain() {
        return getSetting(GtmSetting.OPENFIRE_CHAT_DOMAIN);
    }

    public long getOpenfireChatPort() {
        return Long.parseLong(getSetting(GtmSetting.OPENFIRE_CHAT_PORT));
    }

    public String getGlobalEaglePublicKey() {
        return getSettingOrDecryptedDefaultValue(GtmSetting.GLOBAL_EAGLE_PUBLIC_KEY);
    }

    public String getGlobalEagleSecretKey() {
        return getSettingOrDecryptedDefaultValue(GtmSetting.GLOBAL_EAGLE_SECRET_KEY);
    }

    public boolean isForceAtHomeEnabled() {
        return Boolean.parseBoolean(getSetting(GtmSetting.FORCE_AT_HOME_TOGGLE));
    }

    public boolean isSystemDateOverride() {
        return Boolean.parseBoolean(getSetting(GtmSetting.SYSTEM_DATE_OVERRIDE_TOGGLE));
    }

    public String getOverriddenSystemDate() {
        return getSetting(GtmSetting.OVERRIDDEN_SYSTEM_DATE);
    }

    public String getAuthenticationBaseUrl() {
        return getSetting(this.remoteGtmKeysRepeatingStore, GtmSetting.AUTHENTICATION_BASE_URL);
    }

    public String getFavoriteBaseUrl() {
        return getSetting(this.remoteGtmKeysRepeatingStore, GtmSetting.FAVORITE_BASE_URL);
    }

    public String getGuestBaseUrl() {
        return getSetting(this.remoteGtmKeysRepeatingStore, GtmSetting.GUEST_BASE_URL);
    }

    public String getMegalodonV1BaseUrl() {
        return getSetting(this.remoteGtmKeysRepeatingStore, GtmSetting.MEGALODON_V1_BASE_URL);
    }

    public String getShipboardSvcBaseUrl() {
        return getSetting(this.remoteGtmKeysRepeatingStore, GtmSetting.SHIPBOARD_SVC_BASE_URL);
    }

    public String getAssemblyServiceBaseUrl() {
        return getSetting(this.remoteGtmKeysRepeatingStore, GtmSetting.ASSEMBLY_SERVICE_BASE_URL);
    }

    public String getPlayAssemblyServiceBaseUrl() {
        return getSetting(this.remoteGtmKeysRepeatingStore, GtmSetting.PLAY_ASSEMBLY_SERVICE_BASE_URL);
    }

    public boolean isAvoidShowOnboardNotification() {
        return Boolean.parseBoolean(getSetting(GtmSetting.AVOID_SHOW_ONBOARD_NOTIFICATION));
    }

    public boolean isConnectedToShipNetwork() {
        return Boolean.parseBoolean(getSetting(GtmSetting.CONNECTED_TO_SHIP_NETWORK));
    }

    public void setConnectedToShipNetwork(boolean z) {
        putSetting(GtmSetting.CONNECTED_TO_SHIP_NETWORK, String.valueOf(z));
    }

    public boolean isVirtualQueueOverride() {
        return Boolean.parseBoolean(getSetting(GtmSetting.OVERRIDE_VIRTUAL_QUEUE_TOGGLE));
    }

    public boolean isFolioDigitalReceiptsOverride() {
        return Boolean.parseBoolean(getSetting(GtmSetting.OVERRIDE_FOLIO_DIGITAL_RECEIPTS_TOGGLE));
    }

    public boolean isMinorPermissionToggleOverride() {
        return Boolean.parseBoolean(getSetting(GtmSetting.OVERRIDE_MINOR_PERMISSION_TOGGLE));
    }

    public boolean isMagicBandPlusEnabled() {
        return Boolean.parseBoolean(getSetting(GtmSetting.MAGIC_BAND_PLUS_TOGGLE));
    }

    public boolean isGJEEnabled() {
        return Boolean.parseBoolean(getSetting(GtmSetting.GJE_TOGGLE));
    }

    public boolean isContextualDashboardToggleOverride() {
        return Boolean.parseBoolean(getSetting(GtmSetting.OVERRIDE_CONTEXTUAL_DASHBOARD_TOGGLE));
    }

    public boolean isPastVoyageConverterEnabled() {
        return Boolean.parseBoolean(getSetting(GtmSetting.PAST_VOYAGES_CONVERTER_TOGGLE));
    }

    public String getPastVoyagesConverterValues() {
        return getSetting(GtmSetting.PAST_VOYAGES_CONVERTER_VALUES);
    }

    public String getEndpointPathRegisterDeviceIP() {
        return getSetting(GtmSetting.ENDPOINT_PATH_REGISTER_DEVICE_IP);
    }
}
