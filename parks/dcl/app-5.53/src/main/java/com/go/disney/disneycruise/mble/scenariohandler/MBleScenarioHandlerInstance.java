package com.go.disney.disneycruise.mble.scenariohandler;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.mble.model.ConfigValues;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MBleScenarioHandlerInstance.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/go/disney/disneycruise/mble/scenariohandler/MBleScenarioHandlerInstance;", "", "Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;", "networkConnectionHelper", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "remoteConfig", "Lcom/go/disney/disneycruise/cache/GuestData;", "guestData", "<init>", "(Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;Lcom/go/disney/disneycruise/cache/GuestData;)V", "Lcom/go/disney/disneycruise/mble/model/ConfigValues;", "configValuesMapper", "()Lcom/go/disney/disneycruise/mble/model/ConfigValues;", "configValues", "", "execute", "(Lcom/go/disney/disneycruise/mble/model/ConfigValues;)Z", "handleScenario", "handleLaunchCount", "getConnectionStatus", "()Z", "", "getAppLaunchCount", "()I", "Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "Lcom/go/disney/disneycruise/cache/GuestData;", "dcl-mble_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class MBleScenarioHandlerInstance {
    private final GuestData guestData;
    private final NetworkConnectionHelper networkConnectionHelper;
    private final RemoteConfig remoteConfig;

    @Inject
    public MBleScenarioHandlerInstance(NetworkConnectionHelper networkConnectionHelper, RemoteConfig remoteConfig, GuestData guestData) {
        Intrinsics.checkNotNullParameter(networkConnectionHelper, "networkConnectionHelper");
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        this.networkConnectionHelper = networkConnectionHelper;
        this.remoteConfig = remoteConfig;
        this.guestData = guestData;
    }

    public ConfigValues configValuesMapper() {
        return new ConfigValues(getConnectionStatus(), this.guestData.getCanUseBluetooth(), this.remoteConfig.isMagicBleEnabled(), getAppLaunchCount(), true);
    }

    public boolean execute(ConfigValues configValues) {
        Intrinsics.checkNotNullParameter(configValues, "configValues");
        return handleScenario(configValues);
    }

    public boolean handleScenario(ConfigValues configValues) {
        Intrinsics.checkNotNullParameter(configValues, "configValues");
        return configValues.getCanUseBluetooth() && configValues.getIsMagicBleEnabled();
    }

    public boolean handleLaunchCount(ConfigValues configValues) {
        Intrinsics.checkNotNullParameter(configValues, "configValues");
        int enableMagicBleLaunchCount = configValues.getEnableMagicBleLaunchCount();
        String dclEnableMagicBleLaunchCount = this.remoteConfig.getDclEnableMagicBleLaunchCount();
        Intrinsics.checkNotNullExpressionValue(dclEnableMagicBleLaunchCount, "getDclEnableMagicBleLaunchCount(...)");
        return enableMagicBleLaunchCount == Integer.parseInt(dclEnableMagicBleLaunchCount);
    }

    public boolean getConnectionStatus() {
        return this.networkConnectionHelper.isConnectedToShipNetwork() && this.networkConnectionHelper.isWiFiEnabled();
    }

    public int getAppLaunchCount() {
        String dclActualLaunchCount = this.remoteConfig.getDclActualLaunchCount();
        Intrinsics.checkNotNullExpressionValue(dclActualLaunchCount, "getDclActualLaunchCount(...)");
        return Integer.parseInt(dclActualLaunchCount);
    }
}
