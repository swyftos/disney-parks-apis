package com.go.disney.disneycruise.athome.profile.settings;

import com.disney.wdpro.httpclient.authentication.AuthEnvironment;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SettingsBackedEnvironment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Singleton
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0002J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/athome/profile/settings/SettingsBackedAuthEnvironment;", "Lcom/disney/wdpro/httpclient/authentication/AuthEnvironment;", "settings", "Lcom/go/disney/disneycruise/athome/profile/settings/Settings;", "<init>", "(Lcom/go/disney/disneycruise/athome/profile/settings/Settings;)V", "live", "Lcom/go/disney/disneycruise/athome/profile/settings/Environment;", "getAuthzClientId", "", "getAuthzServiceUrl", "getProfileServiceBaseUrl", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class SettingsBackedAuthEnvironment implements AuthEnvironment {
    public static final int $stable = 8;
    private final Settings settings;

    @Inject
    public SettingsBackedAuthEnvironment(Settings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        this.settings = settings;
    }

    private final Environment live() {
        Environment environment = this.settings.getEnvironment();
        Intrinsics.checkNotNullExpressionValue(environment, "getEnvironment(...)");
        return environment;
    }

    public String getAuthzClientId() {
        String authzClientId = live().getAuthzClientId();
        return authzClientId == null ? "" : authzClientId;
    }

    public String getAuthzServiceUrl() {
        String authzServiceUrl = live().getAuthzServiceUrl();
        Intrinsics.checkNotNullExpressionValue(authzServiceUrl, "getAuthzServiceUrl(...)");
        return authzServiceUrl;
    }

    public String getProfileServiceBaseUrl() {
        String profileServiceBaseUrl = live().getProfileServiceBaseUrl();
        return profileServiceBaseUrl == null ? "" : profileServiceBaseUrl;
    }
}
