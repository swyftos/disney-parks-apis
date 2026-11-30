package com.go.disney.disneycruise.mble.di.modules;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.mble.scenariohandler.MBleScenarioHandlerInstance;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class MBleScenarioHandlerModule_ProvideMbleScenarioHandlerFactory implements Factory<MBleScenarioHandlerInstance> {
    private final Provider<GuestData> guestDataProvider;
    private final MBleScenarioHandlerModule module;
    private final Provider<NetworkConnectionHelper> networkConnectionHelperProvider;
    private final Provider<RemoteConfig> remoteConfigProvider;

    private MBleScenarioHandlerModule_ProvideMbleScenarioHandlerFactory(MBleScenarioHandlerModule module, Provider<RemoteConfig> remoteConfigProvider, Provider<GuestData> guestDataProvider, Provider<NetworkConnectionHelper> networkConnectionHelperProvider) {
        this.module = module;
        this.remoteConfigProvider = remoteConfigProvider;
        this.guestDataProvider = guestDataProvider;
        this.networkConnectionHelperProvider = networkConnectionHelperProvider;
    }

    @Override // javax.inject.Provider
    public MBleScenarioHandlerInstance get() {
        return provideMbleScenarioHandler(this.module, this.remoteConfigProvider.get(), this.guestDataProvider.get(), this.networkConnectionHelperProvider.get());
    }

    public static MBleScenarioHandlerModule_ProvideMbleScenarioHandlerFactory create(MBleScenarioHandlerModule module, Provider<RemoteConfig> remoteConfigProvider, Provider<GuestData> guestDataProvider, Provider<NetworkConnectionHelper> networkConnectionHelperProvider) {
        return new MBleScenarioHandlerModule_ProvideMbleScenarioHandlerFactory(module, remoteConfigProvider, guestDataProvider, networkConnectionHelperProvider);
    }

    public static MBleScenarioHandlerInstance provideMbleScenarioHandler(MBleScenarioHandlerModule instance, RemoteConfig remoteConfig, GuestData guestData, NetworkConnectionHelper networkConnectionHelper) {
        return (MBleScenarioHandlerInstance) Preconditions.checkNotNullFromProvides(instance.provideMbleScenarioHandler(remoteConfig, guestData, networkConnectionHelper));
    }
}
