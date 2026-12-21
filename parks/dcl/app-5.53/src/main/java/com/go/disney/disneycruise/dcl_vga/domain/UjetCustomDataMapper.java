package com.go.disney.disneycruise.dcl_vga.domain;

import co.ujet.android.UjetCustomData;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UjetCustomDataMapper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/dcl_vga/domain/UjetCustomDataMapper;", "", "authenticationRepository", "Lcom/go/disney/disneycruise/dcl_vga/domain/VirtualAssistantRepository;", "appConfiguration", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "remoteConfig", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "<init>", "(Lcom/go/disney/disneycruise/dcl_vga/domain/VirtualAssistantRepository;Lcom/disney/wdpro/commons/ParkAppConfiguration;Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;)V", "ujetOnboardCustomData", "Lco/ujet/android/UjetCustomData;", "dcl-vga_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class UjetCustomDataMapper {
    private final ParkAppConfiguration appConfiguration;
    private final VirtualAssistantRepository authenticationRepository;
    private final RemoteConfig remoteConfig;

    @Inject
    public UjetCustomDataMapper(VirtualAssistantRepository virtualAssistantRepository, ParkAppConfiguration parkAppConfiguration, RemoteConfig remoteConfig) {
        Intrinsics.checkNotNullParameter(virtualAssistantRepository, "authenticationRepository");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "appConfiguration");
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        this.authenticationRepository = virtualAssistantRepository;
        this.appConfiguration = parkAppConfiguration;
        this.remoteConfig = remoteConfig;
    }

    public final UjetCustomData ujetOnboardCustomData() {
        UjetCustomData ujetCustomData = new UjetCustomData();
        UjetCustomData.put$default(ujetCustomData, AnalyticsConstants.CASTAWAY_ID, "Castaway ID", this.authenticationRepository.getCastawayId(), false, 8, (Object) null);
        String overrideShipName = this.authenticationRepository.getOverrideShipName();
        if (overrideShipName == null) {
            overrideShipName = this.authenticationRepository.getShipName();
        }
        UjetCustomData.put$default(ujetCustomData, "shipName", "Ship Name", overrideShipName, false, 8, (Object) null);
        String appVersionName = this.appConfiguration.getAppVersionName();
        Intrinsics.checkNotNullExpressionValue(appVersionName, "getAppVersionName(...)");
        UjetCustomData.put$default(ujetCustomData, "appVersion", "App Version", appVersionName, false, 8, (Object) null);
        UjetCustomData.put$default(ujetCustomData, "platform", "Platform", "Android", false, 8, (Object) null);
        UjetCustomData.put$default(ujetCustomData, "use_genai", "Use GenAI", this.remoteConfig.isCCAIUseGenAIEnabled(), false, 8, (Object) null);
        return ujetCustomData;
    }
}
