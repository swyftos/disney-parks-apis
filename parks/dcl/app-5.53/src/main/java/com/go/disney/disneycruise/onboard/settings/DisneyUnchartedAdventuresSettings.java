package com.go.disney.disneycruise.onboard.settings;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.util.VersionUtil;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisneyUnchartedAdventuresSettings.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/onboard/settings/DisneyUnchartedAdventuresSettings;", "", "remoteConfig", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "<init>", "(Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;Lcom/disney/wdpro/commons/ParkAppConfiguration;)V", "isDisneyUnchartedAdventuresEnabled", "", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class DisneyUnchartedAdventuresSettings {
    private final ParkAppConfiguration parkAppConfiguration;
    private final RemoteConfig remoteConfig;

    @Inject
    public DisneyUnchartedAdventuresSettings(RemoteConfig remoteConfig, ParkAppConfiguration parkAppConfiguration) {
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        this.remoteConfig = remoteConfig;
        this.parkAppConfiguration = parkAppConfiguration;
    }

    public final boolean isDisneyUnchartedAdventuresEnabled() {
        String disneyUnchartedAdventuresMinVersion = this.remoteConfig.getDisneyUnchartedAdventuresMinVersion();
        return disneyUnchartedAdventuresMinVersion != null && disneyUnchartedAdventuresMinVersion.length() != 0 && VersionUtil.compareVersion(this.parkAppConfiguration.getAppVersionName(), this.remoteConfig.getDisneyUnchartedAdventuresMinVersion()) <= 0 && this.remoteConfig.isDisneyUnchartedAdventuresEnabled();
    }
}
