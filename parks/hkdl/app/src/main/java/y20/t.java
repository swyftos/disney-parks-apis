package y20;

import com.disney.wdpro.commons.config.model.RemoteConfigEnvironment;
import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.httpclient.authentication.AuthEnvironment;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Instrumented
public class t implements ProfileEnvironment, AuthEnvironment, FacilityEnvironment, RemoteConfigEnvironment, com.disney.wdpro.commons.j, ep.j, z10.b, a10.a, c10.b, z10.c, com.disney.wdpro.park.hubcampaign.b0, z10.a, t60.c, v10.h, l20.e, x20.c {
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
    private so.a disneyLocale;
    private String domain;
    private String gamAssemblyServiceUrl;
    private String gamEntitlementUrl;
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

    public t(so.a aVar) {
        this.disneyLocale = aVar;
    }

    @Override // x20.c
    public String a() {
        return this.oneTrustGraphqlUrl;
    }

    @Override // a10.a
    public String b() {
        return this.analyticsEnvironmentFileID;
    }

    @Override // z10.a
    public String c() {
        return this.zendeskHost;
    }

    @Override // v10.h
    public String d() {
        return this.branchIoKey;
    }

    @Override // com.disney.wdpro.park.hubcampaign.b0
    public String e() {
        return this.hubPreferenceEnvironment;
    }

    @Override // c10.b
    public String f() {
        return this.appBoyApiKey;
    }

    public String g() {
        return this.mobileNotificationServiceBaseUrl;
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

    @Override // l20.e
    public String h() {
        return this.gamEntitlementUrl;
    }

    @Override // z10.c
    public String i() {
        return this.healthPreferenceId;
    }

    @Override // v10.h
    public String j() {
        return this.branchIoTestKey;
    }

    @Override // c10.b
    public String k() {
        return this.appBoyFCMSenderID;
    }

    @Override // z10.b
    public String l() {
        return this.personalizationsBaseUrl;
    }

    public String m() {
        return this.akamaiBaseUrl;
    }

    public so.a n() {
        return this.disneyLocale;
    }

    public String o() {
        String str = this.launchDarklyMobileKey;
        return str != null ? str : "";
    }

    public String p() {
        return this.remoteConfigurationPreloadedPath;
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
