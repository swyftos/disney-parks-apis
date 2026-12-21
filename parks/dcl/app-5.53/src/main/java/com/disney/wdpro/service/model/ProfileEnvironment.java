package com.disney.wdpro.service.model;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;

/* JADX INFO: compiled from: ProfileEnvironment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b%\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0014\u0010\n\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005R\u0014\u0010\f\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0005R\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0005R\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0005R\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0005R\u0014\u0010\u0014\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0005R\u0014\u0010\u0016\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0005R\u0014\u0010\u0018\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0005R\u0014\u0010\u001a\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0005R\u0014\u0010\u001c\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0005R\u0014\u0010\u001e\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0005R\u0014\u0010 \u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u0005R\u0014\u0010\"\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u0005R\u0014\u0010$\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u0005R\u0014\u0010&\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\u0005¨\u0006("}, d2 = {"Lcom/disney/wdpro/service/model/ProfileEnvironment;", "", "apimExpandServiceUrl", "", "getApimExpandServiceUrl", "()Ljava/lang/String;", "apimServiceBaseUrl", "getApimServiceBaseUrl", "assemblyServiceUrl", "getAssemblyServiceUrl", "authzClientId", "getAuthzClientId", "chargeAccountWebvanUrl", "getChargeAccountWebvanUrl", "domain", "getDomain", "gamAssemblyServiceUrl", "getGamAssemblyServiceUrl", "grxUrl", "getGrxUrl", "languageCode", "getLanguageCode", "oneIdClientId", "getOneIdClientId", "oneIdCssOverrideUrl", "getOneIdCssOverrideUrl", "oneIdEnv", "getOneIdEnv", "oneViewEnv", "getOneViewEnv", "profileServiceBaseUrl", "getProfileServiceBaseUrl", "registerURL", "getRegisterURL", "serviceBaseUrl", "getServiceBaseUrl", "site", "getSite", "xbmsServiceUrl", "getXbmsServiceUrl", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface ProfileEnvironment {
    String getApimExpandServiceUrl();

    String getApimServiceBaseUrl();

    String getAssemblyServiceUrl();

    String getAuthzClientId();

    String getChargeAccountWebvanUrl();

    String getDomain();

    String getGamAssemblyServiceUrl();

    String getGrxUrl();

    String getLanguageCode();

    String getOneIdClientId();

    String getOneIdCssOverrideUrl();

    String getOneIdEnv();

    String getOneViewEnv();

    String getProfileServiceBaseUrl();

    String getRegisterURL();

    String getServiceBaseUrl();

    String getSite();

    String getXbmsServiceUrl();
}
