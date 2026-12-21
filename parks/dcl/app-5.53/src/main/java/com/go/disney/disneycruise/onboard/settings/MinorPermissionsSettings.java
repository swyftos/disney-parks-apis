package com.go.disney.disneycruise.onboard.settings;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.go.disney.disneycruise.util.VersionUtil;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MinorPermissionsSettings.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0010\u001a\u00020\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/go/disney/disneycruise/onboard/settings/MinorPermissionsSettings;", "", "remoteConfig", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "gtmConfig", "Lcom/go/disney/disneycruise/settings/GtmConfig;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "<init>", "(Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;Lcom/go/disney/disneycruise/settings/GtmConfig;Lcom/disney/wdpro/commons/ParkAppConfiguration;)V", "getRemoteConfig", "()Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "getGtmConfig", "()Lcom/go/disney/disneycruise/settings/GtmConfig;", "getParkAppConfiguration", "()Lcom/disney/wdpro/commons/ParkAppConfiguration;", "isMinorPermissionFeatureEnabled", "", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class MinorPermissionsSettings {
    private final GtmConfig gtmConfig;
    private final ParkAppConfiguration parkAppConfiguration;
    private final RemoteConfig remoteConfig;

    @Inject
    public MinorPermissionsSettings(RemoteConfig remoteConfig, GtmConfig gtmConfig, ParkAppConfiguration parkAppConfiguration) {
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        Intrinsics.checkNotNullParameter(gtmConfig, "gtmConfig");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        this.remoteConfig = remoteConfig;
        this.gtmConfig = gtmConfig;
        this.parkAppConfiguration = parkAppConfiguration;
    }

    public final RemoteConfig getRemoteConfig() {
        return this.remoteConfig;
    }

    public final GtmConfig getGtmConfig() {
        return this.gtmConfig;
    }

    public final ParkAppConfiguration getParkAppConfiguration() {
        return this.parkAppConfiguration;
    }

    public final boolean isMinorPermissionFeatureEnabled() {
        String minorPermissionMinVersion;
        if (this.gtmConfig.isMinorPermissionToggleOverride()) {
            return true;
        }
        return this.remoteConfig.isMinorPermissionToggleEnabled() && (minorPermissionMinVersion = this.remoteConfig.getMinorPermissionMinVersion()) != null && minorPermissionMinVersion.length() != 0 && VersionUtil.compareVersion(this.parkAppConfiguration.getAppVersionName(), this.remoteConfig.getMinorPermissionMinVersion()) <= 0;
    }
}
