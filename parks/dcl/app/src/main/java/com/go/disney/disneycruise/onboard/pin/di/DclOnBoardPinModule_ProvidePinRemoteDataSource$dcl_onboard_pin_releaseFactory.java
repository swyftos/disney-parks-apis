package com.go.disney.disneycruise.onboard.pin.di;

import com.go.disney.disneycruise.onboard.pin.data.remote.PinApiClient;
import com.go.disney.disneycruise.onboard.pin.data.remote.PinRemoteDataSource;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardPinModule_ProvidePinRemoteDataSource$dcl_onboard_pin_releaseFactory implements Factory<PinRemoteDataSource> {
    private final DclOnBoardPinModule module;
    private final Provider<PinApiClient> pinApiClientProvider;

    private DclOnBoardPinModule_ProvidePinRemoteDataSource$dcl_onboard_pin_releaseFactory(DclOnBoardPinModule dclOnBoardPinModule, Provider<PinApiClient> provider) {
        this.module = dclOnBoardPinModule;
        this.pinApiClientProvider = provider;
    }

    @Override // javax.inject.Provider
    public PinRemoteDataSource get() {
        return providePinRemoteDataSource$dcl_onboard_pin_release(this.module, this.pinApiClientProvider.get());
    }

    public static DclOnBoardPinModule_ProvidePinRemoteDataSource$dcl_onboard_pin_releaseFactory create(DclOnBoardPinModule dclOnBoardPinModule, Provider<PinApiClient> provider) {
        return new DclOnBoardPinModule_ProvidePinRemoteDataSource$dcl_onboard_pin_releaseFactory(dclOnBoardPinModule, provider);
    }

    public static PinRemoteDataSource providePinRemoteDataSource$dcl_onboard_pin_release(DclOnBoardPinModule dclOnBoardPinModule, PinApiClient pinApiClient) {
        return (PinRemoteDataSource) Preconditions.checkNotNullFromProvides(dclOnBoardPinModule.providePinRemoteDataSource$dcl_onboard_pin_release(pinApiClient));
    }
}
