package com.go.disney.disneycruise.athome.profile.settings;

import com.disney.wdpro.commons.CommonsEnvironment;
import com.disney.wdpro.commons.config.model.RemoteConfigEnvironment;
import com.disney.wdpro.httpclient.authentication.AuthEnvironment;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.go.disney.disneycruise.athome.um.UmEnvironment;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class Environment implements ProfileEnvironment, AuthEnvironment, CommonsEnvironment, RemoteConfigEnvironment, UmEnvironment {
    private String affiliateId;
    private String apimExpandServiceUrl;
    private String apimServiceBaseUrl;
    private String assemblyServiceUrl;
    private String authTokenUrl;
    private String authzClientId;
    private String authzServiceUrl;
    private String chargeAccountWebvanUrl;
    private String configurationBaseUrl;
    private String domain;
    private String gamAssemblyServiceUrl;
    private String grxUrl;
    private String languageCode;
    private String oneIdClientId;
    private String oneIdCssOverrideUrl;
    private String oneIdEnv;
    private String oneViewEnv;
    private String profileServiceBaseUrl;
    private String registerURL;
    private String remoteConfigurationUrl;
    private String remoteErrorConfigurationUrl;
    private String serviceBaseUrl;
    private String umAppId;
    private String umAuthServiceUrl;
    private String umBaseServiceUrl;
    private String umClientId;
    private String umClientSecret;
    private String xbmsServiceUrl;

    public /* bridge */ /* synthetic */ String getReachabilityUrl() {
        return super.getReachabilityUrl();
    }

    public /* bridge */ /* synthetic */ String getWebBaseUrl() {
        return super.getWebBaseUrl();
    }

    Environment(Environment env) {
        this.languageCode = env.getLanguageCode();
        this.affiliateId = env.getAffiliateId();
        this.authzClientId = env.getAuthzClientId();
        this.serviceBaseUrl = env.getServiceBaseUrl();
        this.profileServiceBaseUrl = env.getProfileServiceBaseUrl();
        this.apimExpandServiceUrl = env.getApimExpandServiceUrl();
        this.assemblyServiceUrl = env.getAssemblyServiceUrl();
        this.gamAssemblyServiceUrl = env.getGamAssemblyServiceUrl();
        this.xbmsServiceUrl = env.getXbmsServiceUrl();
        this.chargeAccountWebvanUrl = env.getChargeAccountWebvanUrl();
        this.grxUrl = env.getGrxUrl();
        this.authzServiceUrl = env.getAuthzServiceUrl();
        this.domain = env.getDomain();
        this.oneViewEnv = env.getOneViewEnv();
        this.apimServiceBaseUrl = env.getApimServiceBaseUrl();
        this.registerURL = env.registerURL;
        this.remoteConfigurationUrl = env.getRemoteConfigurationUrl();
        this.remoteErrorConfigurationUrl = env.getRemoteErrorConfigurationUrl();
        this.oneIdEnv = env.getOneIdEnv();
        this.oneIdClientId = env.getOneIdClientId();
        this.oneIdCssOverrideUrl = env.getOneIdCssOverrideUrl();
        this.umClientId = env.umClientId;
        this.umClientSecret = env.umClientSecret;
        this.umAppId = env.umAppId;
        this.umAuthServiceUrl = env.umAuthServiceUrl;
        this.umBaseServiceUrl = env.umBaseServiceUrl;
        this.authTokenUrl = env.getAuthTokenUrl();
        this.configurationBaseUrl = env.getConfigurationBaseUrl();
    }

    public String getLanguageCode() {
        return this.languageCode;
    }

    private String getAffiliateId() {
        return this.affiliateId;
    }

    public String getDomain() {
        return this.domain;
    }

    public String getSite() {
        return "dlr";
    }

    public String getAuthzClientId() {
        return this.authzClientId;
    }

    public String getOneIdEnv() {
        return this.oneIdEnv;
    }

    public String getOneIdClientId() {
        return this.oneIdClientId;
    }

    public String getOneIdCssOverrideUrl() {
        return this.oneIdCssOverrideUrl;
    }

    public String getRemoteConfigurationUrl() {
        return this.remoteConfigurationUrl;
    }

    public String getServiceBaseUrl() {
        return this.serviceBaseUrl;
    }

    public String getApimExpandServiceUrl() {
        return this.apimExpandServiceUrl;
    }

    public String getAssemblyServiceUrl() {
        return this.assemblyServiceUrl;
    }

    public String getXbmsServiceUrl() {
        return this.xbmsServiceUrl;
    }

    public String getGamAssemblyServiceUrl() {
        return this.gamAssemblyServiceUrl;
    }

    public String getChargeAccountWebvanUrl() {
        return this.chargeAccountWebvanUrl;
    }

    public String getGrxUrl() {
        return this.grxUrl;
    }

    public String getProfileServiceBaseUrl() {
        return this.profileServiceBaseUrl;
    }

    public String getAuthzServiceUrl() {
        return this.authzServiceUrl;
    }

    public String getOneViewEnv() {
        return this.oneViewEnv;
    }

    public String getApimServiceBaseUrl() {
        return this.apimServiceBaseUrl;
    }

    public String getRegisterURL() {
        return this.registerURL;
    }

    public String getRemoteErrorConfigurationUrl() {
        return this.remoteErrorConfigurationUrl;
    }

    @Override // com.go.disney.disneycruise.athome.um.UmEnvironment
    public String getUmClientId() {
        return this.umClientId;
    }

    @Override // com.go.disney.disneycruise.athome.um.UmEnvironment
    public String getUmClientSecret() {
        return this.umClientSecret;
    }

    @Override // com.go.disney.disneycruise.athome.um.UmEnvironment
    public String getBaseServiceUrl() {
        return this.umBaseServiceUrl;
    }

    @Override // com.go.disney.disneycruise.athome.um.UmEnvironment
    public String getAuthServiceUrl() {
        return this.umAuthServiceUrl;
    }

    @Override // com.go.disney.disneycruise.athome.um.UmEnvironment
    public String getUmAppId() {
        return this.umAppId;
    }

    public String getAuthTokenUrl() {
        return this.authTokenUrl;
    }

    public String getConfigurationBaseUrl() {
        return this.configurationBaseUrl;
    }
}
