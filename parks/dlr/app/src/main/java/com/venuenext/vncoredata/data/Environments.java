package com.venuenext.vncoredata.data;

import android.app.Application;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.Base64;
import com.android.volley.k;
import com.android.volley.m;
import com.android.volley.n;
import com.android.volley.p;
import com.android.volley.toolbox.f;
import com.android.volley.u;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.squareup.otto.Bus;
import com.venuenext.vncoredata.CoreDataModule;
import com.venuenext.vncoredata.MessageDispatcher;
import com.venuenext.vncoredata.data.http.OAuthJsonRequest;
import com.venuenext.vncoredata.data.http.Requests;
import com.venuenext.vncoredata.data.storage.VNCryptoHelper;
import com.venuenext.vncoredata.data.storage.file.FileStorage;
import com.venuenext.vncoredata.utils.Utils;
import java.io.ByteArrayInputStream;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class Environments extends DataActivity {
    protected static Environments g_Instance;
    private Environment m_Environment;
    private String m_EnvironmentName;
    private n<Environment> m_EnvironmentRequest;
    private String m_EnvironmentUrl;
    private String m_EnvironmentsAlg;
    private String m_KeysValue;

    @Instrumented
    public static class Environment implements Serializable {
        public static final String THIRD_PARTY_INTEFRATIONS_FREEDOM_PAY = "freedom_pay";
        public static final String THIRD_PARTY_INTEGRATIONS_EXPERIENCE = "experience";
        public static final String THIRD_PARTY_INTEGRATIONS_LIVESAFE = "livesafe";
        public static final String THIRD_PARTY_INTEGRATIONS_LOCALYTICS = "localytics";
        public static final String THIRD_PARTY_INTEGRATIONS_MYXR = "myxr";
        public static final String THIRD_PARTY_INTEGRATIONS_TICKETMASTER = "ticketmaster";
        public static final String THIRD_PARTY_INTEGRATIONS_VISA = "visa";
        protected transient JSONObject endpointsJson;
        protected int m_BackgroundStaleTime;
        protected String m_GameCenterType;
        protected String m_GameSummaryAPIVersion;
        protected int m_HttpStale;
        protected int m_HttpStaleInVenue;
        protected int m_HttpTimeout;
        protected int m_HttpTimeoutInVenue;
        protected String m_LogeCategoryExclude;
        protected String m_LogeUrl;
        protected String m_Name;
        protected String m_ParkingPassCentralKey;
        protected String m_ParkingPassNotifyCharacteristic;
        protected String m_ParkingPassPeripheralKey;
        protected String m_ParkingPassReadCharacteristic;
        protected int m_PayByPhoneDistance;
        protected String m_PersonasJSONString;
        protected boolean m_PreventRootUserEnabled;
        protected Map<String, String> m_ThirdPartyIntegrationsJson;
        protected String m_TicketsApplicationId;
        protected String m_UIConfigHost;
        protected String m_UIConfigIntro;
        protected String m_UIConfigTickets;
        protected String m_Url;
        protected String m_VisaCheckoutApiKey;
        protected String m_VisaCheckoutMerchantId;
        protected String m_VisaCheckoutProfileName;
        private MeridianEnvironments meridianEnvironments;
        protected transient JSONObject oAuthJson;
        protected transient JSONObject personasJSON;
        protected transient JSONObject settingsJson;
        protected long stadiumOrdersOpenedPollInterval;
        protected long stadiumOrdersPendingPollInterval;
        protected long stadiumOrdersSocketPollInterval;
        protected transient JSONObject thirdPartyIntegrationsJson;
        private String uiConfigMatrixHost;
        private String uiConfigRevolutionsHost;
        protected transient JSONObject upgradesJson;
        protected String m_GameHost = null;
        protected String gameServerHost = null;
        protected String m_NotifyHost = null;
        protected String m_StadiumHost = null;
        protected String m_RuhendrixHost = null;
        protected String paulieApiHost = null;
        protected String m_SecureRuhendrixHost = null;
        protected String m_LoyaltyHost = null;
        protected String m_UserHost = null;
        protected String m_UserLocationHost = null;
        protected String m_ImageServerHost = null;
        protected String m_esClusterHost = null;
        protected String m_CanopyHost = null;
        protected String introModeName = null;
        protected String m_SurveyHost = null;
        protected String fanEngagementHost = null;
        protected String m_UIConfigPlatform = null;
        protected String m_MeridianUrl = null;
        protected String m_SecureUserHost = null;
        protected String m_SecureAccessHost = null;
        protected String secureStubsApiHost = null;
        protected String m_SecureLoyaltyHost = null;
        protected String securePushItApiHost = null;
        protected String m_SplunkHost = null;
        protected int m_SplunkPort = -1;
        protected int m_VenueCode = -1;
        protected int m_ClientCode = -1;
        protected String latestVersion = null;
        protected String m_RequiredVersion = null;
        protected String m_UpgradeButtonText = null;
        protected String skipButtonText = null;
        protected String m_PlayStoreUrl = null;
        protected String m_OAuthConsumerKey = null;
        protected String m_OAuthConsumerSecret = null;
        protected String m_BraintreeKey = null;
        protected String m_ExperienceUrl = null;
        protected String experienceAPIUrl = null;
        protected String m_EventUrl = null;
        protected String m_EventsUrl = null;
        protected String m_LotsUrl = null;
        protected String m_PoiBaseUrl = null;
        protected String m_AppLinkBaseUrl = null;
        protected String m_VenueApiHost = null;
        protected String m_VenueServiceHost = null;
        protected String m_PersonaApiHost = null;
        protected String m_AppetizeAPIKey = null;
        protected String m_AppetizeAPIServer = null;
        protected boolean m_AppetizeIsStaging = false;
        protected String m_PaymentInstrumentType = null;
        protected String[] m_ValidPackages = null;

        public static class ExperienceConfig implements Serializable {
            private String apiKey;
            private String appId;
            private String appName;
            private String appSource;
            private boolean canEditProfile;
            private String ssoSigningKey;
            private String subdomain;

            public static ExperienceConfig fromJson(JSONObject jSONObject) {
                if (jSONObject == null) {
                    return null;
                }
                ExperienceConfig experienceConfig = new ExperienceConfig();
                experienceConfig.setAppId(jSONObject.optString("appId"));
                experienceConfig.setAppName(jSONObject.optString("appName"));
                experienceConfig.setAppSource(jSONObject.optString("appSource"));
                experienceConfig.setSubdomain(jSONObject.optString("subDomain"));
                experienceConfig.setApiKey(jSONObject.optString("apiKey"));
                experienceConfig.setSsoSigningKey(jSONObject.optString("ssoSigningKey"));
                experienceConfig.setCanEditProfile(jSONObject.optBoolean("canEditProfile", true));
                return experienceConfig;
            }

            public String getApiKey() {
                return this.apiKey;
            }

            public String getAppId() {
                return this.appId;
            }

            public String getAppName() {
                return this.appName;
            }

            public String getAppSource() {
                return this.appSource;
            }

            public boolean getCanEditProfile() {
                return this.canEditProfile;
            }

            public String getSsoSigningKey() {
                return this.ssoSigningKey;
            }

            public String getSubdomain() {
                return this.subdomain;
            }

            public void setApiKey(String str) {
                this.apiKey = str;
            }

            public void setAppId(String str) {
                this.appId = str;
            }

            public void setAppName(String str) {
                this.appName = str;
            }

            public void setAppSource(String str) {
                this.appSource = str;
            }

            public void setCanEditProfile(boolean z) {
                this.canEditProfile = z;
            }

            public void setSsoSigningKey(String str) {
                this.ssoSigningKey = str;
            }

            public void setSubdomain(String str) {
                this.subdomain = str;
            }
        }

        public static class LiveSafeConfig implements Serializable {
            static final String ACCESS_KEY_JSON_KEY = "accessKey";
            static final String BACKGROUND_JSON_KEY = "backgroundColor";
            static final String FOREGROUND_COLOR_JSON_KEY = "foregroundColor";
            static final String ORD_ID_JSON_KEY = "orgId";
            static final String SECRET_KEY_JSON_KEY = "secretKey";
            private String apiKey;
            private int orgId;
            private int primaryColor;
            private int secondaryColor;
            private String secretKey;

            static LiveSafeConfig fromJson(JSONObject jSONObject) {
                if (jSONObject == null) {
                    return null;
                }
                LiveSafeConfig liveSafeConfig = new LiveSafeConfig();
                liveSafeConfig.setApiKey(jSONObject.optString(ACCESS_KEY_JSON_KEY));
                liveSafeConfig.setSecretKey(jSONObject.optString(SECRET_KEY_JSON_KEY));
                liveSafeConfig.setOrgId(jSONObject.optInt(ORD_ID_JSON_KEY));
                liveSafeConfig.setPrimaryColor(Color.parseColor(jSONObject.optString(BACKGROUND_JSON_KEY, "#000000")));
                liveSafeConfig.setSecondaryColor(Color.parseColor(jSONObject.optString(FOREGROUND_COLOR_JSON_KEY, "#ffffff")));
                return liveSafeConfig;
            }

            public String getApiKey() {
                return this.apiKey;
            }

            public int getOrgId() {
                return this.orgId;
            }

            public int getPrimaryColor() {
                return this.primaryColor;
            }

            public int getSecondaryColor() {
                return this.secondaryColor;
            }

            public String getSecretKey() {
                return this.secretKey;
            }

            void setApiKey(String str) {
                this.apiKey = str;
            }

            void setOrgId(int i) {
                this.orgId = i;
            }

            void setPrimaryColor(int i) {
                this.primaryColor = i;
            }

            void setSecondaryColor(int i) {
                this.secondaryColor = i;
            }

            void setSecretKey(String str) {
                this.secretKey = str;
            }
        }

        public static class LocalyticsConfig implements Serializable {
            private String appKey = null;

            public static LocalyticsConfig fromJson(JSONObject jSONObject) {
                if (jSONObject == null) {
                    return null;
                }
                LocalyticsConfig localyticsConfig = new LocalyticsConfig();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("android");
                if (jSONObjectOptJSONObject != null) {
                    localyticsConfig.setAppKey(jSONObjectOptJSONObject.optString("appKey"));
                }
                return localyticsConfig;
            }

            public String getAppKey() {
                return this.appKey;
            }

            public void setAppKey(String str) {
                this.appKey = str;
            }
        }

        public static class MyxrConfig implements Serializable {
            private String apiKey;
            private String contentId;

            public static MyxrConfig fromJson(JSONObject jSONObject) {
                if (jSONObject == null) {
                    return null;
                }
                MyxrConfig myxrConfig = new MyxrConfig();
                myxrConfig.setApiKey(jSONObject.optString("apiKey"));
                myxrConfig.setContentId(jSONObject.optString("contentId"));
                return myxrConfig;
            }

            public String getApiKey() {
                return this.apiKey;
            }

            public String getContentId() {
                return this.contentId;
            }

            public void setApiKey(String str) {
                this.apiKey = str;
            }

            public void setContentId(String str) {
                this.contentId = str;
            }
        }

        public static class Request extends OAuthJsonRequest<Environment> {
            private final String m_Alg;
            private final String m_Name;
            private final String m_Pass;
            private final String m_Url;
            private final String m_Value;

            public Request(String str, String str2, String str3, String str4, String str5, p.b<Environment> bVar) {
                super(0, str, (String) null, bVar, (p.a) null);
                this.m_Url = str;
                this.m_Name = str2;
                this.m_Value = str3;
                this.m_Pass = str4;
                this.m_Alg = str5;
            }

            private String decodeAESGCM256(String str, String str2) {
                try {
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(Base64.decode(str2, 0));
                    VNCryptoHelper.Companion companion = VNCryptoHelper.INSTANCE;
                    return companion.decryptAESGCM256(byteArrayInputStream, companion.hexStringToBinary(str));
                } catch (Exception e) {
                    throw new RuntimeException("Failed to decrypt VN environments.json.enc file.", e.getCause());
                }
            }

            protected Environment decode(String str) {
                String str2 = this.m_Pass;
                String str3 = str2 == null ? String.format("%s\n", this.m_Value) : String.format("%s%s\n", this.m_Value, str2);
                try {
                    String str4 = this.m_Alg;
                    if (str4 == null) {
                        throw new RuntimeException("Failed to decrypt VN environments.json.enc file. Algorithm is null.");
                    }
                    if (str4.equals("aes-256-gcm")) {
                        return Environment.createEnvironment(this.m_Url, this.m_Name, new JSONObject(decodeAESGCM256(str3, str)));
                    }
                    throw new RuntimeException("Failed to decrypt VN environments.json.enc file. " + this.m_Alg + " is not supported.");
                } catch (Exception e) {
                    e.printStackTrace();
                    return null;
                }
            }

            public void deliverError(u uVar) {
                deliverResponse((Object) null);
            }

            protected p<Environment> parseNetworkResponse(k kVar) {
                try {
                    return p.c(decode(OAuthJsonRequest.parseResponseString(kVar)), f.c(kVar));
                } catch (UnsupportedEncodingException e) {
                    return p.a(new m(e));
                }
            }
        }

        public static class TicketmasterConfig implements Serializable {
            private static final String ARCHTICS_KEY = "archtics";
            private static final String DEFAULT_KEY = "default";
            private static final String HOST_KEY = "host";
            private String accountName;
            private String apiKey;
            private String apiUrl;
            private String helpPageUrl;
            private String teamName;
            private JSONObject tmV3Config;
            private String xclient;

            public static TicketmasterConfig fromJson(JSONObject jSONObject) {
                TicketmasterConfig ticketmasterConfig = new TicketmasterConfig();
                String strOptString = jSONObject.optString("androidApiKey", null);
                if (strOptString == null) {
                    strOptString = jSONObject.optString("apiKey");
                }
                ticketmasterConfig.setApiKey(strOptString);
                ticketmasterConfig.setApiUrl(jSONObject.optString("apiUrl"));
                ticketmasterConfig.setHelpPageUrl(jSONObject.optString("helpPageUrl"));
                ticketmasterConfig.setXClient(jSONObject.optString("xclient"));
                ticketmasterConfig.setAccountName(jSONObject.optString("parentAppName"));
                ticketmasterConfig.setTeamName(jSONObject.optString("organizationName"));
                ticketmasterConfig.setTmV3Config(jSONObject.optJSONObject("v3"));
                return ticketmasterConfig;
            }

            private String getAndroidValue(String str, JSONObject jSONObject) {
                Object objOpt;
                if (Utils.Str.isEmpty(str) || jSONObject == null || (objOpt = jSONObject.opt(str)) == null) {
                    return null;
                }
                if (objOpt instanceof String) {
                    return (String) objOpt;
                }
                if (objOpt instanceof JSONObject) {
                    return ((JSONObject) objOpt).optString("android");
                }
                return null;
            }

            private void put(String str, JSONObject jSONObject) {
                try {
                    JSONObject jSONObjectMerge = Utils.JSON.merge(getTmV3Config().optJSONObject("default"), getTmV3Config().optJSONObject(str));
                    if (jSONObjectMerge != null) {
                        Iterator<String> itKeys = jSONObjectMerge.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            jSONObjectMerge.put(next, getAndroidValue(next, jSONObjectMerge));
                        }
                        jSONObject.put(str, jSONObjectMerge);
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            public String getAccountName() {
                return this.accountName;
            }

            public String getApiKey() {
                return this.apiKey;
            }

            public String getApiUrl() {
                return this.apiUrl;
            }

            public JSONObject getFlattenV3Config() {
                if (getTmV3Config() == null) {
                    return null;
                }
                JSONObject jSONObject = new JSONObject();
                put(ARCHTICS_KEY, jSONObject);
                put(HOST_KEY, jSONObject);
                return jSONObject;
            }

            public String getHelpPageUrl() {
                return this.helpPageUrl;
            }

            public String getTeamName() {
                return this.teamName;
            }

            public JSONObject getTmV3Config() {
                return this.tmV3Config;
            }

            public String getXClient() {
                return this.xclient;
            }

            public void setAccountName(String str) {
                this.accountName = str;
            }

            public void setApiKey(String str) {
                this.apiKey = str;
            }

            public void setApiUrl(String str) {
                this.apiUrl = str + "api/v1";
            }

            public void setHelpPageUrl(String str) {
                this.helpPageUrl = str;
            }

            public void setTeamName(String str) {
                this.teamName = str;
            }

            public void setTmV3Config(JSONObject jSONObject) {
                this.tmV3Config = jSONObject;
            }

            public void setXClient(String str) {
                this.xclient = str;
            }
        }

        public Environment(String str, String str2, JSONObject jSONObject) {
            this.m_Name = str2;
            this.m_Url = str;
            prepareBaseData(jSONObject);
            loadData(jSONObject);
        }

        public static Environment createEnvironment(String str, String str2, JSONObject jSONObject) {
            try {
                return (Environment) Class.forName(CoreDataModule.getInstance().getCoreDataService().environmentClassName).getConstructor(String.class, String.class, JSONObject.class).newInstance(str, str2, jSONObject);
            } catch (Exception unused) {
                return new Environment(str, str2, jSONObject);
            }
        }

        private JSONObject getFreedomPayConfig() {
            return getThirdPartyIntegrationConfigs(THIRD_PARTY_INTEFRATIONS_FREEDOM_PAY, null);
        }

        private JSONObject getSportsDataConfig() {
            return getThirdPartyIntegrationConfigs("sportsData");
        }

        private void prepareBaseData(JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("mobileApps");
            if (jSONObjectOptJSONObject == null) {
                this.endpointsJson = jSONObject.optJSONObject("endpoints");
                this.settingsJson = jSONObject.optJSONObject("settings");
                this.upgradesJson = jSONObject.optJSONObject("upgrades");
                this.oAuthJson = jSONObject.optJSONObject("oauth").optJSONObject("android");
                this.thirdPartyIntegrationsJson = jSONObject.optJSONObject("thirdPartyIntegrations");
                this.personasJSON = jSONObject.optJSONObject("personas");
                return;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(Bus.DEFAULT_IDENTIFIER);
            this.endpointsJson = jSONObjectOptJSONObject2.optJSONObject("endpoints");
            this.settingsJson = jSONObjectOptJSONObject2.optJSONObject("settings");
            this.upgradesJson = jSONObjectOptJSONObject2.optJSONObject("upgrades");
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("oauth");
            this.oAuthJson = jSONObjectOptJSONObject3;
            if (jSONObjectOptJSONObject3 != null) {
                this.oAuthJson = jSONObjectOptJSONObject3.optJSONObject("android");
            }
            this.thirdPartyIntegrationsJson = jSONObjectOptJSONObject2.optJSONObject("thirdPartyIntegrations");
            this.personasJSON = jSONObjectOptJSONObject2.optJSONObject("personas");
            Organization.Organizations organizations = Organization.Organizations.getInstance();
            Organization organization = organizations != null ? organizations.getOrganization() : null;
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject(organization != null ? organization.getProduct() : null);
            if (jSONObjectOptJSONObject4 != null) {
                this.endpointsJson = Utils.JSON.merge(this.endpointsJson, jSONObjectOptJSONObject4.optJSONObject("endpoints"));
                this.settingsJson = Utils.JSON.merge(this.settingsJson, jSONObjectOptJSONObject4.optJSONObject("settings"));
                this.upgradesJson = Utils.JSON.merge(this.upgradesJson, jSONObjectOptJSONObject4.optJSONObject("upgrades"));
                JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject4.optJSONObject("oauth");
                if (jSONObjectOptJSONObject5 != null) {
                    this.oAuthJson = Utils.JSON.merge(this.oAuthJson, jSONObjectOptJSONObject5.optJSONObject("android"));
                }
                this.thirdPartyIntegrationsJson = Utils.JSON.merge(this.thirdPartyIntegrationsJson, jSONObjectOptJSONObject4.optJSONObject("thirdPartyIntegrations"));
                if (this.personasJSON == null) {
                    this.personasJSON = jSONObjectOptJSONObject4.optJSONObject("personas");
                }
            }
        }

        public boolean canGameHostApi() {
            if (Utils.Str.isNotEmpty(getGameHost())) {
                return getGameCenterType() == null || getGameCenterType().isEmpty() || "nfl".equalsIgnoreCase(getGameCenterType());
            }
            return false;
        }

        public boolean canSportsDataHostApi() {
            return "nba".equalsIgnoreCase(getGameCenterType());
        }

        public boolean checkPackageValidForEnvironment(String str) {
            String[] strArr = this.m_ValidPackages;
            if (strArr == null) {
                return true;
            }
            for (String str2 : strArr) {
                if (str2.equalsIgnoreCase(str)) {
                    return true;
                }
            }
            return false;
        }

        public String getAppetizeAPIKey() {
            return this.m_AppetizeAPIKey;
        }

        public String getAppetizeAPIServer() {
            return this.m_AppetizeAPIServer;
        }

        public boolean getAppetizeIsStaging() {
            return this.m_AppetizeIsStaging;
        }

        public String getApplinkBaseUrl() {
            return this.m_AppLinkBaseUrl;
        }

        public int getBackgroundStaleTime() {
            return this.m_BackgroundStaleTime;
        }

        public String getBraintreeKey() {
            return this.m_BraintreeKey;
        }

        public String getCanopyHost() {
            return this.m_CanopyHost;
        }

        public int getClientCode() {
            return this.m_ClientCode;
        }

        public String getESClusterHost() {
            return this.m_esClusterHost;
        }

        public String getEventUrl() {
            return this.m_EventUrl;
        }

        public String getEventsUrl() {
            return this.m_EventsUrl;
        }

        public String getExperienceAPIUrl() {
            return this.experienceAPIUrl;
        }

        public ExperienceConfig getExperienceConfig() {
            JSONObject thirdPartyIntegrationConfigs = getThirdPartyIntegrationConfigs(THIRD_PARTY_INTEGRATIONS_EXPERIENCE);
            if (thirdPartyIntegrationConfigs == null) {
                return null;
            }
            return ExperienceConfig.fromJson(thirdPartyIntegrationConfigs);
        }

        public String getExperienceUrl() {
            return this.m_ExperienceUrl;
        }

        public String getFanEngagementHost() {
            return this.fanEngagementHost;
        }

        public String getFreedomPayEncryptionKey() {
            JSONObject freedomPayConfig = getFreedomPayConfig();
            if (freedomPayConfig != null) {
                return freedomPayConfig.optString("encryption_key");
            }
            return null;
        }

        public String getFreedomPayKeySerialNumber() {
            JSONObject freedomPayConfig = getFreedomPayConfig();
            if (freedomPayConfig != null) {
                return freedomPayConfig.optString("key_serial_number");
            }
            return null;
        }

        public String getGameCenterType() {
            return this.m_GameCenterType;
        }

        public String getGameHost() {
            return this.m_GameHost;
        }

        public String getGameServerHost() {
            return this.gameServerHost;
        }

        public String getGameSummaryAPIVersion() {
            return this.m_GameSummaryAPIVersion;
        }

        public int getHttpStale() {
            return this.m_HttpStale;
        }

        public int getHttpStaleInVenue() {
            return this.m_HttpStaleInVenue;
        }

        public int getHttpTimeout() {
            return this.m_HttpTimeout;
        }

        public int getHttpTimeoutInVenue() {
            return this.m_HttpTimeoutInVenue;
        }

        public String getImageServerHost() {
            return this.m_ImageServerHost;
        }

        public String getIntroModeName() {
            return this.introModeName;
        }

        public String getLatestVersion() {
            return this.latestVersion;
        }

        public LiveSafeConfig getLiveSafeConfig(String str) {
            JSONObject thirdPartyIntegrationConfigs = getThirdPartyIntegrationConfigs(THIRD_PARTY_INTEGRATIONS_LIVESAFE, str);
            if (thirdPartyIntegrationConfigs == null) {
                return null;
            }
            return LiveSafeConfig.fromJson(thirdPartyIntegrationConfigs);
        }

        public LocalyticsConfig getLocalyticsConfig() {
            JSONObject thirdPartyIntegrationConfigs = getThirdPartyIntegrationConfigs(THIRD_PARTY_INTEGRATIONS_LOCALYTICS);
            if (thirdPartyIntegrationConfigs == null) {
                return null;
            }
            return LocalyticsConfig.fromJson(thirdPartyIntegrationConfigs);
        }

        public String getLogeCategoryExclude() {
            return this.m_LogeCategoryExclude;
        }

        public String getLogeUrl() {
            return this.m_LogeUrl;
        }

        public String getLotsUrl() {
            return this.m_LotsUrl;
        }

        public String getLoyaltyHost() {
            return this.m_LoyaltyHost;
        }

        public MeridianEnvironments getMeridianEnvironments() {
            return this.meridianEnvironments;
        }

        public String getMeridianUrl() {
            return this.m_MeridianUrl;
        }

        public MyxrConfig getMyxrConfig() {
            JSONObject thirdPartyIntegrationConfigs = getThirdPartyIntegrationConfigs(THIRD_PARTY_INTEGRATIONS_MYXR);
            if (thirdPartyIntegrationConfigs == null) {
                return null;
            }
            return MyxrConfig.fromJson(thirdPartyIntegrationConfigs);
        }

        public String getName() {
            return this.m_Name;
        }

        public String getNotifyHost() {
            return this.m_NotifyHost;
        }

        public String getOAuthConsumerKey() {
            return this.m_OAuthConsumerKey;
        }

        public String getOAuthConsumerSecret() {
            return this.m_OAuthConsumerSecret;
        }

        public String getParkingPassCentralKey() {
            return this.m_ParkingPassCentralKey;
        }

        public String getParkingPassPeripheralKey() {
            return this.m_ParkingPassPeripheralKey;
        }

        public String getPaulieApiHost() {
            return this.paulieApiHost;
        }

        public int getPayByPhoneDistance() {
            return this.m_PayByPhoneDistance;
        }

        public String getPaymentInstrumentType() {
            return this.m_PaymentInstrumentType;
        }

        public JSONArray getPersonasJSON() {
            return Utils.JSON.createJSONArray(this.m_PersonasJSONString);
        }

        public String getPersonasServiceHost() {
            return this.m_PersonaApiHost;
        }

        public String getPlayStoreUrl() {
            return this.m_PlayStoreUrl;
        }

        public String getPoiBaseUrl() {
            return this.m_PoiBaseUrl;
        }

        public boolean getPreventRootUserEnabled() {
            return this.m_PreventRootUserEnabled;
        }

        public String getRequiredVersion() {
            return this.m_RequiredVersion;
        }

        public String getRuhendrixHost() {
            return this.m_RuhendrixHost;
        }

        public String getSecureAccessHost() {
            return this.m_SecureAccessHost;
        }

        public String getSecureLoyaltyHost() {
            return this.m_SecureLoyaltyHost;
        }

        public String getSecurePushItApiHost() {
            return this.securePushItApiHost;
        }

        public String getSecureRuhendrixHost() {
            return this.m_SecureRuhendrixHost;
        }

        public String getSecureStubsApiHost() {
            return this.secureStubsApiHost;
        }

        public String getSecureUserHost() {
            return this.m_SecureUserHost;
        }

        public String getSkiDataAutoLoginSecretKey() {
            JSONObject thirdPartyIntegrationConfigs = getThirdPartyIntegrationConfigs("skidata", null);
            if (thirdPartyIntegrationConfigs != null) {
                return thirdPartyIntegrationConfigs.optString("skiDataAutoLoginSecretKey");
            }
            return null;
        }

        public String getSkiDataAutoLoginUrl() {
            JSONObject thirdPartyIntegrationConfigs = getThirdPartyIntegrationConfigs("skidata", null);
            if (thirdPartyIntegrationConfigs != null) {
                return thirdPartyIntegrationConfigs.optString("skiDataAutoLoginBaseUrl");
            }
            return null;
        }

        public String getSkiDataHost() {
            JSONObject thirdPartyIntegrationConfigs = getThirdPartyIntegrationConfigs("skidata", null);
            if (thirdPartyIntegrationConfigs != null) {
                return thirdPartyIntegrationConfigs.optString("skiDataHost");
            }
            return null;
        }

        public String getSkiDataPassword() {
            JSONObject thirdPartyIntegrationConfigs = getThirdPartyIntegrationConfigs("skidata", null);
            if (thirdPartyIntegrationConfigs != null) {
                return thirdPartyIntegrationConfigs.optString("skiDataPassword");
            }
            return null;
        }

        public String getSkiDataUser() {
            JSONObject thirdPartyIntegrationConfigs = getThirdPartyIntegrationConfigs("skidata", null);
            if (thirdPartyIntegrationConfigs != null) {
                return thirdPartyIntegrationConfigs.optString("skiDataUser");
            }
            return null;
        }

        public String getSkipButtonText() {
            return this.skipButtonText;
        }

        public String getSplunkHost() {
            return this.m_SplunkHost;
        }

        public int getSplunkPort() {
            return this.m_SplunkPort;
        }

        public String getStadiumHost() {
            return this.m_StadiumHost;
        }

        public long getStadiumOrdersOpenedPollInterval() {
            return this.stadiumOrdersOpenedPollInterval;
        }

        public long getStadiumOrdersPendingPollInterval() {
            return this.stadiumOrdersPendingPollInterval;
        }

        public long getStadiumOrdersSocketPollInterval() {
            return this.stadiumOrdersSocketPollInterval;
        }

        public String getSurveyHost() {
            return this.m_SurveyHost;
        }

        @Deprecated
        public String getTeamShortId() {
            JSONObject sportsDataConfig = getSportsDataConfig();
            if (sportsDataConfig == null) {
                return null;
            }
            return Utils.JSON.optString(sportsDataConfig, "teamShortId", null);
        }

        @Deprecated
        public String getTeamUuid() {
            JSONObject sportsDataConfig = getSportsDataConfig();
            if (sportsDataConfig == null) {
                return null;
            }
            return Utils.JSON.optString(sportsDataConfig, "teamUuid", null);
        }

        protected JSONObject getThirdPartyIntegrationConfigs(String str) {
            return getThirdPartyIntegrationConfigs(str, null);
        }

        public TicketmasterConfig getTicketmasterConfig(String str) {
            JSONObject thirdPartyIntegrationConfigs = getThirdPartyIntegrationConfigs(THIRD_PARTY_INTEGRATIONS_TICKETMASTER, str);
            if (thirdPartyIntegrationConfigs == null) {
                return null;
            }
            return TicketmasterConfig.fromJson(thirdPartyIntegrationConfigs);
        }

        public String getTicketsApplicationId() {
            return this.m_TicketsApplicationId;
        }

        public String getUIConfigHost() {
            return this.m_UIConfigHost;
        }

        public String getUIConfigIntro() {
            return this.m_UIConfigIntro;
        }

        public String getUIConfigMatrixHost() {
            return this.uiConfigMatrixHost;
        }

        public String getUIConfigPlatform() {
            return this.m_UIConfigPlatform;
        }

        public String getUIConfigTickets() {
            return this.m_UIConfigTickets;
        }

        public String getUiConfigRevolutionsHost() {
            return this.uiConfigRevolutionsHost;
        }

        public String getUpgrateButtonText() {
            return this.m_UpgradeButtonText;
        }

        public String getUrl() {
            return this.m_Url;
        }

        public String getUserHost() {
            return this.m_UserHost;
        }

        public String getUserLocationHost() {
            return this.m_UserLocationHost;
        }

        public String getVenueApiHost() {
            return this.m_VenueApiHost;
        }

        public int getVenueCode() {
            return this.m_VenueCode;
        }

        public String getVenueServiceHost() {
            return this.m_VenueServiceHost;
        }

        public String getVisaCheckoutApiKey() {
            return this.m_VisaCheckoutApiKey;
        }

        public String getVisaCheckoutMerchantId() {
            return this.m_VisaCheckoutMerchantId;
        }

        public String getVisaCheckoutProfileName() {
            return this.m_VisaCheckoutProfileName;
        }

        public boolean isDev() {
            String name = getName();
            return !name.isEmpty() && name.equalsIgnoreCase("dev");
        }

        public void loadData(JSONObject jSONObject) {
            if (jSONObject != null) {
                this.m_GameHost = this.endpointsJson.optString("gameHost", null);
                this.gameServerHost = this.endpointsJson.optString("gameServerHost", null);
                this.m_NotifyHost = this.endpointsJson.optString("notifyHost", null);
                this.m_StadiumHost = this.endpointsJson.optString("stadiumApiHost", null);
                this.m_RuhendrixHost = Utils.JSON.optUrl(this.endpointsJson, "ruhendrixApiHost", null);
                this.m_LoyaltyHost = this.endpointsJson.optString("loyaltyApiHost", null);
                this.m_UserHost = this.endpointsJson.optString("userApiHost", null);
                this.m_UserLocationHost = this.endpointsJson.optString("userLocationApiHost", null);
                this.m_ImageServerHost = this.endpointsJson.optString("imageServerHost", null);
                this.m_esClusterHost = this.endpointsJson.optString("esClusterHost", null);
                this.m_CanopyHost = this.endpointsJson.optString("canopyApiHost", null);
                this.m_SurveyHost = this.endpointsJson.optString("surveyApiHost", null);
                this.m_MeridianUrl = this.endpointsJson.optString("meridianUrl", null);
                this.fanEngagementHost = this.endpointsJson.optString("fanEngagementHost", null);
                this.m_SecureUserHost = this.endpointsJson.optString("secureUserApiHost", null);
                this.m_SecureAccessHost = this.endpointsJson.optString("secureAccessBaseUrl", null);
                this.secureStubsApiHost = this.endpointsJson.optString("secureStubsApiHost", null);
                this.m_SecureLoyaltyHost = this.endpointsJson.optString("secureLoyaltyApiHost", null);
                this.securePushItApiHost = this.endpointsJson.optString("securePushItApiHost", null);
                this.m_SecureRuhendrixHost = this.endpointsJson.optString("secureRuhendrixApiHost", null);
                this.paulieApiHost = this.endpointsJson.optString("paulieApiHost", null);
                this.m_SplunkHost = this.endpointsJson.optString("splunkHost", null);
                this.m_SplunkPort = this.endpointsJson.optInt("splunkPort", -1);
                this.m_ExperienceUrl = this.endpointsJson.optString("experienceUrl", null);
                this.experienceAPIUrl = this.endpointsJson.optString("experienceApiUrl", null);
                this.m_EventUrl = this.endpointsJson.optString("eventUiUrl", null);
                this.m_EventsUrl = this.endpointsJson.optString("eventsUrl", null);
                this.m_LotsUrl = this.endpointsJson.optString("lotsUrl", null);
                this.m_PoiBaseUrl = this.endpointsJson.optString("poiBaseUrl", null);
                this.m_AppLinkBaseUrl = this.endpointsJson.optString("applinkBaseUrl");
                this.m_UIConfigHost = this.endpointsJson.optString("uiConfigHost");
                this.uiConfigMatrixHost = this.endpointsJson.optString("uiConfigMatrixHost", null);
                this.uiConfigRevolutionsHost = this.endpointsJson.optString("uiConfigRevolutionsHost", null);
                this.m_VenueApiHost = this.endpointsJson.optString("venueApiHost", null);
                this.m_VenueServiceHost = this.endpointsJson.optString("venueServiceHost", null);
                this.m_PersonaApiHost = this.endpointsJson.optString("personaServiceHost", null);
                this.m_LogeUrl = this.endpointsJson.optString("logeUrl");
                this.m_GameSummaryAPIVersion = this.endpointsJson.optString("gameSummaryAPIVersion");
                this.m_GameCenterType = this.endpointsJson.optString("gameCenterType");
                String strOptString = this.endpointsJson.optString("androidUIConfigPlatform");
                this.m_UIConfigPlatform = strOptString;
                if (TextUtils.isEmpty(strOptString)) {
                    this.m_UIConfigPlatform = this.endpointsJson.optString("m_UIConfigPlatform");
                }
                this.introModeName = this.settingsJson.optString("introModeName", null);
                setVenueCode(this.settingsJson.optInt("venueCode", 1));
                setClientCode(this.settingsJson.optInt("clientCode", 1));
                this.m_HttpStale = this.settingsJson.optInt("httpStale");
                this.m_HttpStaleInVenue = this.settingsJson.optInt("httpStaleInVenue");
                this.m_HttpTimeout = this.settingsJson.optInt("httpTimeout");
                this.m_HttpTimeoutInVenue = this.settingsJson.optInt("httpTimeoutInVenue");
                this.m_PreventRootUserEnabled = this.settingsJson.optBoolean("preventRootUserEnabled", false);
                this.stadiumOrdersOpenedPollInterval = this.settingsJson.optLong("stadiumOrdersOpenedPollInterval", 60L);
                this.stadiumOrdersPendingPollInterval = this.settingsJson.optLong("stadiumOrdersPendingPollInterval", 4L);
                this.stadiumOrdersSocketPollInterval = this.settingsJson.optLong("stadiumOrdersSocketPollInterval", 10L);
                this.m_UIConfigIntro = this.settingsJson.optString("uiConfigIntro", null);
                this.m_UIConfigTickets = this.settingsJson.optString("uiConfigTickets", null);
                this.m_BackgroundStaleTime = this.settingsJson.optInt("backgroundStale", 1800);
                this.m_ParkingPassPeripheralKey = this.settingsJson.optString("parkingPassPeripheralKey");
                this.m_ParkingPassCentralKey = this.settingsJson.optString("parkingPassCentralKey");
                this.m_ParkingPassNotifyCharacteristic = this.settingsJson.optString("parkingPassNotifyCharacteristic");
                this.m_ParkingPassReadCharacteristic = this.settingsJson.optString("parkingPassReadCharacteristic");
                this.m_TicketsApplicationId = this.settingsJson.optString("ticketsApplicationId");
                this.m_AppetizeAPIKey = this.settingsJson.optString("appetizeApiKey");
                this.m_AppetizeAPIServer = this.settingsJson.optString("appetizeAndroidSourceServerParam", "live_nation_android");
                this.m_AppetizeIsStaging = this.settingsJson.optBoolean("appetizeUseStaging", false);
                this.m_PayByPhoneDistance = this.settingsJson.optInt("payByPhoneDistance", -65);
                this.m_LogeCategoryExclude = this.settingsJson.optString("logeCategoryExclude");
                Object objOpt = this.settingsJson.opt("bundleIds");
                if (objOpt != null) {
                    if (objOpt instanceof JSONArray) {
                        JSONArray jSONArray = (JSONArray) objOpt;
                        this.m_ValidPackages = new String[jSONArray.length()];
                        for (int i = 0; i < jSONArray.length(); i++) {
                            this.m_ValidPackages[i] = jSONArray.optString(i);
                        }
                    } else if (objOpt instanceof String) {
                        this.m_ValidPackages = new String[]{(String) objOpt};
                    }
                }
                JSONObject jSONObject2 = this.upgradesJson;
                if (jSONObject2 != null) {
                    this.latestVersion = jSONObject2.optString("playstoreLatestVersion", null);
                    this.m_RequiredVersion = this.upgradesJson.optString("playstoreRequiredVersion", null);
                    this.m_UpgradeButtonText = this.upgradesJson.optString("playstoreButtonText", "Upgrade");
                    this.skipButtonText = this.upgradesJson.optString("playstoreSkipButtonText", "Skip");
                    this.m_PlayStoreUrl = this.upgradesJson.optString("playstoreUrl", null);
                }
                this.m_OAuthConsumerKey = this.oAuthJson.optString("consumerKey");
                this.m_OAuthConsumerSecret = this.oAuthJson.optString("consumerSecret");
                this.m_BraintreeKey = this.oAuthJson.optString("signatureMethod");
                if (this.personasJSON != null) {
                    JSONArray jSONArray2 = new JSONArray();
                    Iterator<String> itKeys = this.personasJSON.keys();
                    while (itKeys.hasNext()) {
                        try {
                            String next = itKeys.next();
                            if (this.personasJSON.get(next) instanceof JSONObject) {
                                jSONArray2.put(this.personasJSON.get(next));
                            }
                            this.m_PersonasJSONString = JSONArrayInstrumentation.toString(jSONArray2);
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                }
                JSONObject jSONObject3 = this.thirdPartyIntegrationsJson;
                if (jSONObject3 != null) {
                    Iterator<String> itKeys2 = jSONObject3.keys();
                    this.m_ThirdPartyIntegrationsJson = new HashMap();
                    while (itKeys2.hasNext()) {
                        String next2 = itKeys2.next();
                        JSONObject jSONObjectOptJSONObject = this.thirdPartyIntegrationsJson.optJSONObject(next2);
                        this.m_ThirdPartyIntegrationsJson.put(next2, jSONObjectOptJSONObject == null ? jSONObjectOptJSONObject.toString() : JSONObjectInstrumentation.toString(jSONObjectOptJSONObject));
                    }
                }
                JSONObject thirdPartyIntegrationConfigs = getThirdPartyIntegrationConfigs(THIRD_PARTY_INTEGRATIONS_VISA);
                if (thirdPartyIntegrationConfigs != null) {
                    this.m_VisaCheckoutApiKey = thirdPartyIntegrationConfigs.optString("apiKey", null);
                    this.m_VisaCheckoutMerchantId = thirdPartyIntegrationConfigs.optString("merchantId", null);
                    this.m_VisaCheckoutProfileName = thirdPartyIntegrationConfigs.optString("profileName", null);
                }
                if (this.m_Name.compareToIgnoreCase("production") != 0 && this.m_ImageServerHost != null) {
                    this.m_ImageServerHost += this.m_Name + "_";
                }
                this.meridianEnvironments = MeridianEnvironments.create(this.thirdPartyIntegrationsJson, this.settingsJson);
                this.m_PaymentInstrumentType = this.settingsJson.optString("payment_instrument_type", null);
            }
        }

        public void setClientCode(int i) {
            this.m_ClientCode = i;
        }

        public void setVenueCode(int i) {
            this.m_VenueCode = i;
        }

        protected JSONObject getThirdPartyIntegrationConfigs(String str, String str2) {
            JSONObject jSONObjectCreateJSONObject;
            Map<String, String> map = this.m_ThirdPartyIntegrationsJson;
            if (map == null) {
                return null;
            }
            JSONObject jSONObjectOptJSONObject = (str2 == null || !map.containsKey(str2) || (jSONObjectCreateJSONObject = Utils.JSON.createJSONObject(this.m_ThirdPartyIntegrationsJson.get(str2))) == null || !jSONObjectCreateJSONObject.has(str)) ? null : jSONObjectCreateJSONObject.optJSONObject(str);
            if (jSONObjectOptJSONObject != null) {
                return jSONObjectOptJSONObject;
            }
            if (this.m_ThirdPartyIntegrationsJson.containsKey(Bus.DEFAULT_IDENTIFIER)) {
                return Utils.JSON.createJSONObject(this.m_ThirdPartyIntegrationsJson.get(Bus.DEFAULT_IDENTIFIER)).optJSONObject(str);
            }
            return null;
        }
    }

    protected Environments(Application application, String str, String str2, String str3, String str4) {
        super(application);
        this.m_EnvironmentRequest = null;
        this.m_Environment = null;
        this.m_EnvironmentName = str;
        this.m_EnvironmentUrl = str2;
        this.m_KeysValue = str3;
        this.m_EnvironmentsAlg = str4;
    }

    public static void clearInstance() {
        g_Instance = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void constructEnvironment() {
        if (this.m_Environment != null) {
            MessageDispatcher.getInstance().notifyModuleForEvent("set_analytics_client_code", Integer.valueOf(this.m_Environment.getClientCode()));
        }
    }

    public static Environments getInstance() {
        return g_Instance;
    }

    public static Environments initInstance(Application application, String str, String str2, String str3, String str4) {
        Environments environments = new Environments(application, str, str2, str3, str4);
        g_Instance = environments;
        return environments;
    }

    private void loadFromStorage() {
        Object data = FileStorage.getInstance().getData(FileStorage.DataType.ENVIRONMENT);
        if (data != null) {
            Environment environment = (Environment) data;
            this.m_Environment = environment;
            if (!environment.getUrl().equals(this.m_EnvironmentUrl)) {
                this.m_Environment = null;
            }
            constructEnvironment();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateStatus() {
        if (this.m_EnvironmentRequest != null) {
            setStatus(2);
        } else if (this.m_Environment != null) {
            setStatus(3);
        } else {
            setStatus(4);
        }
    }

    public boolean canLoad() {
        String str;
        String str2 = this.m_EnvironmentName;
        return str2 != null && str2.length() > 0 && this.m_EnvironmentUrl != null && this.m_EnvironmentName.length() > 0 && (str = this.m_KeysValue) != null && str.length() > 0;
    }

    @Override // com.venuenext.vncoredata.data.DataActivity, com.venuenext.vncoredata.data.AppActivity
    public void clear() {
        super.clear();
        n<Environment> nVar = this.m_EnvironmentRequest;
        if (nVar != null) {
            nVar.cancel();
            this.m_EnvironmentRequest = null;
        }
        this.m_Environment = null;
    }

    public Environment getEnvironment() {
        return this.m_Environment;
    }

    @Override // com.venuenext.vncoredata.data.DataActivity, com.venuenext.vncoredata.data.AppActivity
    public void initFromStorage() {
        super.initFromStorage();
        if (canLoad() && !this.m_StorageSucceeded) {
            loadFromStorage();
            this.m_StorageSucceeded = this.m_Environment != null;
        }
    }

    @Override // com.venuenext.vncoredata.data.DataActivity, com.venuenext.vncoredata.data.AppActivity
    public void initOnline(boolean z) {
        super.initOnline(z);
        if (canLoad() && z && getStatus() <= 1) {
            load();
        }
    }

    public void load() {
        if (Connectivity.getInstance().isOnline() && canLoad()) {
            if (this.m_EnvironmentRequest == null) {
                Requests.StadiumRequestQueue queue = Requests.getInstance().getQueue();
                Environment.Request request = new Environment.Request(this.m_EnvironmentUrl, this.m_EnvironmentName, this.m_KeysValue, null, this.m_EnvironmentsAlg, new p.b<Environment>() { // from class: com.venuenext.vncoredata.data.Environments.1
                    public void onResponse(Environment environment) {
                        Environments.this.m_EnvironmentRequest = null;
                        if (environment != null && environment.checkPackageValidForEnvironment(Environments.this.getContext().getPackageName())) {
                            Environments.this.m_Environment = environment;
                            FileStorage.getInstance().setData(FileStorage.DataType.ENVIRONMENT, Environments.this.m_Environment);
                        }
                        if (Environments.this.m_EnvironmentRequest == null) {
                            Environments.this.constructEnvironment();
                            Environments.this.updateStatus();
                        }
                    }
                });
                this.m_EnvironmentRequest = request;
                queue.add(request);
            }
            updateStatus();
        }
    }

    @Override // com.venuenext.vncoredata.data.DataActivity, com.venuenext.vncoredata.data.AppActivity
    public void refresh() {
        super.refresh();
        load();
    }

    @Override // com.venuenext.vncoredata.data.DataActivity, com.venuenext.vncoredata.data.AppActivity
    public void reload() {
        super.reload();
        n<Environment> nVar = this.m_EnvironmentRequest;
        if (nVar != null) {
            nVar.cancel();
            this.m_EnvironmentRequest = null;
        }
    }

    public void setValues(String str, String str2, String str3) {
        this.m_EnvironmentName = str;
        this.m_EnvironmentUrl = str2;
        this.m_KeysValue = str3;
        initFromStorage();
        load();
    }
}
