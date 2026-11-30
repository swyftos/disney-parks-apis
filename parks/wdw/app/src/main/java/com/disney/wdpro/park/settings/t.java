package com.disney.wdpro.park.settings;

import com.disney.wdpro.commons.config.model.RemoteConfigEnvironment;
import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.httpclient.authentication.AuthEnvironment;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes22.dex */
@Instrumented
public class t implements ProfileEnvironment, AuthEnvironment, FacilityEnvironment, RemoteConfigEnvironment, com.disney.wdpro.commons.j, com.disney.wdpro.dash.couchbase.j, i40.b, com.disney.wdpro.park.adobe.a, com.disney.wdpro.park.braze.b, i40.d, com.disney.wdpro.park.hubcampaign.c0, i40.a, p60.c, com.disney.wdpro.park.deeplink.h, com.disney.wdpro.park.linking.e, com.disney.wdpro.park.onetrust.c {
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

    public String A() {
        return this.syncGatewayUser;
    }

    @Override // com.disney.wdpro.park.braze.b
    public String B() {
        return this.appBoyFCMSenderID;
    }

    @Override // i40.b
    public String D() {
        return this.personalizationsBaseUrl;
    }

    protected String E(String str) {
        if (str == null) {
            return null;
        }
        return str.replace("{locale}", this.disneyLocale.f());
    }

    protected String F(String str) {
        if (str == null) {
            return null;
        }
        return str.replace("{locale}", this.disneyLocale.f().replace("/", ""));
    }

    public String G() {
        return this.akamaiBaseUrl;
    }

    public com.disney.wdpro.commons.i18n.a H() {
        return this.disneyLocale;
    }

    @NotNull
    public String I() {
        String str = this.launchDarklyMobileKey;
        return str != null ? str : "";
    }

    public String J() {
        return this.remoteConfigurationPreloadedPath;
    }

    public String a() {
        return this.reachabilityUrl;
    }

    @Override // com.disney.wdpro.park.onetrust.c
    public String b() {
        return this.oneTrustGraphqlUrl;
    }

    @Override // com.disney.wdpro.park.adobe.a
    public String d() {
        return this.analyticsEnvironmentFileID;
    }

    @Override // i40.a
    public String e() {
        return this.zendeskHost;
    }

    public String f() {
        return this.semiPrivateSyncGatewayUrl;
    }

    public String getApimExpandServiceUrl() {
        return this.apimExpandServiceUrl;
    }

    public String getApimServiceBaseUrl() {
        return this.apimServiceBaseUrl;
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

    public String getChargeAccountWebvanUrl() {
        return this.chargeAccountWebvanUrl;
    }

    public String getDiscoverySearchServiceUrl() {
        return this.discoverySearchServiceUrl;
    }

    public String getDomain() {
        return this.domain;
    }

    public String getGamAssemblyServiceUrl() {
        return this.gamAssemblyServiceUrl;
    }

    public String getGrxUrl() {
        return this.grxUrl;
    }

    public String getLanguageCode() {
        return this.languageCode;
    }

    public String getMenuUrl() {
        return this.serviceMenuUrl;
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

    public String getOneViewEnv() {
        return this.oneViewEnv;
    }

    public String getPreferenceUrl() {
        return this.preferencesServiceUrl;
    }

    public String getProfileServiceBaseUrl() {
        return this.profileServiceBaseUrl;
    }

    public String getProfileServicesGamUrl() {
        return this.profileServicesGamUrl;
    }

    public String getRegisterURL() {
        return this.registerURL;
    }

    public String getRemoteConfigurationUrl() {
        return this.remoteConfigurationUrl;
    }

    public String getSearchServiceUrl() {
        return this.searchServiceUrl;
    }

    public String getServiceBaseUrl() {
        return this.serviceBaseUrl;
    }

    public String getSite() {
        return "dlr";
    }

    public String getWebBaseUrl() {
        return this.webBaseUrl;
    }

    public String getXbmsServiceUrl() {
        return this.xbmsServiceUrl;
    }

    @Override // com.disney.wdpro.park.deeplink.h
    public String h() {
        return this.branchIoKey;
    }

    public String i() {
        return this.privateSessionUrl;
    }

    @Override // com.disney.wdpro.park.hubcampaign.c0
    @NotNull
    public String j() {
        return this.hubPreferenceEnvironment;
    }

    public String l() {
        return this.syncGatewayDBSuffix;
    }

    @Override // com.disney.wdpro.park.braze.b
    public String m() {
        return this.appBoyApiKey;
    }

    public String n() {
        return this.mobileNotificationServiceBaseUrl;
    }

    @Override // com.disney.wdpro.park.linking.e
    public String p() {
        return this.gamEntitlementUrl;
    }

    @Override // i40.d
    public String r() {
        return this.healthPreferenceId;
    }

    @Override // com.disney.wdpro.park.deeplink.h
    public String s() {
        return this.branchIoTestKey;
    }

    public String toString() {
        Gson gsonCreate = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("\n");
        sb.append(gsonCreate == null ? gsonCreate.toJson(this) : GsonInstrumentation.toJson(gsonCreate, this));
        return sb.toString();
    }

    @Override // i40.d
    public String u() {
        return this.googleMapPreferenceId;
    }

    public String v() {
        return this.semiPrivateSyncGatewayPass;
    }

    public String w() {
        return this.privateSyncGatewayUrl;
    }

    public String x() {
        return this.semiPrivateSyncGatewayUser;
    }

    public String y() {
        return this.syncGatewayPass;
    }

    public String z() {
        return this.syncGatewayUrl;
    }
}
