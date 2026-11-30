package com.go.disney.disneycruise.onboard.pin.di;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.pin.data.remote.PinApiClient;
import com.go.disney.disneycruise.onboard.pin.data.remote.PinApiService;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardPinModule_ProvidePinApiClient$dcl_onboard_pin_releaseFactory implements Factory<PinApiClient> {
    private final Provider<GuestData> guestDataProvider;
    private final DclOnBoardPinModule module;
    private final Provider<PinApiService> pinApiServiceProvider;
    private final Provider<RemoteConfig> remoteConfigProvider;

    private DclOnBoardPinModule_ProvidePinApiClient$dcl_onboard_pin_releaseFactory(DclOnBoardPinModule dclOnBoardPinModule, Provider<RemoteConfig> provider, Provider<GuestData> provider2, Provider<PinApiService> provider3) {
        this.module = dclOnBoardPinModule;
        this.remoteConfigProvider = provider;
        this.guestDataProvider = provider2;
        this.pinApiServiceProvider = provider3;
    }

    @Override // javax.inject.Provider
    public PinApiClient get() {
        return providePinApiClient$dcl_onboard_pin_release(this.module, this.remoteConfigProvider.get(), this.guestDataProvider.get(), this.pinApiServiceProvider.get());
    }

    public static DclOnBoardPinModule_ProvidePinApiClient$dcl_onboard_pin_releaseFactory create(DclOnBoardPinModule dclOnBoardPinModule, Provider<RemoteConfig> provider, Provider<GuestData> provider2, Provider<PinApiService> provider3) {
        return new DclOnBoardPinModule_ProvidePinApiClient$dcl_onboard_pin_releaseFactory(dclOnBoardPinModule, provider, provider2, provider3);
    }

    public static PinApiClient providePinApiClient$dcl_onboard_pin_release(DclOnBoardPinModule dclOnBoardPinModule, RemoteConfig remoteConfig, GuestData guestData, PinApiService pinApiService) {
        return (PinApiClient) Preconditions.checkNotNullFromProvides(dclOnBoardPinModule.providePinApiClient$dcl_onboard_pin_release(remoteConfig, guestData, pinApiService));
    }
}
