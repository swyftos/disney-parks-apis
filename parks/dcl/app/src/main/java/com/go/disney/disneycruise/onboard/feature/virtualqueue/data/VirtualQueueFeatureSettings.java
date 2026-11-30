package com.go.disney.disneycruise.onboard.feature.virtualqueue.data;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.di.DclOnBoardVirtualQueueScope;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.go.disney.disneycruise.util.VersionUtil;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VirtualQueueFeatureSettings.kt */
/* JADX INFO: loaded from: classes5.dex */
@DclOnBoardVirtualQueueScope
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/VirtualQueueFeatureSettings;", "", "gtmConfig", "Lcom/go/disney/disneycruise/settings/GtmConfig;", "remoteConfig", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "<init>", "(Lcom/go/disney/disneycruise/settings/GtmConfig;Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;Lcom/disney/wdpro/commons/ParkAppConfiguration;)V", "isVirtualQueueEnabled", "", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VirtualQueueFeatureSettings {
    private final GtmConfig gtmConfig;
    private final ParkAppConfiguration parkAppConfiguration;
    private final RemoteConfig remoteConfig;

    @Inject
    public VirtualQueueFeatureSettings(GtmConfig gtmConfig, RemoteConfig remoteConfig, ParkAppConfiguration parkAppConfiguration) {
        Intrinsics.checkNotNullParameter(gtmConfig, "gtmConfig");
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        this.gtmConfig = gtmConfig;
        this.remoteConfig = remoteConfig;
        this.parkAppConfiguration = parkAppConfiguration;
    }

    public final boolean isVirtualQueueEnabled() {
        if (this.gtmConfig.isVirtualQueueOverride()) {
            return true;
        }
        return this.remoteConfig.isVirtualQueueEnabled() && VersionUtil.compareVersion(this.parkAppConfiguration.getAppVersionName(), this.remoteConfig.getVirtualQueueMinVersion()) <= 0;
    }
}
