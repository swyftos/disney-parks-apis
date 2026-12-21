package com.go.disney.disneycruise.onboard.remote;

import android.content.Context;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.di.DclCommonsComponent;
import com.go.disney.disneycruise.di.DclCommonsComponentProvider;
import com.go.disney.disneycruise.network.NetworkPreferences;
import com.go.disney.disneycruise.network.ServiceResponseData;
import com.go.disney.disneycruise.onboard.R;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.onboard.data.config.model.ConfigSetting;
import com.go.disney.disneycruise.onboard.data.config.remote.ConfigApiClient;
import com.go.disney.disneycruise.settings.DclSettings;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.go.disney.disneycruise.settings.RemoteGtmKeysRepeatingStore;
import com.go.disney.disneycruise.util.DateUtils;
import com.go.disney.disneycruise.util.VersionUtil;
import com.go.disney.disneycruise.util.encrypt.CryptoSecurityUtilsImpl;
import com.google.common.base.Strings;
import com.google.gson.internal.LinkedTreeMap;
import java.util.Date;
import java.util.HashMap;
import javax.inject.Inject;
import retrofit2.Call;
import retrofit2.Response;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class RemoteConfig {
    public static final String STRING_FORMAT_SHIP_TO_GUEST_USER_NAMES = "settings.shipToGuest.userNames.%s";
    private static RemoteConfig instance;
    private AppMetricsHelper appMetricsHelper;
    private final ConfigApiClient configApiClient;
    private Context context;
    private final DclSettings dclSettings;
    private NetworkPreferences networkPreferences;
    private ParkAppConfiguration parkAppConfiguration;

    public interface OnFetchListener {
        void onFailure();

        void onSuccess();
    }

    @Deprecated
    private RemoteConfig(Context context) {
        DclCommonsComponent dclCommonsComponent = ((DclCommonsComponentProvider) context.getApplicationContext()).getDclCommonsComponent();
        this.networkPreferences = dclCommonsComponent.provideNetworkPreferences();
        this.appMetricsHelper = dclCommonsComponent.provideAppMetricsHelper();
        this.configApiClient = new ConfigApiClient(GtmConfig.getInstance(), dclCommonsComponent.provideRetrofitHelper());
        this.dclSettings = new DclSettings(new CryptoSecurityUtilsImpl().getEncryptedSharedPreferences(context, "dclSettings"), new RemoteGtmKeysRepeatingStore(new CryptoSecurityUtilsImpl().getEncryptedSharedPreferences(context, "RemoteGtmKeysRepeatingStore")));
    }

    @Inject
    public RemoteConfig(ConfigApiClient configApiClient, DclSettings dclSettings, Context context, ParkAppConfiguration parkAppConfiguration, AppMetricsHelper appMetricsHelper, NetworkPreferences networkPreferences) {
        this.configApiClient = configApiClient;
        this.dclSettings = dclSettings;
        this.context = context;
        this.parkAppConfiguration = parkAppConfiguration;
        this.appMetricsHelper = appMetricsHelper;
        this.networkPreferences = networkPreferences;
    }

    @Deprecated
    public static RemoteConfig newInstance(Context context) {
        if (instance == null) {
            instance = new RemoteConfig(context.getApplicationContext());
        }
        return instance;
    }

    @Deprecated
    public static void init(Context context) {
        instance = new RemoteConfig(context.getApplicationContext());
    }

    @Deprecated
    public static RemoteConfig getInstance() {
        RemoteConfig remoteConfig = instance;
        if (remoteConfig != null) {
            return remoteConfig;
        }
        throw new RuntimeException("Did you forget to call init?");
    }

    @Deprecated
    public void fetch(final OnFetchListener listener, Context context, GtmConfig gtmConfig) {
        fetch(listener);
    }

    public void fetch(final OnFetchListener listener) {
        this.configApiClient.getConfig(new MegalodonCallback<LinkedTreeMap<String, String>>() { // from class: com.go.disney.disneycruise.onboard.remote.RemoteConfig.1
            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onResponseSuccess(LinkedTreeMap<String, String> data, boolean fromCache) {
                RemoteConfig.this.dclSettings.putSettings(data);
                listener.onSuccess();
                RemoteConfig.this.newRelicContentConfigApiMissing(data);
            }

            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onResponseError(int errorCode) {
                listener.onFailure();
            }

            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onFailure(Exception e) {
                listener.onFailure();
            }

            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onResponse(Call<LinkedTreeMap<String, String>> call, Response<LinkedTreeMap<String, String>> response) {
                ServiceResponseData serviceResponseData = new ServiceResponseData(null, null, DateUtils.formatLocalDateTime(new Date()), response.headers().get("ETag"), Integer.valueOf(response.code()));
                if (response.isSuccessful()) {
                    RemoteConfig.this.networkPreferences.putConfigSuccessCall(serviceResponseData);
                } else {
                    RemoteConfig.this.networkPreferences.putConfigFailedCall(serviceResponseData);
                }
                super.onResponse(call, response);
            }

            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onFailure(Call<LinkedTreeMap<String, String>> call, Throwable t) {
                RemoteConfig.this.networkPreferences.putConfigFailedCall(new ServiceResponseData(null, null, DateUtils.formatLocalDateTime(new Date()), call.request().headers().get("ETag"), null));
                super.onFailure(call, t);
            }
        });
    }

    private String getSetting(ConfigSetting key) {
        return this.dclSettings.getSetting(key.code, key.defaultValue);
    }

    private void putSetting(ConfigSetting key, String value) {
        this.dclSettings.putSetting(key.code, value);
    }

    public long getHttpRequestConnectionTimeout() {
        return Long.parseLong(getSetting(ConfigSetting.HTTP_REQUEST_CONNECTION_TIMEOUT));
    }

    public long getHttpRequestRetryAttempts() {
        return Long.parseLong(getSetting(ConfigSetting.HTTP_REQUEST_RETRY_ATTEMPTS));
    }

    public long getHttpRequestRetryDelay() {
        return Long.parseLong(getSetting(ConfigSetting.HTTP_REQUEST_RETRY_DELAY));
    }

    public String getTermConditionsEndpointPath() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_TERMS);
    }

    public String getPrivacyLegalEndpointPath() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_PRIVACY);
    }

    public String getContentEndpointPath() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_CONTENT);
    }

    public String getFutureCruiseContentEndpointPath() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_FUTURE_CRUISE_CONTENT);
    }

    public String getAuthenticationEndpointPath() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_AUTHENTICATION);
    }

    public String getSendDeviceTokenEndpointPath() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_DEVICE_TOKEN);
    }

    public String getLogoutEndpointPath() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_LOGOUT);
    }

    public String getMyPlansEndpointPath() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_MYPLANS);
    }

    public String getFolioEndpointPath() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_FOLIO);
    }

    public String getChargingPrivilegesEndpointPath() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_CHARGING_PRIVILEGES);
    }

    public String getChatGuestEndpointPath() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_CHAT_GUEST);
    }

    public String getChatUpdateGuestEndpointPath() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_CHAT_UPDATE_GUEST);
    }

    public String getChatStateroomGuestsEndpointPath() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_CHAT_STATEROOM_GUESTS);
    }

    public String getChatDeactivatePinEndpointPath() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_CHAT_DEACTIVATE_PIN);
    }

    public String getChatRequestPinEndpointPath() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_CHAT_REQUEST_PIN);
    }

    public String getUpdateMessagesStatusEndpointPath() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_CHAT_UPDATE_MESSAGES_STATUS);
    }

    public String getPromoPreferencesEndpointPath() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_PROMO_PREFERENCES);
    }

    public String getHomeScreenEndpointPath() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_HOME_SCREEN);
    }

    public String getGuestServicesContactsInfoEndpointPath() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_GUEST_SERVICES_CONTACT_INFO);
    }

    public String getChatAdminUsername() {
        return getSetting(ConfigSetting.CHAT_ADMIN_USERNAME);
    }

    public long getChatBirthdayDefaultYearsAgo() {
        return Long.parseLong(getSetting(ConfigSetting.CHAT_BIRTHDAY_DEFAULT_YEARS_AGO));
    }

    public long getChatNumberLength() {
        return Long.parseLong(getSetting(ConfigSetting.CHAT_NUMBER_LENGTH));
    }

    public long getChatMinorMaxAge() {
        return Long.parseLong(getSetting(ConfigSetting.CHAT_MINOR_MAX_AGE));
    }

    public long getChatPinLength() {
        return Long.parseLong(getSetting(ConfigSetting.CHAT_PIN_LENGTH));
    }

    public long getChatTimestampThresholdTime() {
        return Long.parseLong(getSetting(ConfigSetting.CHAT_TIMESTAMP_THRESHOLD_TIME));
    }

    public long getOpenfireRetryAttempts() {
        return Long.parseLong(getSetting(ConfigSetting.OPENFIRE_CONNECTION_RETRY_ATTEMPTS));
    }

    public void setOpenfireRetryAttempts(long retryAttempts) {
        putSetting(ConfigSetting.OPENFIRE_CONNECTION_RETRY_ATTEMPTS, Long.toString(retryAttempts));
    }

    public long getOpenfireRetryDelay() {
        return Long.parseLong(getSetting(ConfigSetting.OPENFIRE_CONNECTION_RETRY_DELAY));
    }

    public void setOpenfireRetryDelay(long retryConnectionDelay) {
        putSetting(ConfigSetting.OPENFIRE_CONNECTION_RETRY_DELAY, Long.toString(retryConnectionDelay));
    }

    public boolean isFolioToggleEnabled() {
        return Boolean.parseBoolean(getSetting(ConfigSetting.FOLIO_TOGGLE));
    }

    public boolean isDownloadFolioToggleEnabled() {
        return Boolean.parseBoolean(getSetting(ConfigSetting.DOWNLOAD_FOLIO_TOGGLE)) && !getDownloadFolioMinVersion().isEmpty() && VersionUtil.compareVersion(this.parkAppConfiguration.getAppVersionName(), getDownloadFolioMinVersion()) <= 0;
    }

    public boolean isGlobalEagleToggleEnabled() {
        return Boolean.parseBoolean(getSetting(ConfigSetting.GLOBAL_EAGLE_TOGGLE)) && !getGlobalEagleMinVersion().isEmpty() && VersionUtil.compareVersion(this.parkAppConfiguration.getAppVersionName(), getGlobalEagleMinVersion()) <= 0;
    }

    public String getGlobalEagleMinVersion() {
        return getSetting(ConfigSetting.GLOBAL_EAGLE_TOGGLE_MIN_VERSION);
    }

    public String getDownloadFolioMinVersion() {
        return getSetting(ConfigSetting.DOWNLOAD_FOLIO_MIN_VERSION);
    }

    public boolean isFolioDigitalReceiptsEnabled() {
        return Boolean.parseBoolean(getSetting(ConfigSetting.FOLIO_DIGITAL_RECEIPTS_TOGGLE));
    }

    public boolean isMinorPermissionToggleEnabled() {
        return Boolean.parseBoolean(getSetting(ConfigSetting.MINOR_PERMISSION_TOGGLE));
    }

    public String getMinorPermissionMinVersion() {
        return getSetting(ConfigSetting.MINOR_PERMISSION_MIN_VERSION);
    }

    public boolean isViewPhotoToggleEnabled() {
        return Boolean.parseBoolean(getSetting(ConfigSetting.VIEW_PHOTO_TOGGLE));
    }

    public void setViewPhotoToggleEnabled(boolean enabled) {
        putSetting(ConfigSetting.VIEW_PHOTO_TOGGLE, String.valueOf(enabled));
    }

    public boolean isFutureCruiseToggleEnabled() {
        return Boolean.parseBoolean(getSetting(ConfigSetting.FUTURE_CRUISE_TOGGLE));
    }

    public void setFutureCruiseToggleEnabled(boolean enabled) {
        putSetting(ConfigSetting.FUTURE_CRUISE_TOGGLE, String.valueOf(enabled));
    }

    public boolean isRoomServiceToggleEnabled() {
        return Boolean.parseBoolean(getSetting(ConfigSetting.ROOM_SERVICE_TOGGLE));
    }

    public boolean isCoveCafeToggleEnabled() {
        return Boolean.parseBoolean(getSetting(ConfigSetting.COVE_CAFE_TOGGLE));
    }

    public String getCoveCafeMinVersion() {
        return getSetting(ConfigSetting.COVE_CAFE_MIN_VERSION);
    }

    public boolean isOnboardBookableToggleEnabled() {
        return Boolean.parseBoolean(getSetting(ConfigSetting.ONBOARD_BOOKABLE_TOGGLE));
    }

    public void setOnboardBookableToggleEnabled(boolean enabled) {
        putSetting(ConfigSetting.ONBOARD_BOOKABLE_TOGGLE, String.valueOf(enabled));
    }

    public String getOnboardBookableMinVersion() {
        return getSetting(ConfigSetting.ONBOARD_BOOKABLE_MIN_VERSION);
    }

    public boolean isPromotionalPreferencesEnabled() {
        return Boolean.parseBoolean(getSetting(ConfigSetting.PROMOTIONAL_PREFERENCES_TOGGLE));
    }

    public String getPromotionalPreferencesMinVersion() {
        return getSetting(ConfigSetting.PROMOTIONAL_PREFERENCES_MIN_VERSION);
    }

    public boolean isTransactionalPinEnabled() {
        return Boolean.parseBoolean(getSetting(ConfigSetting.TRANSACTIONAL_PIN));
    }

    public boolean isFutureCruiseLandingPageEnabled() {
        return Boolean.parseBoolean(getSetting(ConfigSetting.FUTURE_CRUISE_LANDING_PAGE_TOGGLE));
    }

    public boolean isFutureCruisePlaceholderEnabled() {
        return Boolean.parseBoolean(getSetting(ConfigSetting.FUTURE_CRUISE_PLACEHOLDER_TOGGLE));
    }

    public boolean isDoNotSellMyInfoEnabled() {
        return Boolean.parseBoolean(getSetting(ConfigSetting.DO_NOT_SELL_MY_INFO_TOGGLE)) && !getDoNotSellMyInfoMinVersion().isEmpty() && VersionUtil.compareVersion(this.parkAppConfiguration.getAppVersionName(), getDoNotSellMyInfoMinVersion()) <= 0;
    }

    public boolean isDoNotSellMyPersonalInformation() {
        return Boolean.parseBoolean(getSetting(ConfigSetting.DO_NOT_SELL_MY_PERSONAL_INFORMATION_ANDROID)) && VersionUtil.compareVersion(this.parkAppConfiguration.getAppVersionName(), getDoNotSellMyPersonalInformationAndroid()) <= 0;
    }

    public String getTransactionalPinMinVersion() {
        return getSetting(ConfigSetting.TRANSACTIONAL_PIN_MIN_VERSION);
    }

    public String getFutureCruiseLandingPageMinVersion() {
        return getSetting(ConfigSetting.FUTURE_CRUISE_LANDING_PAGE_TOGGLE_MIN_VERSION);
    }

    public String getFutureCruisePlaceholderMinVersion() {
        return getSetting(ConfigSetting.FUTURE_CRUISE_PLACEHOLDER_TOGGLE_MIN_VERSION);
    }

    public String getDoNotSellMyInfoMinVersion() {
        return getSetting(ConfigSetting.DO_NOT_SELL_MY_INFO_TOGGLE_MIN_VERSION);
    }

    public String getDoNotSellMyPersonalInformationAndroid() {
        return getSetting(ConfigSetting.DO_NOT_SELL_MY_PERSONAL_INFORMATION_ANDROID_MIN_VERSION);
    }

    public long getFolioRefreshIntervalTime() {
        return Long.parseLong(getSetting(ConfigSetting.FOLIO_REFRESH_INTERVAL_TIME));
    }

    public long getChargingPrivilegesIntervalTime() {
        return Long.parseLong(getSetting(ConfigSetting.CHARGING_PRIVILEGES_INTERVAL_TIME));
    }

    public String getFutureCruisePlanningDeskVenueId() {
        return getSetting(ConfigSetting.FUTURE_CRUISE_PLANNING_DESK_VENUE_ID);
    }

    public String getGuestCapabilitiesEndPointPath() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_GUEST_CAPABILITIES);
    }

    public String getMinorPermissionsEndPointPath() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_MINOR_PERMISSIONS);
    }

    public String getConnectAtSeaVenueId() {
        return getSetting(ConfigSetting.CONNECT_AT_SEA_VENUE_ID);
    }

    public String getFutureCruiseEndpointPath() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_FUTURE_CRUISE);
    }

    public String getFutureCruiseCreatePinEndpointPath() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_FUTURE_CRUISE_CREATE_PIN);
    }

    public String getPinCreateEndPointPath() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_CREATE_PIN);
    }

    public String getAcceptanceEndPointPath() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_GET_ACCEPTANCE_API);
    }

    public String setAcceptanceEndPointPath() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_SET_ACCEPTANCE_API);
    }

    public String getDisneyUnchartedAdventureLearnMoreEndPointPath() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_DISNEY_UNCHARTED_ADVENTURE_LEARN_MORE_API);
    }

    public long getViewPhotoImageRefreshIntervalTime() {
        return Long.parseLong(getSetting(ConfigSetting.VIEW_PHOTO_IMAGE_REFRESH_INTERVAL_TIME));
    }

    public String getPlayAssemblyGetConfigurationEndPointPath() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_PLAY_ASSEMBLY_GET_CONFIGURATION);
    }

    public String getChildrenOnlinePrivacyPolicyUrl() {
        return getSetting(ConfigSetting.CHILDREN_ONLINE_PRIVACY_POLICY_URL);
    }

    public String getDoNotSellMyPersonalInformationUrl() {
        return getSetting(ConfigSetting.DO_NOT_SELL_MY_PERSONAL_INFORMATION_URL);
    }

    public String getYourUSPrivacyRightsUrl() {
        return getSetting(ConfigSetting.YOUR_US_PRIVACY_RIGHTS_URL);
    }

    public String getPrivacyPolicyUrl() {
        return getSetting(ConfigSetting.PRIVACY_POLICY_URL);
    }

    public String getTermsOfUseUrl() {
        return getSetting(ConfigSetting.TERMS_OF_USE_URL);
    }

    public String getViewPhotoSinglePhotoUrl() {
        return getSetting(ConfigSetting.VIEW_PHOTO_SINGLE_PHOTO_URL);
    }

    public String getViewPhotoWebviewUrl() {
        String setting = getSetting(ConfigSetting.VIEW_PHOTO_WEBVIEW_URL);
        return setting != null ? setting : this.context.getString(R.string.view_photo_webview_url);
    }

    public String getRoomServiceWebViewURL() {
        String setting = getSetting(ConfigSetting.ROOM_SERVICE_WEBVIEW_URL);
        return setting != null ? setting : this.context.getString(R.string.room_service_webview_url);
    }

    public String getRoomServiceCardTitle() {
        return getSetting(ConfigSetting.ROOM_SERVICE_CARD_TITLE);
    }

    public String getRoomServiceCardDescription() {
        return getSetting(ConfigSetting.ROOM_SERVICE_CARD_DESCRIPTION);
    }

    public String getRoomServiceCardCTA() {
        return getSetting(ConfigSetting.ROOM_SERVICE_CARD_CTA);
    }

    public String getRoomServiceCardImage() {
        String setting = getSetting(ConfigSetting.ROOM_SERVICE_CARD_IMAGE);
        return setting != null ? setting : this.context.getString(R.string.room_service_card_image);
    }

    public String getRoomServiceTakeoverTitle() {
        return getSetting(ConfigSetting.ROOM_SERVICE_TAKEOVER_TITLE);
    }

    public String getRoomServiceTakeoverDescription() {
        return getSetting(ConfigSetting.ROOM_SERVICE_TAKEOVER_DESCRIPTION);
    }

    public String getRoomServiceTakeoverCTA() {
        return getSetting(ConfigSetting.ROOM_SERVICE_TAKEOVER_CTA);
    }

    public String getRoomServiceTakeoverImage() {
        String setting = getSetting(ConfigSetting.ROOM_SERVICE_TAKEOVER_IMAGE);
        return setting != null ? setting : this.context.getString(R.string.room_service_takeover_image);
    }

    public long getVoyageContentRefreshIntervalTime() {
        return Long.parseLong(getSetting(ConfigSetting.VOYAGE_CONTENT_REFRESH_INTERVAL_TIME));
    }

    public long getVoyageContentRefreshTimeout() {
        return Long.parseLong(getSetting(ConfigSetting.VOYAGE_CONTENT_REFRESH_TIMEOUT));
    }

    public long getNotificationReminderTime() {
        return Long.parseLong(getSetting(ConfigSetting.NOTIFICATION_REMINDER_TIME));
    }

    public long[] getNotificationVibrationPattern() {
        return new long[]{0, Long.parseLong(getSetting(ConfigSetting.NOTIFICATION_VIBRATION_DURATION_TIME))};
    }

    public String getShipToGuestKeys() {
        return getSetting(ConfigSetting.SHIP_TO_GUEST_KEYS);
    }

    public String getShipToGuestSenderName(String senderKey) {
        return this.dclSettings.getSetting(String.format(STRING_FORMAT_SHIP_TO_GUEST_USER_NAMES, senderKey), "");
    }

    public String getConnectAtSeaUrl() {
        String setting = getSetting(ConfigSetting.CONNECT_AT_SEA_URL);
        return setting != null ? setting : this.context.getString(R.string.connect_at_sea_url);
    }

    public boolean isMagicBandToggleEnabledWithMinVersion() {
        return Boolean.parseBoolean(getSetting(ConfigSetting.MAGICBAND_TOGGLE)) && !getMagicBandMinVersion().isEmpty() && VersionUtil.compareVersion(this.parkAppConfiguration.getAppVersionName(), getMagicBandMinVersion()) <= 0;
    }

    public String getMagicBandMinVersion() {
        return getSetting(ConfigSetting.MAGICBAND_MIN_VERSION);
    }

    public String getMagicBandFaqUrl() {
        return getSetting(ConfigSetting.MAGICBAND_FAQ_URL);
    }

    public String getShipMessageStatus() {
        return getSetting(ConfigSetting.SHIP_MESSAGE_STATUS);
    }

    public String getWelcomeMessageTitle() {
        return getSetting(ConfigSetting.WELCOME_MESSAGE_TITLE);
    }

    public String getWelcomeMessageContent() {
        return getSetting(ConfigSetting.WELCOME_MESSAGE_CONTENT);
    }

    public String getConnectAtSeaCtaLabel() {
        return getSetting(ConfigSetting.CONNECT_AT_SEA_CTA_LABEL);
    }

    public String getDebarkationInformationCtaLabel() {
        return getSetting(ConfigSetting.DEBARKATION_INFORMATION_CTA_LABEL);
    }

    public String getDiningScheduleCtaLabel() {
        return getSetting(ConfigSetting.DINING_SCHEDULE_CTA_LABEL);
    }

    public String getMyItineraryCtaLabel() {
        return getSetting(ConfigSetting.MY_ITINERARY_CTA_LABEL);
    }

    public String getFutureCruiseCtaLabel() {
        return getSetting(ConfigSetting.FUTURE_CRUISE_CTA_LABEL);
    }

    public String getShipTipsCtaLabel() {
        return getSetting(ConfigSetting.SHIP_TIPS_CTA_LABEL);
    }

    public String getGlobalEagleCreateAccountEndpointPath() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_GLOBAL_EAGLE_CREATE_ACCOUNT);
    }

    public String getGlobalEagleMacAddressEndpointPath() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_GLOBAL_EAGLE_MAC_ADDRESS);
    }

    public String getGlobalEagleTokenEndpointPath() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_GLOBAL_EAGLE_TOKEN);
    }

    public String getPushNotificationsMinVersion() {
        return getSetting(ConfigSetting.PUSH_NOTIFICATIONS_MIN_VERSION);
    }

    public boolean arePushNotificationsEnabled() {
        return Boolean.parseBoolean(getSetting(ConfigSetting.PUSH_NOTIFICATIONS_TOGGLE));
    }

    public boolean isVirtualQueueEnabled() {
        return Boolean.parseBoolean(getSetting(ConfigSetting.VIRTUAL_QUEUE_TOGGLE));
    }

    public String getVirtualQueueMinVersion() {
        return getSetting(ConfigSetting.VIRTUAL_QUEUE_MIN_VERSION);
    }

    public String getFolioDigitalReceiptsMinVersion() {
        return getSetting(ConfigSetting.FOLIO_DIGITAL_RECEIPTS_MIN_VERSION);
    }

    public String getBookPlaceholderEndpointPath() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_BOOK_PLACEHOLDER);
    }

    public String getRemoteFavoritesEndPointPath() {
        return getSetting(ConfigSetting.ENDPOINT_REMOTE_UPDATE_FAVORITES);
    }

    public String getVirtualGuestServicesChatMinVersion() {
        return getSetting(ConfigSetting.VIRTUAL_GUEST_SERVICES_CHAT_MIN_VERSION);
    }

    public boolean isVirtualGuestServicesChatEnabled() {
        return Boolean.parseBoolean(getSetting(ConfigSetting.VIRTUAL_GUEST_SERVICES_CHAT_TOGGLE));
    }

    public String getVirtualQueueStateEndpoint() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_VIRTUAL_QUEUE_STATES);
    }

    public String getFolioOrderEndpoint() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_FOLIO_RETRIEVE_ORDERS);
    }

    public String getFolioOrderGratuitiesEndpoint() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_FOLIO_ORDER_GRATUITIES);
    }

    public String getDeepLinkAppointmentsHub() {
        String setting = getSetting(ConfigSetting.DEEP_LINK_APPOINTMENTS_HUB);
        return setting != null ? setting : this.context.getString(R.string.settings_deepLink_appointmentsHub);
    }

    public String getDeepLinkGuestServicesContactsScreen() {
        return getSetting(ConfigSetting.DEEP_LINK_GUEST_SERVICES_CONTACTS_SCREEN);
    }

    public String getWinePackageUrl() {
        String setting = getSetting(ConfigSetting.SETTINGS_WINE_PACKAGE_URL);
        return setting != null ? setting : this.context.getString(R.string.settings_wine_package_url);
    }

    public String getRotationalDiningLearnMore() {
        return getSetting(ConfigSetting.ENDPOINT_ROTATIONAL_DINING_LEARN_MORE);
    }

    public String getMusterDrillStationEndpointPath() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_MUSTER_DRILL_STATION);
    }

    public String getGuestFolioDownloadEndpointPath() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_GUEST_FOLIO_DOWNLOAD);
    }

    public String getMusterAssemblyDrillEndpointPath() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_MUSTER_ASSEMBLY_DRILL);
    }

    public String getMusterAssemblyCheckInEndpointPath() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_MUSTER_ASSEMBLY_CHECK_IN);
    }

    public String getMagicBandGuideEndpointPath() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_MAGIC_BAND_GUIDE);
    }

    public String getMagicBandManageDetailsEndpointPath() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_MAGIC_MANAGE_DETAILS);
    }

    public String getMagicBandFirmwareUpdateEndpointPath() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_MAGIC_BAND_FIRMWARE);
    }

    public String getAssemblyAssetsRecognitionModelPath() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_ASSEMBLY_ASSETS_RECOGNITION_MODEL);
    }

    public String getMusterDrillMinVersion() {
        return getSetting(ConfigSetting.MUSTER_DRILL_MIN_VERSION);
    }

    public boolean isMusterDrillEnabled() {
        return Boolean.parseBoolean(getSetting(ConfigSetting.MUSTER_DRILL_TOGGLE));
    }

    public String getAssemblyDownloadModelMinVersion() {
        return getSetting(ConfigSetting.ASSEMBLY_DOWNLOAD_MODEL_MIN_VERSION);
    }

    public boolean isAssemblyDownloadModelEnabled() {
        return Boolean.parseBoolean(getSetting(ConfigSetting.ASSEMBLY_DOWNLOAD_MODEL_TOGGLE));
    }

    public String getMoreScreenContentEndpoint() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_MORE_SCREEN);
    }

    public boolean isPaymentMethodEnabled() {
        return Boolean.parseBoolean(getSetting(ConfigSetting.PAYMENT_METHOD_TOGGLE));
    }

    public String getPaymentMethodMinVersion() {
        return getSetting(ConfigSetting.PAYMENT_METHOD_MIN_VERSION);
    }

    public String getPaymentMethodEndpoint() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_PAYMENT_METHOD);
    }

    public boolean isMoreAlertIconEnabled() {
        return Boolean.parseBoolean(getSetting(ConfigSetting.MORE_ALERT_ICON_TOGGLE));
    }

    public String getMoreAlertIconMinVersion() {
        return getSetting(ConfigSetting.MORE_ALERT_ICON_MIN_VERSION);
    }

    public boolean isDisneyUnchartedAdventuresEnabled() {
        return Boolean.parseBoolean(getSetting(ConfigSetting.DISNEY_UNCHARTED_ADVENTURES_TOGGLE));
    }

    public String getDisneyUnchartedAdventuresMinVersion() {
        return getSetting(ConfigSetting.DISNEY_UNCHARTED_ADVENTURES_TOGGLE_MIN_VERSION);
    }

    public boolean isShipTimeDisplayEnabled() {
        return isShipTimeDisplay() && !getShipTimeDisplayMinVersion().isEmpty() && VersionUtil.compareVersion(this.parkAppConfiguration.getAppVersionName(), getShipTimeDisplayMinVersion()) <= 0;
    }

    public boolean isShipTimeDisplay() {
        return Boolean.parseBoolean(getSetting(ConfigSetting.SHIP_TIME_DISPLAY_TOGGLE));
    }

    public String getShipTimeDisplayMinVersion() {
        return getSetting(ConfigSetting.SHIP_TIME_DISPLAY_TOGGLE_MIN_VERSION);
    }

    public boolean isShipTimeV2Enabled() {
        return isShipTimeV2() && !getShipTimeV2MinVersion().isEmpty() && VersionUtil.compareVersion(this.parkAppConfiguration.getAppVersionName(), getShipTimeV2MinVersion()) <= 0;
    }

    public boolean isShipTimeV2() {
        return Boolean.parseBoolean(getSetting(ConfigSetting.SHIP_TIME_V2_TOGGLE));
    }

    public String getShipTimeV2MinVersion() {
        return getSetting(ConfigSetting.SHIP_TIME_V2_TOGGLE_MIN_VERSION);
    }

    public boolean isChatServerTimeEnabled() {
        return isChatServerTime() && !getChatServerTimeMinVersion().isEmpty() && VersionUtil.compareVersion(this.parkAppConfiguration.getAppVersionName(), getChatServerTimeMinVersion()) <= 0;
    }

    public boolean isChatServerTime() {
        return Boolean.parseBoolean(getSetting(ConfigSetting.CHAT_SERVER_TIME_TOGGLE));
    }

    public String getChatServerTimeMinVersion() {
        return getSetting(ConfigSetting.CHAT_SERVER_TIME_TOGGLE_MIN_VERSION);
    }

    public String getAuthenticationBaseUrl() {
        return getSetting(ConfigSetting.AUTHENTICATION_BASE_URL);
    }

    public String getFavoriteBaseUrl() {
        return getSetting(ConfigSetting.FAVORITE_BASE_URL);
    }

    public String getGuestBaseUrl() {
        return getSetting(ConfigSetting.GUEST_BASE_URL);
    }

    public String getMegalodonV1BaseUrl() {
        return getSetting(ConfigSetting.MEGALODON_V1_BASE_URL);
    }

    public String getShipboardSvcBaseUrl() {
        return getSetting(ConfigSetting.SHIPBOARD_SVC_BASE_URL);
    }

    public String getAssemblyServiceBaseUrl() {
        return getSetting(ConfigSetting.ASSEMBLY_SERVICE_BASE_URL);
    }

    public String getAssemblyDashboardEndpoint() {
        return getSetting(ConfigSetting.ASSEMBLY_DASHBOARD_ENDPOINT);
    }

    public String getPlayAssemblyServiceBaseUrl() {
        return getSetting(ConfigSetting.PLAY_ASSEMBLY_SERVICE_BASE_URL);
    }

    public String getGenericSDUIEndpoint() {
        return getSetting(ConfigSetting.ENDPOINT_GENERIC_SDUI);
    }

    public String getMobileStreamingUrl() {
        String setting = getSetting(ConfigSetting.MOBILE_STREAMING_BASE_URL);
        return setting != null ? setting : this.context.getString(R.string.settings_mobile_streaming_url);
    }

    public String getDclLanding() {
        String setting = getSetting(ConfigSetting.DCL_LANDING_URL);
        return setting != null ? setting : this.context.getString(R.string.settings_dcl_landing_url);
    }

    public Boolean getContextualDashboardFlag() {
        return Boolean.valueOf(Boolean.parseBoolean(getSetting(ConfigSetting.DCL_CONTEXTUAL_DASHBOARD_FLAG)));
    }

    public String getContextualDashboardMinVersion() {
        return getSetting(ConfigSetting.DCL_CONTEXTUAL_DASHBOARD_MIN_VERSION);
    }

    public boolean isMagicBleEnabled() {
        return getDclEnableMagicBle().booleanValue() && !getDclEnableMagicBleMinVersion().isEmpty() && VersionUtil.compareVersion(this.parkAppConfiguration.getAppVersionName(), getDclEnableMagicBleMinVersion()) <= 0;
    }

    public Boolean getDclEnableMagicBle() {
        return Boolean.valueOf(Boolean.parseBoolean(getSetting(ConfigSetting.DCL_ENABLE_MAGIC_BLE)));
    }

    public String getDclEnableMagicBleMinVersion() {
        return getSetting(ConfigSetting.DCL_ENABLE_MAGIC_BLE_MIN_VERSION);
    }

    public String getDclEnableMagicBleLaunchCount() {
        return getSetting(ConfigSetting.DCL_ENABLE_MAGIC_BLE_LAUNCH_COUNT);
    }

    public String getDclActualLaunchCount() {
        return getSetting(ConfigSetting.DCL_ACTUAL_LAUNCH_COUNT);
    }

    public void setDclActualLaunchCount() {
        putSetting(ConfigSetting.DCL_ACTUAL_LAUNCH_COUNT, String.valueOf(Integer.valueOf(getDclActualLaunchCount()).intValue() + 1));
    }

    public void setDclActualLaunchCountToOneBelowValid() {
        putSetting(ConfigSetting.DCL_ACTUAL_LAUNCH_COUNT, String.valueOf(Integer.valueOf(getDclEnableMagicBleLaunchCount()).intValue() - 1));
    }

    public void setDclActualLaunchCountToZero() {
        putSetting(ConfigSetting.DCL_ACTUAL_LAUNCH_COUNT, "0");
    }

    public String getDclAssemblyServiceMagicBle() {
        return getSetting(ConfigSetting.DCL_ASSEMBLY_SERVICE_MAGIC_BLE);
    }

    public String getMagicBleVmtmUrl() {
        return getSetting(ConfigSetting.DCL_MBLE_VMTM_URL);
    }

    public long getDclMbleRetryDelayTime() {
        return Long.parseLong(getSetting(ConfigSetting.DCL_MBLE_RETRY_DELAYTIME));
    }

    public int getDclMbleRetryMaxAmount() {
        return Integer.parseInt(getSetting(ConfigSetting.DCL_MBLE_RETRY_MAXAMOUNT));
    }

    public boolean getMbleDidCallTurnOnByCTA() {
        return Boolean.parseBoolean(getSetting(ConfigSetting.DCL_MBLE_DID_CALL_TURN_ON_BY_CTA));
    }

    public void setMbleDidCallTurnOnByCTA(Boolean didCallTurnOnByCTA) {
        putSetting(ConfigSetting.DCL_MBLE_DID_CALL_TURN_ON_BY_CTA, String.valueOf(didCallTurnOnByCTA));
    }

    public boolean isFinderSearchEnabled() {
        return getDclEnableFinderSearch().booleanValue() && !getDclEnableFinderSearchMinVersion().isEmpty() && VersionUtil.compareVersion(this.parkAppConfiguration.getAppVersionName(), getDclEnableFinderSearchMinVersion()) <= 0;
    }

    public Boolean getDclEnableFinderSearch() {
        return Boolean.valueOf(Boolean.parseBoolean(getSetting(ConfigSetting.DCL_ENABLE_SEARCH)));
    }

    public String getDclEnableFinderSearchMinVersion() {
        return getSetting(ConfigSetting.DCL_ENABLE_SEARCH_MIN_VERSION);
    }

    public String getSearchLandingUrl() {
        String setting = getSetting(ConfigSetting.DCL_SEARCH_LANDING_URL);
        return setting != null ? setting : this.context.getString(R.string.settings_search_landing_url);
    }

    public String getSearchResultsUrl() {
        String setting = getSetting(ConfigSetting.DCL_SEARCH_RESULTS_URL);
        return setting != null ? setting : this.context.getString(R.string.settings_search_results_url);
    }

    public String getUrlCcaiToken() {
        return getSetting(ConfigSetting.DCL_VGA_AUTHENTICATION_TOKEN_URL);
    }

    public String getDCLMenuKey() {
        return getSetting(ConfigSetting.DCL_VGA_MENU_KEY);
    }

    public Boolean getCCAIUseGenAIToggle() {
        return Boolean.valueOf(Boolean.parseBoolean(getSetting(ConfigSetting.CCAI_USE_GENAI_TOGGLE)));
    }

    public String getCCAIUseGenAIMinVersion() {
        return getSetting(ConfigSetting.CCAI_USE_GENAI_MIN_VERSION);
    }

    public boolean isCCAIUseGenAIEnabled() {
        return getCCAIUseGenAIToggle().booleanValue() && VersionUtil.compareVersion(this.parkAppConfiguration.getAppVersionName(), getCCAIUseGenAIMinVersion()) <= 0;
    }

    public String getPathXControlRegisterDevice() {
        return getSetting(ConfigSetting.ENDPOINT_PATH_REGISTER_DEVICE_IP);
    }

    public Boolean getShipSpecificWiFiToggle() {
        return Boolean.valueOf(Boolean.parseBoolean(getSetting(ConfigSetting.SHIP_SPECIFIC_WIFI_TOGGLE)));
    }

    public String getShipSpecificWiFiMinVersion() {
        return getSetting(ConfigSetting.SHIP_SPECIFIC_WIFI_MIN_VERSION);
    }

    public boolean isShipSpecificWiFiEnabled() {
        boolean z = getShipSpecificWiFiToggle().booleanValue() && !getShipSpecificWiFiMinVersion().isEmpty() && VersionUtil.compareVersion(this.parkAppConfiguration.getAppVersionName(), getShipSpecificWiFiMinVersion()) <= 0;
        this.networkPreferences.putIsShipSpecificWiFiEnabled(z);
        return z;
    }

    public int getDefaultDeckPlanNumber() {
        return Integer.parseInt(getSetting(ConfigSetting.DECK_PLAN_DEFAULT_DECK));
    }

    public String getPhotoPassMediaDownloadBaseUrl() {
        return getSetting(ConfigSetting.PHOTO_PASS_MEDIA_DOWNLOAD_BASE_URL);
    }

    public String getPhotoPassMediaDownloadPath() {
        return getSetting(ConfigSetting.PHOTO_PASS_MEDIA_DOWNLOAD_PATH);
    }

    public String getPhotopassMediaDownloadGalleryUrl() {
        return getSetting(ConfigSetting.PHOTO_PASS_MEDIA_DOWNLOAD_GALLERY_URL);
    }

    public int getPhotoPassMediaParallelDownloads() {
        return Integer.parseInt(getSetting(ConfigSetting.PHOTO_PASS_MEDIA_DOWNLOAD_PARALLEL_DOWNLOADS));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void newRelicContentConfigApiMissing(LinkedTreeMap<String, String> data) {
        ConfigSetting configSetting = ConfigSetting.DEEP_LINK_GUEST_SERVICES_CONTACTS_SCREEN;
        String str = (String) data.get(configSetting.code);
        ConfigSetting configSetting2 = ConfigSetting.DEEP_LINK_APPOINTMENTS_HUB;
        String str2 = (String) data.get(configSetting2.code);
        StringBuilder sb = new StringBuilder();
        if (Strings.isNullOrEmpty(str)) {
            sb.append(configSetting.code);
        }
        if (Strings.isNullOrEmpty(str2)) {
            if (sb.length() != 0) {
                sb.append(", ");
            }
            sb.append(configSetting2.code);
        }
        if (sb.toString().length() > 0) {
            HashMap map = new HashMap();
            map.put("errorInfo", sb.toString());
            this.appMetricsHelper.recordCustomEvent(OnBoardMetricsAnalyticsConstants.CONTENT_CONFIG_EVENT, "missing.required.parameters", map);
        }
    }
}
