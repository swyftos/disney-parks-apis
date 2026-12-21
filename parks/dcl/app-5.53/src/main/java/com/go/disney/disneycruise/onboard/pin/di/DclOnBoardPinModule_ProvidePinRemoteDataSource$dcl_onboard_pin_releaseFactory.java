package com.go.disney.disneycruise.onboard.pin.di;

import com.go.disney.disneycruise.onboard.pin.data.remote.PinApiClient;
import com.go.disney.disneycruise.onboard.pin.data.remote.PinRemoteDataSource;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardPinModule_ProvidePinRemoteDataSource$dcl_onboard_pin_releaseFactory implements Factory<PinRemoteDataSource> {
    private final DclOnBoardPinModule module;
    private final Provider<PinApiClient> pinApiClientProvider;

    private DclOnBoardPinModule_ProvidePinRemoteDataSource$dcl_onboard_pin_releaseFactory(DclOnBoardPinModule dclOnBoardPinModule, Provider<PinApiClient> provider) {
        this.module = dclOnBoardPinModule;
        this.pinApiClientProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PinRemoteDataSource m1611get() {
        return providePinRemoteDataSource$dcl_onboard_pin_release(this.module, (PinApiClient) this.pinApiClientProvider.get());
    }

    public static DclOnBoardPinModule_ProvidePinRemoteDataSource$dcl_onboard_pin_releaseFactory create(DclOnBoardPinModule dclOnBoardPinModule, Provider<PinApiClient> provider) {
        return new DclOnBoardPinModule_ProvidePinRemoteDataSource$dcl_onboard_pin_releaseFactory(dclOnBoardPinModule, provider);
    }

    public static PinRemoteDataSource providePinRemoteDataSource$dcl_onboard_pin_release(DclOnBoardPinModule dclOnBoardPinModule, PinApiClient pinApiClient) {
        return (PinRemoteDataSource) Preconditions.checkNotNullFromProvides(dclOnBoardPinModule.providePinRemoteDataSource$dcl_onboard_pin_release(pinApiClient));
    }
}
