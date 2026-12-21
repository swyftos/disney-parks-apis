package com.go.disney.disneycruise.athome.profile.settings;

import com.disney.wdpro.service.model.ProfileEnvironment;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.vendomatic.ConfigValueConstants;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SettingsBackedEnvironment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Singleton
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b%\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\u0004\u0018\u00010\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\f\u001a\u0004\u0018\u00010\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000bR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000bR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000bR\u0016\u0010\u0014\u001a\u0004\u0018\u00010\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000bR\u0016\u0010\u0016\u001a\u0004\u0018\u00010\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000bR\u0016\u0010\u0018\u001a\u0004\u0018\u00010\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000bR\u0016\u0010\u001a\u001a\u0004\u0018\u00010\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u000bR\u0016\u0010\u001c\u001a\u0004\u0018\u00010\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u000bR\u0016\u0010\u001e\u001a\u0004\u0018\u00010\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u000bR\u0016\u0010 \u001a\u0004\u0018\u00010\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u000bR\u0016\u0010\"\u001a\u0004\u0018\u00010\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u000bR\u0016\u0010$\u001a\u0004\u0018\u00010\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u000bR\u0016\u0010&\u001a\u0004\u0018\u00010\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\u000bR\u0016\u0010(\u001a\u0004\u0018\u00010\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\u000bR\u0016\u0010*\u001a\u0004\u0018\u00010\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\u000bR\u0016\u0010,\u001a\u0004\u0018\u00010\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010\u000b¨\u0006."}, d2 = {"Lcom/go/disney/disneycruise/athome/profile/settings/SettingsBackedEnvironment;", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "settings", "Lcom/go/disney/disneycruise/athome/profile/settings/Settings;", "<init>", "(Lcom/go/disney/disneycruise/athome/profile/settings/Settings;)V", "live", "Lcom/go/disney/disneycruise/athome/profile/settings/Environment;", "apimExpandServiceUrl", "", "getApimExpandServiceUrl", "()Ljava/lang/String;", "assemblyServiceUrl", "getAssemblyServiceUrl", "xbmsServiceUrl", "getXbmsServiceUrl", "gamAssemblyServiceUrl", "getGamAssemblyServiceUrl", "grxUrl", "getGrxUrl", "profileServiceBaseUrl", "getProfileServiceBaseUrl", ConfigValueConstants.SERVICE_BASE_URL, "getServiceBaseUrl", ConfigValueConstants.LANGUAGE_CODE, "getLanguageCode", "site", "getSite", "authzClientId", "getAuthzClientId", "oneIdEnv", "getOneIdEnv", "oneIdClientId", "getOneIdClientId", "oneIdCssOverrideUrl", "getOneIdCssOverrideUrl", "domain", "getDomain", "oneViewEnv", "getOneViewEnv", "apimServiceBaseUrl", "getApimServiceBaseUrl", "registerURL", "getRegisterURL", "chargeAccountWebvanUrl", "getChargeAccountWebvanUrl", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class SettingsBackedEnvironment implements ProfileEnvironment {
    public static final int $stable = 8;
    private final Settings settings;

    @Inject
    public SettingsBackedEnvironment(Settings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        this.settings = settings;
    }

    private final Environment live() {
        Environment environment = this.settings.getEnvironment();
        Intrinsics.checkNotNullExpressionValue(environment, "getEnvironment(...)");
        return environment;
    }

    public String getApimExpandServiceUrl() {
        return live().getApimExpandServiceUrl();
    }

    public String getAssemblyServiceUrl() {
        return live().getAssemblyServiceUrl();
    }

    public String getXbmsServiceUrl() {
        return live().getXbmsServiceUrl();
    }

    public String getGamAssemblyServiceUrl() {
        return live().getGamAssemblyServiceUrl();
    }

    public String getGrxUrl() {
        return live().getGrxUrl();
    }

    public String getProfileServiceBaseUrl() {
        return live().getProfileServiceBaseUrl();
    }

    public String getServiceBaseUrl() {
        return live().getServiceBaseUrl();
    }

    public String getLanguageCode() {
        return live().getLanguageCode();
    }

    public String getSite() {
        return live().getSite();
    }

    public String getAuthzClientId() {
        return live().getAuthzClientId();
    }

    public String getOneIdEnv() {
        return live().getOneIdEnv();
    }

    public String getOneIdClientId() {
        return live().getOneIdClientId();
    }

    public String getOneIdCssOverrideUrl() {
        return live().getOneIdCssOverrideUrl();
    }

    public String getDomain() {
        return live().getDomain();
    }

    public String getOneViewEnv() {
        return live().getOneViewEnv();
    }

    public String getApimServiceBaseUrl() {
        return live().getApimServiceBaseUrl();
    }

    public String getRegisterURL() {
        return live().getRegisterURL();
    }

    public String getChargeAccountWebvanUrl() {
        return live().getChargeAccountWebvanUrl();
    }
}
