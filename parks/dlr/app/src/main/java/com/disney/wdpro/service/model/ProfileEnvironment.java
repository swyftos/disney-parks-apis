package com.disney.wdpro.service.model;

import com.disney.wdpro.service.business.APIConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b'\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0014\u0010\n\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005R\u0014\u0010\f\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0005R\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0005R\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0005R\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0005R\u0014\u0010\u0014\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0005R\u0014\u0010\u0016\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0005R\u0014\u0010\u0018\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0005R\u0014\u0010\u001a\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0005R\u0014\u0010\u001c\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0005R\u0014\u0010\u001e\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0005R\u0014\u0010 \u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u0005R\u0014\u0010\"\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u0005R\u0014\u0010$\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u0005R\u0014\u0010&\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\u0005R\u0014\u0010(\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\u0005¨\u0006*À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/service/model/ProfileEnvironment;", "", "apimExpandServiceUrl", "", "getApimExpandServiceUrl", "()Ljava/lang/String;", "assemblyServiceUrl", "getAssemblyServiceUrl", "xbmsServiceUrl", "getXbmsServiceUrl", "gamAssemblyServiceUrl", "getGamAssemblyServiceUrl", "grxUrl", "getGrxUrl", "profileServiceBaseUrl", "getProfileServiceBaseUrl", "serviceBaseUrl", "getServiceBaseUrl", "languageCode", "getLanguageCode", APIConstants.UrlParams.SITE, "getSite", "authzClientId", "getAuthzClientId", "oneIdEnv", "getOneIdEnv", "oneIdClientId", "getOneIdClientId", "oneIdCssOverrideUrl", "getOneIdCssOverrideUrl", "domain", "getDomain", "oneViewEnv", "getOneViewEnv", "apimServiceBaseUrl", "getApimServiceBaseUrl", "registerURL", "getRegisterURL", "chargeAccountWebvanUrl", "getChargeAccountWebvanUrl", "profileServicesGamUrl", "getProfileServicesGamUrl", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ProfileEnvironment {
    @Nullable
    String getApimExpandServiceUrl();

    @Nullable
    String getApimServiceBaseUrl();

    @Nullable
    String getAssemblyServiceUrl();

    @Nullable
    String getAuthzClientId();

    @Nullable
    String getChargeAccountWebvanUrl();

    @Nullable
    String getDomain();

    @Nullable
    String getGamAssemblyServiceUrl();

    @Nullable
    String getGrxUrl();

    @Nullable
    String getLanguageCode();

    @Nullable
    String getOneIdClientId();

    @Nullable
    String getOneIdCssOverrideUrl();

    @Nullable
    String getOneIdEnv();

    @Nullable
    String getOneViewEnv();

    @Nullable
    String getProfileServiceBaseUrl();

    @Nullable
    String getProfileServicesGamUrl();

    @Nullable
    String getRegisterURL();

    @Nullable
    String getServiceBaseUrl();

    @Nullable
    String getSite();

    @Nullable
    String getXbmsServiceUrl();
}
