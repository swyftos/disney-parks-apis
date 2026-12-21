package com.go.disney.disneycruise.mble.di.modules;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.mble.scenariohandler.MBleScenarioHandlerInstance;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MBleScenarioHandlerModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/mble/di/modules/MBleScenarioHandlerModule;", "", "<init>", "()V", "provideMbleScenarioHandler", "Lcom/go/disney/disneycruise/mble/scenariohandler/MBleScenarioHandlerInstance;", "remoteConfig", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "guestData", "Lcom/go/disney/disneycruise/cache/GuestData;", "networkConnectionHelper", "Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;", "dcl-mble_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Module
public final class MBleScenarioHandlerModule {
    @Provides
    public final MBleScenarioHandlerInstance provideMbleScenarioHandler(RemoteConfig remoteConfig, GuestData guestData, NetworkConnectionHelper networkConnectionHelper) {
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        Intrinsics.checkNotNullParameter(networkConnectionHelper, "networkConnectionHelper");
        return new MBleScenarioHandlerInstance(networkConnectionHelper, remoteConfig, guestData);
    }
}
