package com.disney.wdpro.park.settings;

import com.disney.wdpro.commons.config.model.RemoteConfigEnvironment;
import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Instrumented
public class t implements ProfileEnvironment, com.disney.wdpro.httpclient.authentication.b, FacilityEnvironment, RemoteConfigEnvironment, com.disney.wdpro.commons.j, com.disney.wdpro.dash.couchbase.j, u30.b, com.disney.wdpro.park.adobe.a, com.disney.wdpro.park.braze.b, u30.d, com.disney.wdpro.park.hubcampaign.c0, u30.a, d60.c, com.disney.wdpro.park.deeplink.h, com.disney.wdpro.park.linking.e, com.disney.wdpro.park.onetrust.c {
    private String akamaiBaseUrl;
    private String analyticsEnvironmentFileID;
    private String apimExpandServiceUrl;
    private String apimServiceBaseUrl;
    private String appBoyApiKey;
    private String appBoyFCMSenderID;
    private String assemblyServiceUrl;
    private String authzClientId;
    private String authzServiceUrl;
    private String branchIoKey;
    private String branchIoTestKey;
    private String chargeAccountWebvanUrl;
    private String discoverySearchServiceUrl;
    private com.disney.wdpro.commons.i18n.a disneyLocale;
    private String domain;
    private String gamAssemblyServiceUrl;
    private String gamEntitlementUrl;
    private String googleMapPreferenceId;
    private String grxUrl;
    private String healthPreferenceId;
    private String hubPreferenceEnvironment;
    private String languageCode;
    private String launchDarklyMobileKey;
    private String mobileNotificationServiceBaseUrl;
    private String oneIdClientId;
    private String oneIdCssOverrideUrl;
    private String oneIdEnv;
    private String oneTrustGraphqlUrl;
    private String oneViewEnv;
    private String personalizationsBaseUrl;
    private String preferencesServiceUrl;
    private String privateSessionUrl;
    private String privateSyncGatewayUrl;
    private String profileServiceBaseUrl;
    private String profileServicesGamUrl;
    private String reachabilityUrl;
    private String registerURL;
    private String remoteConfigurationPreloadedPath;
    private String remoteConfigurationUrl;
    private String searchServiceUrl;
    private String semiPrivateSyncGatewayPass;
    private String semiPrivateSyncGatewayUrl;
    private String semiPrivateSyncGatewayUser;
    private String serviceBaseUrl;
    private String serviceMenuUrl;
    private String syncGatewayDBSuffix;
    private String syncGatewayPass;
    private String syncGatewayUrl;
    private String syncGatewayUser;
    private String webBaseUrl;
    private String xbmsServiceUrl;
    private String zendeskHost;

    public t(com.disney.wdpro.commons.i18n.a aVar) {
        this.disneyLocale = aVar;
    }

    protected String formatHybridUrlWithDisneyLocale(String str) {
        if (str == null) {
            return null;
        }
        return str.replace("{locale}", this.disneyLocale.f());
    }

    protected String formatHybridUrlWithDisneyLocaleParameter(String str) {
        if (str == null) {
            return null;
        }
        return str.replace("{locale}", this.disneyLocale.f().replace("/", ""));
    }

    public String getAkamaiBaseUrl() {
        return this.akamaiBaseUrl;
    }

    @Override // com.disney.wdpro.park.adobe.a
    public String getAnalyticsEnvironmentFileId() {
        return this.analyticsEnvironmentFileID;
    }

    public String getApimExpandServiceUrl() {
        return this.apimExpandServiceUrl;
    }

    public String getApimServiceBaseUrl() {
        return this.apimServiceBaseUrl;
    }

    @Override // com.disney.wdpro.park.braze.b
    public String getAppBoyApiKey() {
        return this.appBoyApiKey;
    }

    @Override // com.disney.wdpro.park.braze.b
    public String getAppBoyFCMSenderID() {
        return this.appBoyFCMSenderID;
    }

    public String getAssemblyServiceUrl() {
        return this.assemblyServiceUrl;
    }

    public String getAuthzClientId() {
        return this.authzClientId;
    }

    public String getAuthzServiceUrl() {
        return this.authzServiceUrl;
    }

    @Override // com.disney.wdpro.park.deeplink.h
    public String getBranchIoKey() {
        return this.branchIoKey;
    }

    @Override // com.disney.wdpro.park.deeplink.h
    public String getBranchIoTestKey() {
        return this.branchIoTestKey;
    }

    public String getChargeAccountWebvanUrl() {
        return this.chargeAccountWebvanUrl;
    }

    public String getDiscoverySearchServiceUrl() {
        return this.discoverySearchServiceUrl;
    }

    public com.disney.wdpro.commons.i18n.a getDisneyLocale() {
        return this.disneyLocale;
    }

    public String getDomain() {
        return this.domain;
    }

    public String getGamAssemblyServiceUrl() {
        return this.gamAssemblyServiceUrl;
    }

    @Override // com.disney.wdpro.park.linking.e
    public String getGamEntitlementUrl() {
        return this.gamEntitlementUrl;
    }

    @Override // u30.d
    public String getGoogleMapPreferenceId() {
        return this.googleMapPreferenceId;
    }

    public String getGrxUrl() {
        return this.grxUrl;
    }

    @Override // u30.d
    public String getHealthPreferenceId() {
        return this.healthPreferenceId;
    }

    @Override // com.disney.wdpro.park.hubcampaign.c0
    @NotNull
    public String getHubPreferenceEnvironment() {
        return this.hubPreferenceEnvironment;
    }

    public String getLanguageCode() {
        return this.languageCode;
    }

    @NotNull
    public String getLaunchDarklyMobileKey() {
        String str = this.launchDarklyMobileKey;
        return str != null ? str : "";
    }

    public String getMenuUrl() {
        return this.serviceMenuUrl;
    }

    public String getMobileNotificationServiceBaseUrl() {
        return this.mobileNotificationServiceBaseUrl;
    }

    public String getOneIdClientId() {
        return this.oneIdClientId;
    }

    public String getOneIdCssOverrideUrl() {
        return this.oneIdCssOverrideUrl;
    }

    public String getOneIdEnv() {
        return this.oneIdEnv;
    }

    @Override // com.disney.wdpro.park.onetrust.c
    public String getOneTrustGraphqlUrl() {
        return this.oneTrustGraphqlUrl;
    }

    public String getOneViewEnv() {
        return this.oneViewEnv;
    }

    @Override // u30.b
    public String getPersonalizationsBaseUrl() {
        return this.personalizationsBaseUrl;
    }

    public String getPreferenceUrl() {
        return this.preferencesServiceUrl;
    }

    public String getPrivateSessionUrl() {
        return this.privateSessionUrl;
    }

    public String getPrivateSyncGatewayUrl() {
        return this.privateSyncGatewayUrl;
    }

    public String getProfileServiceBaseUrl() {
        return this.profileServiceBaseUrl;
    }

    public String getProfileServicesGamUrl() {
        return this.profileServicesGamUrl;
    }

    public String getReachabilityUrl() {
        return this.reachabilityUrl;
    }

    public String getRegisterURL() {
        return this.registerURL;
    }

    public String getRemoteConfigurationPreloadedPath() {
        return this.remoteConfigurationPreloadedPath;
    }

    public String getRemoteConfigurationUrl() {
        return this.remoteConfigurationUrl;
    }

    public String getSearchServiceUrl() {
        return this.searchServiceUrl;
    }

    public String getSemiPrivateSyncGatewayPass() {
        return this.semiPrivateSyncGatewayPass;
    }

    public String getSemiPrivateSyncGatewayUrl() {
        return this.semiPrivateSyncGatewayUrl;
    }

    public String getSemiPrivateSyncGatewayUser() {
        return this.semiPrivateSyncGatewayUser;
    }

    public String getServiceBaseUrl() {
        return this.serviceBaseUrl;
    }

    public String getSite() {
        return "dlr";
    }

    public String getSyncGatewayDBSuffix() {
        return this.syncGatewayDBSuffix;
    }

    public String getSyncGatewayPass() {
        return this.syncGatewayPass;
    }

    public String getSyncGatewayUrl() {
        return this.syncGatewayUrl;
    }

    public String getSyncGatewayUser() {
        return this.syncGatewayUser;
    }

    public String getWebBaseUrl() {
        return this.webBaseUrl;
    }

    public String getXbmsServiceUrl() {
        return this.xbmsServiceUrl;
    }

    @Override // u30.a
    public String getZendeskHost() {
        return this.zendeskHost;
    }

    public String toString() {
        Gson gsonCreate = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("\n");
        sb.append(gsonCreate == null ? gsonCreate.toJson(this) : GsonInstrumentation.toJson(gsonCreate, this));
        return sb.toString();
    }
}
