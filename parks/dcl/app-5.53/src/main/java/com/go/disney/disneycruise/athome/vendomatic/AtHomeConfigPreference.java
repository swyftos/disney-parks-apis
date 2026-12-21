package com.go.disney.disneycruise.athome.vendomatic;

import android.content.SharedPreferences;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.disney.wdpro.dlog.DLog;
import com.go.disney.disneycruise.athome.profile.settings.Settings;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.ShipCode;
import com.go.disney.disneycruise.util.StringUtils;
import com.go.disney.disneycruise.util.VersionUtil;
import com.google.common.base.Strings;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
public class AtHomeConfigPreference {
    public static final String DEFAULT_STRINGS = "DefaultStrings";
    public static final String DEFAULT_VALUES = "DefaultValues";
    private static final String KEY_AUTHENTICATED_ONE_TRUST_INIT_FAILED = "authenticated_one_trust_init_failed";
    private static final String KEY_CONSENT_SNAPSHOT = "ewcs_consent_snapshot";
    private static final String KEY_OT_COUNTRY_CODE = "key_ot_country_code";
    private static final String KEY_PENDING_CONSENT_CHANGES = "ewcs_pending_consent_changes";
    private static final String KEY_PENDING_SYNC = "ewcs_pending_sync";
    private static final String KEY_PENDING_TOKEN_REFRESH = "ewcs_pending_token_refresh";
    private static final String KEY_SYNCED_TOKEN_FINGERPRINT = "ewcs_synced_token_fingerprint";
    public static final String PREFS_KEY_ATHOME_CONFIG = "athomeConfig";
    private Map<String, String> defaultValueSet = new HashMap();
    private Map<String, InputStream> mapDefaultValues;
    private ParkAppConfiguration parkAppConfiguration;
    private SharedPreferences preferences;
    private Settings settings;

    public AtHomeConfigPreference(SharedPreferences preferences, ParkAppConfiguration parkAppConfiguration, Settings settings, Map<String, InputStream> mapDefaultValues) {
        this.preferences = preferences;
        this.parkAppConfiguration = parkAppConfiguration;
        this.settings = settings;
        this.mapDefaultValues = mapDefaultValues;
        loadDefaultValues();
        loadDefaultErrorStrings();
    }

    private void loadDefaultValues() {
        try {
            JSONObject defaultSet = getDefaultSet(this.mapDefaultValues.get(DEFAULT_VALUES));
            if (defaultSet == null || defaultSet.isNull("values")) {
                return;
            }
            JSONObject jSONObject = defaultSet.getJSONObject("values");
            this.defaultValueSet.put(ConfigValueConstants.AUTHZ_SERVICE_URL, jSONObject.getString(ConfigValueConstants.AUTHZ_SERVICE_URL));
            this.defaultValueSet.put(ConfigValueConstants.BASE_DISNEY_CRUISE_URL, jSONObject.getString(ConfigValueConstants.BASE_DISNEY_CRUISE_URL));
            this.defaultValueSet.put(ConfigValueConstants.SERVICE_BASE_URL, jSONObject.getString(ConfigValueConstants.SERVICE_BASE_URL));
            this.defaultValueSet.put(ConfigValueConstants.BASE_DCLM_RES_SVC_V2_URL, jSONObject.getString(ConfigValueConstants.BASE_DCLM_RES_SVC_V2_URL));
            this.defaultValueSet.put(ConfigValueConstants.BASE_DCLM_RES_SVC_CONTENT_URL, jSONObject.getString(ConfigValueConstants.BASE_DCLM_RES_SVC_CONTENT_URL));
            this.defaultValueSet.put(ConfigValueConstants.TERMS_AND_CONDITIONS_LAST_UPDATED_TOGGLE, String.valueOf(jSONObject.getBoolean(ConfigValueConstants.TERMS_AND_CONDITIONS_LAST_UPDATED_TOGGLE)));
            this.defaultValueSet.put(ConfigValueConstants.TERMS_AND_CONDITIONS_MIN_VERSION, jSONObject.getString(ConfigValueConstants.TERMS_AND_CONDITIONS_MIN_VERSION));
            this.defaultValueSet.put(ConfigValueConstants.TERMS_AND_CONDITIONS_LAST_UPDATED_DATE, jSONObject.getString(ConfigValueConstants.TERMS_AND_CONDITIONS_LAST_UPDATED_DATE));
            this.defaultValueSet.put(ConfigValueConstants.ONBOARD_GIFT_TOGGLE, String.valueOf(jSONObject.getBoolean(ConfigValueConstants.ONBOARD_GIFT_TOGGLE)));
            this.defaultValueSet.put(ConfigValueConstants.ONBOARD_GIFT_MIN_VERSION, jSONObject.getString(ConfigValueConstants.ONBOARD_GIFT_MIN_VERSION));
            this.defaultValueSet.put(ConfigValueConstants.DO_NOT_SELL_MY_INFO_TOGGLE, String.valueOf(jSONObject.getBoolean(ConfigValueConstants.DO_NOT_SELL_MY_INFO_TOGGLE)));
            this.defaultValueSet.put(ConfigValueConstants.DO_NOT_SELL_MY_INFO_MIN_VERSION, jSONObject.getString(ConfigValueConstants.DO_NOT_SELL_MY_INFO_MIN_VERSION));
            this.defaultValueSet.put(ConfigValueConstants.DISNEY_PLUS_TOGGLE, String.valueOf(jSONObject.getBoolean(ConfigValueConstants.DISNEY_PLUS_TOGGLE)));
            this.defaultValueSet.put(ConfigValueConstants.DISNEY_PLUS_MIN_VERSION, jSONObject.getString(ConfigValueConstants.DISNEY_PLUS_MIN_VERSION));
            this.defaultValueSet.put(ConfigValueConstants.DISNEY_PLUS_IMAGE_URL, jSONObject.getString(ConfigValueConstants.DISNEY_PLUS_IMAGE_URL));
            this.defaultValueSet.put(ConfigValueConstants.LANGUAGE_CODE, jSONObject.getString(ConfigValueConstants.LANGUAGE_CODE));
            this.defaultValueSet.put(ConfigValueConstants.PUBLIC_TOKEN_END_POINT, jSONObject.getString(ConfigValueConstants.PUBLIC_TOKEN_END_POINT));
            this.defaultValueSet.put(ConfigValueConstants.AUTHZ_CLIENT_ID_IOS, jSONObject.getString(ConfigValueConstants.AUTHZ_CLIENT_ID_IOS));
            this.defaultValueSet.put(ConfigValueConstants.AFFILIATE_ID, jSONObject.getString(ConfigValueConstants.AFFILIATE_ID));
            this.defaultValueSet.put(ConfigValueConstants.AUTHZ_CLIENT_ID, jSONObject.getString(ConfigValueConstants.AUTHZ_CLIENT_ID));
            this.defaultValueSet.put("swidId", jSONObject.getString("swidId"));
            this.defaultValueSet.put(ConfigValueConstants.IS_IN_LOW_TRUST_MODE, String.valueOf(jSONObject.getBoolean(ConfigValueConstants.IS_IN_LOW_TRUST_MODE)));
            this.defaultValueSet.put(ConfigValueConstants.NEXT_CRUISE_START_DATE, jSONObject.getString(ConfigValueConstants.NEXT_CRUISE_START_DATE));
            this.defaultValueSet.put(ConfigValueConstants.NEXT_CRUISE_END_DATE, jSONObject.getString(ConfigValueConstants.NEXT_CRUISE_END_DATE));
            this.defaultValueSet.put(ConfigValueConstants.VIDEO_MESSAGING_PREF_CENTER_TOGGLE, String.valueOf(jSONObject.getBoolean(ConfigValueConstants.VIDEO_MESSAGING_PREF_CENTER_TOGGLE)));
            this.defaultValueSet.put(ConfigValueConstants.VIDEO_MESSAGING_PREF_CENTER_MIN_VERSION, jSONObject.getString(ConfigValueConstants.VIDEO_MESSAGING_PREF_CENTER_MIN_VERSION));
            this.defaultValueSet.put(ConfigValueConstants.OLCI_ENABLED_TOGGLE, String.valueOf(jSONObject.getBoolean(ConfigValueConstants.OLCI_ENABLED_TOGGLE)));
            this.defaultValueSet.put(ConfigValueConstants.OLCI_UK_ENABLED_TOGGLE, String.valueOf(jSONObject.getBoolean(ConfigValueConstants.OLCI_UK_ENABLED_TOGGLE)));
            this.defaultValueSet.put(ConfigValueConstants.OLCI_ENABLED_MIN_VERSION, jSONObject.getString(ConfigValueConstants.OLCI_ENABLED_MIN_VERSION));
            this.defaultValueSet.put(ConfigValueConstants.FEATURE_OCI_TOGGLE, String.valueOf(jSONObject.getBoolean(ConfigValueConstants.FEATURE_OCI_TOGGLE)));
            this.defaultValueSet.put(ConfigValueConstants.FEATURE_OCI_MIN_VERSION, jSONObject.getString(ConfigValueConstants.FEATURE_OCI_MIN_VERSION));
            this.defaultValueSet.put(ConfigValueConstants.OCI_URL, jSONObject.getString(ConfigValueConstants.OCI_URL));
            this.defaultValueSet.put(ConfigValueConstants.OCI_TOKEN_URL, jSONObject.getString(ConfigValueConstants.OCI_TOKEN_URL));
            this.defaultValueSet.put(ConfigValueConstants.DASHBOARD_HEALTH_CARD_TOGGLE, String.valueOf(jSONObject.getBoolean(ConfigValueConstants.DASHBOARD_HEALTH_CARD_TOGGLE)));
            this.defaultValueSet.put(ConfigValueConstants.DASHBOARD_HEALTH_CARD_MIN_VERSION, jSONObject.getString(ConfigValueConstants.DASHBOARD_HEALTH_CARD_MIN_VERSION));
            this.defaultValueSet.put(ConfigValueConstants.DASHBOARD_KNOW_BEFORE_YOU_GO_CARD_TOGGLE, String.valueOf(jSONObject.getBoolean(ConfigValueConstants.DASHBOARD_KNOW_BEFORE_YOU_GO_CARD_TOGGLE)));
            this.defaultValueSet.put(ConfigValueConstants.DASHBOARD_KNOW_BEFORE_YOU_GO_CARD_MIN_VERSION, jSONObject.getString(ConfigValueConstants.DASHBOARD_KNOW_BEFORE_YOU_GO_CARD_MIN_VERSION));
            this.defaultValueSet.put(ConfigValueConstants.BASE_OLCI_URL, jSONObject.getString(ConfigValueConstants.BASE_OLCI_URL));
            this.defaultValueSet.put(ConfigValueConstants.BASE_OLCI_CLIENT_TOKEN_URL, jSONObject.getString(ConfigValueConstants.BASE_OLCI_CLIENT_TOKEN_URL));
            this.defaultValueSet.put(ConfigValueConstants.DASH_KBYS_URL, jSONObject.getString(ConfigValueConstants.DASH_KBYS_URL));
            this.defaultValueSet.put(ConfigValueConstants.DASH_HEALTH_FORM_URL, jSONObject.getString(ConfigValueConstants.DASH_HEALTH_FORM_URL));
            this.defaultValueSet.put(ConfigValueConstants.DASH_HEALTH_FORM_URL_WISH, jSONObject.getString(ConfigValueConstants.DASH_HEALTH_FORM_URL_WISH));
            this.defaultValueSet.put(ConfigValueConstants.DASH_HEALTH_FORM_URL_TREASURE, jSONObject.getString(ConfigValueConstants.DASH_HEALTH_FORM_URL_TREASURE));
            this.defaultValueSet.put(ConfigValueConstants.DASH_HEALTH_FORM_URL_MAGIC, jSONObject.getString(ConfigValueConstants.DASH_HEALTH_FORM_URL_MAGIC));
            this.defaultValueSet.put(ConfigValueConstants.DASH_HEALTH_FORM_URL_WONDER, jSONObject.getString(ConfigValueConstants.DASH_HEALTH_FORM_URL_WONDER));
            this.defaultValueSet.put(ConfigValueConstants.DASH_HEALTH_FORM_URL_DREAM, jSONObject.getString(ConfigValueConstants.DASH_HEALTH_FORM_URL_DREAM));
            this.defaultValueSet.put(ConfigValueConstants.DASH_HEALTH_FORM_URL_FANTASY, jSONObject.getString(ConfigValueConstants.DASH_HEALTH_FORM_URL_FANTASY));
            this.defaultValueSet.put(ConfigValueConstants.DASH_HEALTH_FORM_URL_DESTINY, jSONObject.getString(ConfigValueConstants.DASH_HEALTH_FORM_URL_DESTINY));
            this.defaultValueSet.put(ConfigValueConstants.DASH_HEALTH_FORM_URL_ADVENTURE, jSONObject.getString(ConfigValueConstants.DASH_HEALTH_FORM_URL_ADVENTURE));
            this.defaultValueSet.put(ConfigValueConstants.FEATURE_AT_HOME_EXPLORE_ANDROID, String.valueOf(jSONObject.getBoolean(ConfigValueConstants.FEATURE_AT_HOME_EXPLORE_ANDROID)));
            this.defaultValueSet.put(ConfigValueConstants.FEATURE_AT_HOME_EXPLORE_MIN_VERSION_ANDROID, jSONObject.getString(ConfigValueConstants.FEATURE_AT_HOME_EXPLORE_MIN_VERSION_ANDROID));
            this.defaultValueSet.put(ConfigValueConstants.FEATURE_AT_HOME_ONBOARD_TRANSITION, String.valueOf(jSONObject.getBoolean(ConfigValueConstants.FEATURE_AT_HOME_ONBOARD_TRANSITION)));
            this.defaultValueSet.put(ConfigValueConstants.FEATURE_AT_HOME_ONBOARD_TRANSITION_MIN_VERSION, jSONObject.getString(ConfigValueConstants.FEATURE_AT_HOME_ONBOARD_TRANSITION_MIN_VERSION));
            this.defaultValueSet.put(ConfigValueConstants.FLUTTER_SUPPORT_ENABLED_TOGGLE, String.valueOf(jSONObject.getBoolean(ConfigValueConstants.FLUTTER_SUPPORT_ENABLED_TOGGLE)));
            this.defaultValueSet.put(ConfigValueConstants.FEATURE_DINING_WAITLIST, String.valueOf(jSONObject.getBoolean(ConfigValueConstants.FEATURE_DINING_WAITLIST)));
            this.defaultValueSet.put(ConfigValueConstants.FEATURE_DINING_WAITLIST_MIN_VERSION, jSONObject.getString(ConfigValueConstants.FEATURE_DINING_WAITLIST_MIN_VERSION));
            this.defaultValueSet.put(ConfigValueConstants.FEATURE_MAGIC_BAND, String.valueOf(jSONObject.getBoolean(ConfigValueConstants.FEATURE_MAGIC_BAND)));
            this.defaultValueSet.put(ConfigValueConstants.FEATURE_MAGIC_BAND_MIN_VERSION, jSONObject.getString(ConfigValueConstants.FEATURE_MAGIC_BAND_MIN_VERSION));
            this.defaultValueSet.put(ConfigValueConstants.FEATURE_MAGIC_BAND_FAQ_URL, jSONObject.getString(ConfigValueConstants.FEATURE_MAGIC_BAND_FAQ_URL));
            this.defaultValueSet.put(ConfigValueConstants.FEATURE_MAGIC_BAND_GUIDE_URL, jSONObject.getString(ConfigValueConstants.FEATURE_MAGIC_BAND_GUIDE_URL));
            this.defaultValueSet.put(ConfigValueConstants.MAGIC_BAND_DEEPLINK_MDX_URL, jSONObject.getString(ConfigValueConstants.MAGIC_BAND_DEEPLINK_MDX_URL));
            this.defaultValueSet.put(ConfigValueConstants.FEATURE_PRE_PAID_GRATUITIES, String.valueOf(jSONObject.getBoolean(ConfigValueConstants.FEATURE_PRE_PAID_GRATUITIES)));
            this.defaultValueSet.put(ConfigValueConstants.FEATURE_PRE_PAID_GRATUITIES_MIN_VERSION, jSONObject.getString(ConfigValueConstants.FEATURE_PRE_PAID_GRATUITIES_MIN_VERSION));
            this.defaultValueSet.put(ConfigValueConstants.DINING_WAITLIST_HYBRID_URL, jSONObject.getString(ConfigValueConstants.DINING_WAITLIST_HYBRID_URL));
            this.defaultValueSet.put(ConfigValueConstants.PRE_PAID_GRATUITIES_HYBRID_URL, jSONObject.getString(ConfigValueConstants.PRE_PAID_GRATUITIES_HYBRID_URL));
            this.defaultValueSet.put(ConfigValueConstants.SPECIAL_REQUEST_HYBRID_URL, jSONObject.getString(ConfigValueConstants.SPECIAL_REQUEST_HYBRID_URL));
            this.defaultValueSet.put(ConfigValueConstants.FEATURE_CHILDREN_ONLINE_PRIVACY_POLICY_URL, jSONObject.getString(ConfigValueConstants.FEATURE_CHILDREN_ONLINE_PRIVACY_POLICY_URL));
            this.defaultValueSet.put(ConfigValueConstants.FEATURE_DO_NOT_SELL_MY_PERSONAL_INFORMATION_URL, jSONObject.getString(ConfigValueConstants.FEATURE_DO_NOT_SELL_MY_PERSONAL_INFORMATION_URL));
            this.defaultValueSet.put(ConfigValueConstants.FEATURE_YOUR_CALIFORNIA_PRIVACY_RIGHT_URL, jSONObject.getString(ConfigValueConstants.FEATURE_YOUR_CALIFORNIA_PRIVACY_RIGHT_URL));
            this.defaultValueSet.put(ConfigValueConstants.FEATURE_PRIVACY_POLICY_URL, jSONObject.getString(ConfigValueConstants.FEATURE_PRIVACY_POLICY_URL));
            this.defaultValueSet.put(ConfigValueConstants.FEATURE_TERMS_OF_USE_URL, jSONObject.getString(ConfigValueConstants.FEATURE_TERMS_OF_USE_URL));
            this.defaultValueSet.put(ConfigValueConstants.FEATURE_YOUR_US_PRIVACY_RIGHTS_URL, jSONObject.getString(ConfigValueConstants.FEATURE_YOUR_US_PRIVACY_RIGHTS_URL));
            this.defaultValueSet.put(ConfigValueConstants.FEATURE_DO_NOT_SELL_OR_SHARE_MY_PERSONAL_INFORMATION_ANDROID, String.valueOf(jSONObject.getBoolean(ConfigValueConstants.FEATURE_DO_NOT_SELL_OR_SHARE_MY_PERSONAL_INFORMATION_ANDROID)));
            this.defaultValueSet.put(ConfigValueConstants.FEATURE_DO_NOT_SELL_OR_SHARE_MY_PERSONAL_INFORMATION_MIN_VERSION_ANDROID, jSONObject.getString(ConfigValueConstants.FEATURE_DO_NOT_SELL_OR_SHARE_MY_PERSONAL_INFORMATION_MIN_VERSION_ANDROID));
            this.defaultValueSet.put(ConfigValueConstants.FEATURE_AT_HOME_EXPLORE_ANDROID_DREAM, String.valueOf(jSONObject.getBoolean(ConfigValueConstants.FEATURE_AT_HOME_EXPLORE_ANDROID_DREAM)));
            this.defaultValueSet.put(ConfigValueConstants.FEATURE_AT_HOME_EXPLORE_ANDROID_FANTASY, String.valueOf(jSONObject.getBoolean(ConfigValueConstants.FEATURE_AT_HOME_EXPLORE_ANDROID_FANTASY)));
            this.defaultValueSet.put(ConfigValueConstants.FEATURE_AT_HOME_EXPLORE_ANDROID_MAGIC, String.valueOf(jSONObject.getBoolean(ConfigValueConstants.FEATURE_AT_HOME_EXPLORE_ANDROID_MAGIC)));
            this.defaultValueSet.put(ConfigValueConstants.FEATURE_AT_HOME_EXPLORE_ANDROID_WISH, String.valueOf(jSONObject.getBoolean(ConfigValueConstants.FEATURE_AT_HOME_EXPLORE_ANDROID_WISH)));
            this.defaultValueSet.put(ConfigValueConstants.FEATURE_AT_HOME_EXPLORE_ANDROID_WONDER, String.valueOf(jSONObject.getBoolean(ConfigValueConstants.FEATURE_AT_HOME_EXPLORE_ANDROID_WONDER)));
            this.defaultValueSet.put(ConfigValueConstants.FEATURE_AT_HOME_EXPLORE_ANDROID_TREASURE, String.valueOf(jSONObject.getBoolean(ConfigValueConstants.FEATURE_AT_HOME_EXPLORE_ANDROID_TREASURE)));
            this.defaultValueSet.put(ConfigValueConstants.FEATURE_AT_HOME_EXPLORE_ANDROID_ADVENTURE, String.valueOf(jSONObject.getBoolean(ConfigValueConstants.FEATURE_AT_HOME_EXPLORE_ANDROID_ADVENTURE)));
            this.defaultValueSet.put(ConfigValueConstants.FEATURE_AT_HOME_EXPLORE_ANDROID_DESTINY, String.valueOf(jSONObject.getBoolean(ConfigValueConstants.FEATURE_AT_HOME_EXPLORE_ANDROID_DESTINY)));
            this.defaultValueSet.put(ConfigValueConstants.FEATURE_GUEST_JOURNEY, String.valueOf(jSONObject.getBoolean(ConfigValueConstants.FEATURE_GUEST_JOURNEY)));
            this.defaultValueSet.put(ConfigValueConstants.FEATURE_GUEST_JOURNEY_MIN_VERSION, jSONObject.getString(ConfigValueConstants.FEATURE_GUEST_JOURNEY_MIN_VERSION));
            this.defaultValueSet.put(ConfigValueConstants.FEATURE_GUEST_JOURNEY_PAST_RESERVATION_CONNECT_MAX_TIME, String.valueOf(jSONObject.getInt(ConfigValueConstants.FEATURE_GUEST_JOURNEY_PAST_RESERVATION_CONNECT_MAX_TIME)));
            this.defaultValueSet.put(ConfigValueConstants.FEATURE_HIDE_PORT_ADVENTURES, jSONObject.getString(ConfigValueConstants.FEATURE_HIDE_PORT_ADVENTURES));
            this.defaultValueSet.put(ConfigValueConstants.FEATURE_SHIP_SPECIFIC_NETWORK_ANDROID, String.valueOf(jSONObject.getBoolean(ConfigValueConstants.FEATURE_SHIP_SPECIFIC_NETWORK_ANDROID)));
            this.defaultValueSet.put(ConfigValueConstants.FEATURE_SHIP_SPECIFIC_NETWORK_MIN_VERSION_ANDROID, jSONObject.getString(ConfigValueConstants.FEATURE_SHIP_SPECIFIC_NETWORK_MIN_VERSION_ANDROID));
            this.defaultValueSet.put(ConfigValueConstants.SHIP_SPECIFIC_SSID_ADVENTURE, jSONObject.getString(ConfigValueConstants.SHIP_SPECIFIC_SSID_ADVENTURE));
            this.defaultValueSet.put(ConfigValueConstants.SHIP_SPECIFIC_SSID_DESTINY, jSONObject.getString(ConfigValueConstants.SHIP_SPECIFIC_SSID_DESTINY));
            this.defaultValueSet.put(ConfigValueConstants.SHIP_SPECIFIC_SSID_DREAM, jSONObject.getString(ConfigValueConstants.SHIP_SPECIFIC_SSID_DREAM));
            this.defaultValueSet.put(ConfigValueConstants.SHIP_SPECIFIC_SSID_FANTASY, jSONObject.getString(ConfigValueConstants.SHIP_SPECIFIC_SSID_FANTASY));
            this.defaultValueSet.put(ConfigValueConstants.SHIP_SPECIFIC_SSID_MAGIC, jSONObject.getString(ConfigValueConstants.SHIP_SPECIFIC_SSID_MAGIC));
            this.defaultValueSet.put(ConfigValueConstants.SHIP_SPECIFIC_SSID_TREASURE, jSONObject.getString(ConfigValueConstants.SHIP_SPECIFIC_SSID_TREASURE));
            this.defaultValueSet.put(ConfigValueConstants.SHIP_SPECIFIC_SSID_WISH, jSONObject.getString(ConfigValueConstants.SHIP_SPECIFIC_SSID_WISH));
            this.defaultValueSet.put(ConfigValueConstants.SHIP_SPECIFIC_SSID_WONDER, jSONObject.getString(ConfigValueConstants.SHIP_SPECIFIC_SSID_WONDER));
            this.defaultValueSet.put(ConfigValueConstants.FEATURE_LITE_RESERVATION, String.valueOf(jSONObject.getBoolean(ConfigValueConstants.FEATURE_LITE_RESERVATION)));
            this.defaultValueSet.put(ConfigValueConstants.FEATURE_LITE_RESERVATION_MIN_VERSION, jSONObject.getString(ConfigValueConstants.FEATURE_LITE_RESERVATION_MIN_VERSION));
            this.defaultValueSet.put(ConfigValueConstants.FEATURE_LITE_RESERVATIONS_URL, jSONObject.getString(ConfigValueConstants.FEATURE_LITE_RESERVATIONS_URL));
        } catch (JSONException e) {
            DLog.e(e, "AtHomeConfigPreference: Error loading default values", new Object[0]);
        }
    }

    private void loadDefaultErrorStrings() {
        try {
            JSONObject defaultSet = getDefaultSet(this.mapDefaultValues.get(DEFAULT_STRINGS));
            if (defaultSet == null || defaultSet.isNull("values")) {
                return;
            }
            JSONObject jSONObject = defaultSet.getJSONObject("values");
            this.defaultValueSet.put(ConfigValueConstants.ADD_RESERVATION_40X_ERROR_COPY, jSONObject.getString(ConfigValueConstants.ADD_RESERVATION_40X_ERROR_COPY));
            this.defaultValueSet.put(ConfigValueConstants.ADD_RESERVATION_50X_ERROR_COPY, jSONObject.getString(ConfigValueConstants.ADD_RESERVATION_50X_ERROR_COPY));
            this.defaultValueSet.put(ConfigValueConstants.ADD_RESERVATION_LAST_NAME_INLINE_ERROR, jSONObject.getString(ConfigValueConstants.ADD_RESERVATION_LAST_NAME_INLINE_ERROR));
            this.defaultValueSet.put(ConfigValueConstants.ADD_RESERVATION_CONFIRMATION_INLINE_ERROR, jSONObject.getString(ConfigValueConstants.ADD_RESERVATION_CONFIRMATION_INLINE_ERROR));
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004b  */
    private JSONObject getDefaultSet(InputStream inputStream) {
        byte b;
        try {
            JSONObject jSONObject = new JSONObject(readJsonFile(inputStream));
            if (this.settings.getEnvironmentName() == null || this.settings.getEnvironmentName().isEmpty()) {
                return null;
            }
            String strCapitalize = StringUtils.capitalize(this.settings.getEnvironmentName());
            int iHashCode = strCapitalize.hashCode();
            if (iHashCode != -2026013785) {
                if (iHashCode == 80204510 && strCapitalize.equals(ConfigValueConstants.STAGE_ENV)) {
                    b = 1;
                } else {
                    b = -1;
                }
            } else if (strCapitalize.equals(ConfigValueConstants.LATEST_ENV)) {
                b = 0;
            } else {
                b = -1;
            }
            if (b == 0) {
                return jSONObject.getJSONObject(ConfigValueConstants.LATEST_ENV.toLowerCase());
            }
            if (b == 1) {
                return jSONObject.getJSONObject(ConfigValueConstants.STAGE_ENV.toLowerCase());
            }
            return jSONObject.getJSONObject(ConfigValueConstants.PROD_ENV.toLowerCase());
        } catch (IOException | JSONException unused) {
            return null;
        }
    }

    public void putSettings(Map<String, String> data) {
        SharedPreferences.Editor editorEdit = this.preferences.edit();
        for (Map.Entry<String, String> entry : data.entrySet()) {
            editorEdit.putString(entry.getKey(), entry.getValue());
        }
        editorEdit.apply();
    }

    public void saveSwidID(String swidId) {
        SharedPreferences.Editor editorEdit = this.preferences.edit();
        editorEdit.putString("swidId", swidId);
        editorEdit.apply();
    }

    private String getSetting(String key) {
        return this.preferences.getString(key, getDefaultValue(key));
    }

    private String getDefaultValue(String key) {
        return this.defaultValueSet.get(key);
    }

    public String getLanguageCode() {
        return getSetting(ConfigValueConstants.LANGUAGE_CODE);
    }

    public String getPublicTokenEndPoint() {
        return getSetting(ConfigValueConstants.PUBLIC_TOKEN_END_POINT);
    }

    public String getAuthzServiceUrl() {
        return getSetting(ConfigValueConstants.AUTHZ_SERVICE_URL);
    }

    public String getAuthzClientIdIos() {
        return getSetting(ConfigValueConstants.AUTHZ_CLIENT_ID_IOS);
    }

    public String getBaseDisneyCruiseUrl() {
        return getSetting(ConfigValueConstants.BASE_DISNEY_CRUISE_URL);
    }

    public String getBaseDCLMReservationServiceV2Url() {
        String setting = getSetting(ConfigValueConstants.BASE_DCLM_RES_SVC_V2_URL);
        return Strings.isNullOrEmpty(setting) ? getDefaultValue(ConfigValueConstants.BASE_DCLM_RES_SVC_V2_URL) : setting;
    }

    public String getBaseContentPageUrl() {
        String setting = getSetting(ConfigValueConstants.BASE_DCLM_RES_SVC_CONTENT_URL);
        return Strings.isNullOrEmpty(setting) ? getDefaultValue(ConfigValueConstants.BASE_DCLM_RES_SVC_CONTENT_URL) : setting;
    }

    public String getAuthzClientId() {
        return getSetting(ConfigValueConstants.AUTHZ_CLIENT_ID);
    }

    public String getServiceBaseUrl() {
        return getSetting(ConfigValueConstants.SERVICE_BASE_URL);
    }

    public String getAffiliateId() {
        return getSetting(ConfigValueConstants.AFFILIATE_ID);
    }

    public String getAddreservation40xErrorCopy() {
        return getSetting(ConfigValueConstants.ADD_RESERVATION_40X_ERROR_COPY);
    }

    public String getAddreservation50xErrorCopy() {
        return getSetting(ConfigValueConstants.ADD_RESERVATION_50X_ERROR_COPY);
    }

    public String getAddReservationLastNameInlineError() {
        return getSetting(ConfigValueConstants.ADD_RESERVATION_LAST_NAME_INLINE_ERROR);
    }

    public String getAddreservationConfirmationInlineError() {
        return getSetting(ConfigValueConstants.ADD_RESERVATION_CONFIRMATION_INLINE_ERROR);
    }

    public String getSwidId() {
        return getSetting("swidId");
    }

    public boolean isOnboardGiftFeatureEnabled() {
        return Boolean.parseBoolean(getSetting(ConfigValueConstants.ONBOARD_GIFT_TOGGLE)) && VersionUtil.compareVersion(this.parkAppConfiguration.getAppVersionName(), getSetting(ConfigValueConstants.ONBOARD_GIFT_MIN_VERSION)) <= 0;
    }

    public boolean isDisneyPlusCardFeatureEnabled() {
        return Boolean.parseBoolean(getSetting(ConfigValueConstants.DISNEY_PLUS_TOGGLE)) && VersionUtil.compareVersion(this.parkAppConfiguration.getAppVersionName(), getSetting(ConfigValueConstants.DISNEY_PLUS_MIN_VERSION)) <= 0;
    }

    public void setLowTrustModeState(boolean state) {
        SharedPreferences.Editor editorEdit = this.preferences.edit();
        editorEdit.putString(ConfigValueConstants.IS_IN_LOW_TRUST_MODE, String.valueOf(state));
        editorEdit.apply();
    }

    public boolean isInLowTrustMode() {
        return Boolean.parseBoolean(getSetting(ConfigValueConstants.IS_IN_LOW_TRUST_MODE));
    }

    public void setNextCruiseStartDate(String startDate) {
        SharedPreferences.Editor editorEdit = this.preferences.edit();
        editorEdit.putString(ConfigValueConstants.NEXT_CRUISE_START_DATE, startDate);
        editorEdit.apply();
    }

    public String getNextCruiseStartDate() {
        return getSetting(ConfigValueConstants.NEXT_CRUISE_START_DATE);
    }

    public void setNextCruiseEndDate(String endDate) {
        SharedPreferences.Editor editorEdit = this.preferences.edit();
        editorEdit.putString(ConfigValueConstants.NEXT_CRUISE_END_DATE, String.valueOf(endDate));
        editorEdit.apply();
    }

    public String getNextCruiseEndDate() {
        return getSetting(ConfigValueConstants.NEXT_CRUISE_END_DATE);
    }

    public boolean isTermsAndConditionsDialogEnabled() {
        return Boolean.parseBoolean(getSetting(ConfigValueConstants.TERMS_AND_CONDITIONS_LAST_UPDATED_TOGGLE)) && VersionUtil.compareVersion(this.parkAppConfiguration.getAppVersionName(), getSetting(ConfigValueConstants.TERMS_AND_CONDITIONS_MIN_VERSION)) <= 0;
    }

    public boolean isDoNotSellMyInfoEnabled() {
        return Boolean.parseBoolean(getSetting(ConfigValueConstants.DO_NOT_SELL_MY_INFO_TOGGLE)) && VersionUtil.compareVersion(this.parkAppConfiguration.getAppVersionName(), getSetting(ConfigValueConstants.DO_NOT_SELL_MY_INFO_MIN_VERSION)) <= 0;
    }

    public void setTermsAndConditionsUserData(String userId, String lastDialogUpdatedDate) {
        StringBuilder sb = new StringBuilder();
        sb.append(userId);
        sb.append(ConfigValueConstants.TERMS_AND_CONDITIONS_USER_DATA_SEPARATOR);
        sb.append(lastDialogUpdatedDate);
        ArrayList<String> termsAndConditionsUserDataList = getTermsAndConditionsUserDataList();
        if (Strings.isNullOrEmpty(getTermsAndConditionsUserDataIfExists(userId))) {
            termsAndConditionsUserDataList.add(sb.toString());
        } else {
            for (int i = 0; i < termsAndConditionsUserDataList.size(); i++) {
                if (termsAndConditionsUserDataList.get(i).split(ConfigValueConstants.TERMS_AND_CONDITIONS_USER_DATA_SEPARATOR_REGEX)[0].equalsIgnoreCase(userId)) {
                    termsAndConditionsUserDataList.set(i, sb.toString());
                    break;
                }
            }
        }
        HashSet hashSet = new HashSet(termsAndConditionsUserDataList);
        SharedPreferences.Editor editorEdit = this.preferences.edit();
        editorEdit.putStringSet(ConfigValueConstants.TERMS_AND_CONDITIONS_USER_DATA, hashSet);
        editorEdit.apply();
    }

    public String getTermsAndConditionsUserDataIfExists(String userId) {
        if (getTermsAndConditionsUserDataList().isEmpty()) {
            return null;
        }
        for (String str : getTermsAndConditionsUserDataList()) {
            if (str.split(ConfigValueConstants.TERMS_AND_CONDITIONS_USER_DATA_SEPARATOR_REGEX)[0].equalsIgnoreCase(userId)) {
                return str;
            }
        }
        return null;
    }

    private ArrayList<String> getTermsAndConditionsUserDataList() {
        ArrayList<String> arrayList = new ArrayList<>();
        Set<String> stringSet = this.preferences.getStringSet(ConfigValueConstants.TERMS_AND_CONDITIONS_USER_DATA, null);
        if (stringSet != null && !stringSet.isEmpty()) {
            arrayList.addAll(stringSet);
        }
        return arrayList;
    }

    public String getTermsAndConditionsLastUpdatedDate() {
        return getSetting(ConfigValueConstants.TERMS_AND_CONDITIONS_LAST_UPDATED_DATE);
    }

    public boolean getVendomaticFetchSuccessful() {
        return Boolean.valueOf(getSetting(ConfigValueConstants.VENDOMATIC_FETCH_SUCCESSFUL)).booleanValue();
    }

    public void setVendomaticFetchSuccessful(boolean successful) {
        SharedPreferences.Editor editorEdit = this.preferences.edit();
        editorEdit.putString(ConfigValueConstants.VENDOMATIC_FETCH_SUCCESSFUL, String.valueOf(successful));
        editorEdit.apply();
    }

    public boolean isVideoPreferenceCenterEnabled() {
        return Boolean.parseBoolean(getSetting(ConfigValueConstants.VIDEO_MESSAGING_PREF_CENTER_TOGGLE)) && VersionUtil.compareVersion(this.parkAppConfiguration.getAppVersionName(), getSetting(ConfigValueConstants.VIDEO_MESSAGING_PREF_CENTER_MIN_VERSION)) <= 0;
    }

    public boolean isOlciEnabled() {
        return Boolean.parseBoolean(getSetting(ConfigValueConstants.OLCI_ENABLED_TOGGLE)) && VersionUtil.compareVersion(this.parkAppConfiguration.getAppVersionName(), getSetting(ConfigValueConstants.OLCI_ENABLED_MIN_VERSION)) <= 0;
    }

    public boolean isOlciUKEnabled() {
        return Boolean.parseBoolean(getSetting(ConfigValueConstants.OLCI_UK_ENABLED_TOGGLE));
    }

    public boolean isFeatureOciEnabled() {
        return Boolean.parseBoolean(getSetting(ConfigValueConstants.FEATURE_OCI_TOGGLE)) && VersionUtil.compareVersion(this.parkAppConfiguration.getAppVersionName(), getSetting(ConfigValueConstants.FEATURE_OCI_MIN_VERSION)) <= 0;
    }

    public String getOciUrl() {
        return getSetting(ConfigValueConstants.OCI_URL);
    }

    public String getOciTokenUrl() {
        return getSetting(ConfigValueConstants.OCI_TOKEN_URL);
    }

    public boolean isDashboardHealthCardEnabled() {
        return Boolean.parseBoolean(getSetting(ConfigValueConstants.DASHBOARD_HEALTH_CARD_TOGGLE)) && VersionUtil.compareVersion(this.parkAppConfiguration.getAppVersionName(), getSetting(ConfigValueConstants.DASHBOARD_HEALTH_CARD_MIN_VERSION)) <= 0;
    }

    public boolean isDashboardKnowBeforeYouGoCardEnabled() {
        return Boolean.parseBoolean(getSetting(ConfigValueConstants.DASHBOARD_KNOW_BEFORE_YOU_GO_CARD_TOGGLE)) && VersionUtil.compareVersion(this.parkAppConfiguration.getAppVersionName(), getSetting(ConfigValueConstants.DASHBOARD_KNOW_BEFORE_YOU_GO_CARD_MIN_VERSION)) <= 0;
    }

    public boolean isAtHomeExploreFeatureEnabled(String shipName) {
        String str;
        if (shipName != null && !shipName.isEmpty()) {
            switch (shipName) {
                case "fantasy":
                    str = ConfigValueConstants.FEATURE_AT_HOME_EXPLORE_ANDROID_FANTASY;
                    break;
                case "wonder":
                    str = ConfigValueConstants.FEATURE_AT_HOME_EXPLORE_ANDROID_WONDER;
                    break;
                case "adventure":
                    str = ConfigValueConstants.FEATURE_AT_HOME_EXPLORE_ANDROID_ADVENTURE;
                    break;
                case "wish":
                    str = ConfigValueConstants.FEATURE_AT_HOME_EXPLORE_ANDROID_WISH;
                    break;
                case "dream":
                    str = ConfigValueConstants.FEATURE_AT_HOME_EXPLORE_ANDROID_DREAM;
                    break;
                case "magic":
                    str = ConfigValueConstants.FEATURE_AT_HOME_EXPLORE_ANDROID_MAGIC;
                    break;
                case "treasure":
                    str = ConfigValueConstants.FEATURE_AT_HOME_EXPLORE_ANDROID_TREASURE;
                    break;
                case "destiny":
                    str = ConfigValueConstants.FEATURE_AT_HOME_EXPLORE_ANDROID_DESTINY;
                    break;
                default:
                    str = "";
                    break;
            }
            boolean z = Boolean.parseBoolean(getSetting(str));
            if (Boolean.parseBoolean(getSetting(ConfigValueConstants.FEATURE_AT_HOME_EXPLORE_ANDROID)) && VersionUtil.compareVersion(this.parkAppConfiguration.getAppVersionName(), getSetting(ConfigValueConstants.FEATURE_AT_HOME_EXPLORE_MIN_VERSION_ANDROID)) <= 0 && Boolean.parseBoolean(getSetting(ConfigValueConstants.FLUTTER_SUPPORT_ENABLED_TOGGLE)) && z) {
                return true;
            }
        }
        return false;
    }

    public boolean isAtHomeOnBoardTransitionFeatureEnabled() {
        return Boolean.parseBoolean(getSetting(ConfigValueConstants.FEATURE_AT_HOME_ONBOARD_TRANSITION)) && VersionUtil.compareVersion(this.parkAppConfiguration.getAppVersionName(), getSetting(ConfigValueConstants.FEATURE_AT_HOME_ONBOARD_TRANSITION_MIN_VERSION)) <= 0;
    }

    public boolean isMagicBandFeatureEnabled() {
        return Boolean.parseBoolean(getSetting(ConfigValueConstants.FEATURE_MAGIC_BAND)) && VersionUtil.compareVersion(this.parkAppConfiguration.getAppVersionName(), getSetting(ConfigValueConstants.FEATURE_MAGIC_BAND_MIN_VERSION)) <= 0;
    }

    public String getMagicBandFaqUrl() {
        return getSetting(ConfigValueConstants.FEATURE_MAGIC_BAND_FAQ_URL);
    }

    public String getMagicBandGuideUrl() {
        return getSetting(ConfigValueConstants.FEATURE_MAGIC_BAND_GUIDE_URL);
    }

    public String getMagicBandDeeplinkToMDXUrl() {
        return getSetting(ConfigValueConstants.MAGIC_BAND_DEEPLINK_MDX_URL);
    }

    public String getBaseOlciUrl() {
        return getSetting(ConfigValueConstants.BASE_OLCI_URL);
    }

    public String getBaseOlciClientTokenUrl() {
        return getSetting(ConfigValueConstants.BASE_OLCI_CLIENT_TOKEN_URL);
    }

    public String getDashKbysUrl() {
        return getSetting(ConfigValueConstants.DASH_KBYS_URL);
    }

    public String getDashHealthFormUrl(ShipCode shipCode) {
        if (shipCode == null) {
            return getSetting(ConfigValueConstants.DASH_HEALTH_FORM_URL);
        }
        switch (AnonymousClass1.$SwitchMap$com$go$disney$disneycruise$athome$utils$ShipCode[shipCode.ordinal()]) {
            case 1:
                return getSetting(ConfigValueConstants.DASH_HEALTH_FORM_URL_WISH);
            case 2:
                return getSetting(ConfigValueConstants.DASH_HEALTH_FORM_URL_TREASURE);
            case 3:
                return getSetting(ConfigValueConstants.DASH_HEALTH_FORM_URL_MAGIC);
            case 4:
                return getSetting(ConfigValueConstants.DASH_HEALTH_FORM_URL_WONDER);
            case 5:
                return getSetting(ConfigValueConstants.DASH_HEALTH_FORM_URL_DREAM);
            case 6:
                return getSetting(ConfigValueConstants.DASH_HEALTH_FORM_URL_FANTASY);
            case 7:
                return getSetting(ConfigValueConstants.DASH_HEALTH_FORM_URL_DESTINY);
            case 8:
                return getSetting(ConfigValueConstants.DASH_HEALTH_FORM_URL_ADVENTURE);
            default:
                return getSetting(ConfigValueConstants.DASH_HEALTH_FORM_URL);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$go$disney$disneycruise$athome$utils$ShipCode;

        static {
            int[] iArr = new int[ShipCode.values().length];
            $SwitchMap$com$go$disney$disneycruise$athome$utils$ShipCode = iArr;
            try {
                iArr[ShipCode.DISNEY_WISH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$athome$utils$ShipCode[ShipCode.DISNEY_TREASURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$athome$utils$ShipCode[ShipCode.DISNEY_MAGIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$athome$utils$ShipCode[ShipCode.DISNEY_WONDER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$athome$utils$ShipCode[ShipCode.DISNEY_DREAM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$athome$utils$ShipCode[ShipCode.DISNEY_FANTASY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$athome$utils$ShipCode[ShipCode.DISNEY_DESTINY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$athome$utils$ShipCode[ShipCode.DISNEY_ADVENTURE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public boolean isFlutterSupportEnabled() {
        return Boolean.parseBoolean(getSetting(ConfigValueConstants.FLUTTER_SUPPORT_ENABLED_TOGGLE));
    }

    public boolean isDiningWaitlistFeatureEnabled() {
        return Boolean.parseBoolean(getSetting(ConfigValueConstants.FEATURE_DINING_WAITLIST)) && VersionUtil.compareVersion(this.parkAppConfiguration.getAppVersionName(), getSetting(ConfigValueConstants.FEATURE_DINING_WAITLIST_MIN_VERSION)) <= 0;
    }

    public boolean isPrePaidGratuitiesFeatureEnabled() {
        return Boolean.parseBoolean(getSetting(ConfigValueConstants.FEATURE_PRE_PAID_GRATUITIES)) && VersionUtil.compareVersion(this.parkAppConfiguration.getAppVersionName(), getSetting(ConfigValueConstants.FEATURE_PRE_PAID_GRATUITIES_MIN_VERSION)) <= 0;
    }

    public String getDiningWaitlistHybridUrl() {
        return getSetting(ConfigValueConstants.DINING_WAITLIST_HYBRID_URL);
    }

    public String getPrepaidGratuitiesHybridUrl() {
        return getSetting(ConfigValueConstants.PRE_PAID_GRATUITIES_HYBRID_URL);
    }

    public String getSpecialRequestHybridUrl() {
        return getSetting(ConfigValueConstants.SPECIAL_REQUEST_HYBRID_URL);
    }

    public String getFeatureChildrenOnlinePrivacyPolicyUrl() {
        return getSetting(ConfigValueConstants.FEATURE_CHILDREN_ONLINE_PRIVACY_POLICY_URL);
    }

    public String getFeatureDoNotSellMyPersonalInformationUrl() {
        return getSetting(ConfigValueConstants.FEATURE_DO_NOT_SELL_MY_PERSONAL_INFORMATION_URL);
    }

    public String getFeatureYourCaliforniaPrivacyRightsUrl() {
        return getSetting(ConfigValueConstants.FEATURE_YOUR_CALIFORNIA_PRIVACY_RIGHT_URL);
    }

    public String getFeaturePrivacyPolicyUrl() {
        return getSetting(ConfigValueConstants.FEATURE_PRIVACY_POLICY_URL);
    }

    public String getFeatureTermsOfUseUrl() {
        return getSetting(ConfigValueConstants.FEATURE_TERMS_OF_USE_URL);
    }

    public String getFeatureYourUSPrivacyRightsUrl() {
        return getSetting(ConfigValueConstants.FEATURE_YOUR_US_PRIVACY_RIGHTS_URL);
    }

    public boolean isSellOrShareMyPersonalInformationEnabled() {
        return Boolean.parseBoolean(getSetting(ConfigValueConstants.FEATURE_DO_NOT_SELL_OR_SHARE_MY_PERSONAL_INFORMATION_ANDROID)) && VersionUtil.compareVersion(this.parkAppConfiguration.getAppVersionName(), getSetting(ConfigValueConstants.FEATURE_DO_NOT_SELL_OR_SHARE_MY_PERSONAL_INFORMATION_MIN_VERSION_ANDROID)) <= 0;
    }

    public boolean isGuestJourneyFeatureEnabled() {
        return Boolean.parseBoolean(getSetting(ConfigValueConstants.FEATURE_GUEST_JOURNEY)) && VersionUtil.compareVersion(this.parkAppConfiguration.getAppVersionName(), getSetting(ConfigValueConstants.FEATURE_GUEST_JOURNEY_MIN_VERSION)) <= 0;
    }

    public String getFeatureGuestJourneyPastReservationConnectMaxTime() {
        return getSetting(ConfigValueConstants.FEATURE_GUEST_JOURNEY_PAST_RESERVATION_CONNECT_MAX_TIME);
    }

    public boolean featureHidePortAdventures(ShipCode shipCode) {
        for (String str : getSetting(ConfigValueConstants.FEATURE_HIDE_PORT_ADVENTURES).split(AnalyticsConstants.ANALYTICS_DELIMITER)) {
            if (Objects.equals(shipCode.getCode(), str)) {
                return true;
            }
        }
        return false;
    }

    public void saveFlutterUrls(Map<String, String> flutterLinks) {
        SharedPreferences.Editor editorEdit = this.preferences.edit();
        editorEdit.putString(ConfigValueConstants.FEATURE_GUEST_JOURNEY_FLUTTER_LINKS, JSONObjectInstrumentation.toString(new JSONObject(flutterLinks)));
        editorEdit.apply();
    }

    public Map<String, String> getFlutterUrls() {
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(getSetting(ConfigValueConstants.FEATURE_GUEST_JOURNEY_FLUTTER_LINKS));
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.getString(next));
            }
            return map;
        } catch (JSONException e) {
            e.printStackTrace();
            return map;
        }
    }

    public String getUpcomingReservationDetailsUrl() {
        return getFlutterUrls().get(ConfigValueConstants.FEATURE_LITE_RESERVATION_DETAILS_URL);
    }

    public boolean featureShipSpecificNetwork() {
        return Boolean.parseBoolean(getSetting(ConfigValueConstants.FEATURE_SHIP_SPECIFIC_NETWORK_ANDROID)) && VersionUtil.compareVersion(this.parkAppConfiguration.getAppVersionName(), getSetting(ConfigValueConstants.FEATURE_SHIP_SPECIFIC_NETWORK_MIN_VERSION_ANDROID)) <= 0;
    }

    public String getShipSpecificSSIDList(ShipCode shipCode) {
        switch (AnonymousClass1.$SwitchMap$com$go$disney$disneycruise$athome$utils$ShipCode[shipCode.ordinal()]) {
            case 1:
                return getSetting(ConfigValueConstants.SHIP_SPECIFIC_SSID_WISH);
            case 2:
                return getSetting(ConfigValueConstants.SHIP_SPECIFIC_SSID_TREASURE);
            case 3:
                return getSetting(ConfigValueConstants.SHIP_SPECIFIC_SSID_MAGIC);
            case 4:
                return getSetting(ConfigValueConstants.SHIP_SPECIFIC_SSID_WONDER);
            case 5:
                return getSetting(ConfigValueConstants.SHIP_SPECIFIC_SSID_DREAM);
            case 6:
                return getSetting(ConfigValueConstants.SHIP_SPECIFIC_SSID_FANTASY);
            case 7:
                return getSetting(ConfigValueConstants.SHIP_SPECIFIC_SSID_DESTINY);
            case 8:
                return getSetting(ConfigValueConstants.SHIP_SPECIFIC_SSID_ADVENTURE);
            default:
                return "";
        }
    }

    public String getDisneyPlusImageUrl() {
        return getSetting(ConfigValueConstants.DISNEY_PLUS_IMAGE_URL);
    }

    public boolean isLiteReservationEnabled() {
        return Boolean.parseBoolean(getSetting(ConfigValueConstants.FEATURE_LITE_RESERVATION)) && VersionUtil.compareVersion(this.parkAppConfiguration.getAppVersionName(), getSetting(ConfigValueConstants.FEATURE_LITE_RESERVATION_MIN_VERSION)) <= 0;
    }

    public String getLiteReservationsPath() {
        return getSetting(ConfigValueConstants.FEATURE_LITE_RESERVATIONS_URL);
    }

    public void saveCountryCode(String countryCode) {
        this.preferences.edit().putString(KEY_OT_COUNTRY_CODE, countryCode).apply();
    }

    public String getCountryCode() {
        return this.preferences.getString(KEY_OT_COUNTRY_CODE, null);
    }

    public boolean isAuthenticatedOneTrustInitFailed() {
        return this.preferences.getBoolean(KEY_AUTHENTICATED_ONE_TRUST_INIT_FAILED, false);
    }

    public void setAuthenticatedOneTrustInitFailed(boolean failed) {
        this.preferences.edit().putBoolean(KEY_AUTHENTICATED_ONE_TRUST_INIT_FAILED, failed).apply();
    }

    public boolean getEwcsPendingSync() {
        return this.preferences.getBoolean(KEY_PENDING_SYNC, false);
    }

    public void setEwcsPendingSync(boolean pending) {
        this.preferences.edit().putBoolean(KEY_PENDING_SYNC, pending).apply();
    }

    public boolean consumeEwcsPendingSync() {
        boolean z = this.preferences.getBoolean(KEY_PENDING_SYNC, false);
        if (z) {
            this.preferences.edit().putBoolean(KEY_PENDING_SYNC, false).commit();
        }
        return z;
    }

    public String getSyncedTokenFingerprint() {
        return this.preferences.getString(KEY_SYNCED_TOKEN_FINGERPRINT, null);
    }

    public void setSyncedTokenFingerprint(String fingerprint) {
        SharedPreferences.Editor editorEdit = this.preferences.edit();
        if (fingerprint == null) {
            editorEdit.remove(KEY_SYNCED_TOKEN_FINGERPRINT);
        } else {
            editorEdit.putString(KEY_SYNCED_TOKEN_FINGERPRINT, fingerprint);
        }
        editorEdit.apply();
    }

    public void markEwcsSynced(String fingerprint) {
        this.preferences.edit().putString(KEY_SYNCED_TOKEN_FINGERPRINT, fingerprint).remove(KEY_CONSENT_SNAPSHOT).putBoolean(KEY_PENDING_SYNC, false).commit();
    }

    public boolean isPendingTokenRefresh() {
        return this.preferences.getBoolean(KEY_PENDING_TOKEN_REFRESH, false);
    }

    public void setPendingTokenRefresh(boolean pending) {
        this.preferences.edit().putBoolean(KEY_PENDING_TOKEN_REFRESH, pending).apply();
    }

    public void saveConsentSnapshot(String snapshotJson) {
        SharedPreferences.Editor editorEdit = this.preferences.edit();
        if (snapshotJson == null) {
            editorEdit.remove(KEY_CONSENT_SNAPSHOT);
        } else {
            editorEdit.putString(KEY_CONSENT_SNAPSHOT, snapshotJson);
        }
        editorEdit.apply();
    }

    public String getConsentSnapshot() {
        return this.preferences.getString(KEY_CONSENT_SNAPSHOT, null);
    }

    public void savePendingConsentChange(String purposeId, int consentStatus) {
        try {
            String string = this.preferences.getString(KEY_PENDING_CONSENT_CHANGES, null);
            JSONObject jSONObject = string != null ? new JSONObject(string) : new JSONObject();
            jSONObject.put(purposeId, consentStatus);
            this.preferences.edit().putString(KEY_PENDING_CONSENT_CHANGES, JSONObjectInstrumentation.toString(jSONObject)).apply();
        } catch (JSONException e) {
            DLog.e("savePendingConsentChange failed: " + e.getMessage(), new Object[0]);
        }
    }

    public String getPendingConsentChanges() {
        return this.preferences.getString(KEY_PENDING_CONSENT_CHANGES, null);
    }

    public void clearPendingConsentChanges() {
        this.preferences.edit().remove(KEY_PENDING_CONSENT_CHANGES).apply();
    }

    public void clearEwcsState() {
        this.preferences.edit().remove(KEY_OT_COUNTRY_CODE).remove(KEY_AUTHENTICATED_ONE_TRUST_INIT_FAILED).remove(KEY_PENDING_SYNC).remove(KEY_SYNCED_TOKEN_FINGERPRINT).remove(KEY_PENDING_TOKEN_REFRESH).remove(KEY_CONSENT_SNAPSHOT).commit();
    }

    public String getOneIdClientId() {
        return this.settings.getEnvironment().getOneIdClientId();
    }

    private String readJsonFile(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[inputStream.available()];
        inputStream.read(bArr);
        inputStream.close();
        return new String(bArr, StandardCharsets.UTF_8);
    }
}
