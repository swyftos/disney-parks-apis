package com.go.disney.disneycruise.onboard.pin.di;

import com.go.disney.disneycruise.onboard.pin.data.PinRepository;
import com.go.disney.disneycruise.onboard.pin.ui.viewmodel.PinViewModelFactory;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardPinModule_ProvidePinViewModelFactory$dcl_onboard_pin_releaseFactory implements Factory<PinViewModelFactory> {
    private final DclOnBoardPinModule module;
    private final Provider<PinRepository> pinRepositoryProvider;
    private final Provider<RefreshSchedulerLiveData> refreshSchedulerLiveDataProvider;
    private final Provider<ShipConnectivityLiveData> shipConnectivityLiveDataProvider;

    private DclOnBoardPinModule_ProvidePinViewModelFactory$dcl_onboard_pin_releaseFactory(DclOnBoardPinModule dclOnBoardPinModule, Provider<PinRepository> provider, Provider<RefreshSchedulerLiveData> provider2, Provider<ShipConnectivityLiveData> provider3) {
        this.module = dclOnBoardPinModule;
        this.pinRepositoryProvider = provider;
        this.refreshSchedulerLiveDataProvider = provider2;
        this.shipConnectivityLiveDataProvider = provider3;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PinViewModelFactory m1612get() {
        return providePinViewModelFactory$dcl_onboard_pin_release(this.module, (PinRepository) this.pinRepositoryProvider.get(), (RefreshSchedulerLiveData) this.refreshSchedulerLiveDataProvider.get(), (ShipConnectivityLiveData) this.shipConnectivityLiveDataProvider.get());
    }

    public static DclOnBoardPinModule_ProvidePinViewModelFactory$dcl_onboard_pin_releaseFactory create(DclOnBoardPinModule dclOnBoardPinModule, Provider<PinRepository> provider, Provider<RefreshSchedulerLiveData> provider2, Provider<ShipConnectivityLiveData> provider3) {
        return new DclOnBoardPinModule_ProvidePinViewModelFactory$dcl_onboard_pin_releaseFactory(dclOnBoardPinModule, provider, provider2, provider3);
    }

    public static PinViewModelFactory providePinViewModelFactory$dcl_onboard_pin_release(DclOnBoardPinModule dclOnBoardPinModule, PinRepository pinRepository, RefreshSchedulerLiveData refreshSchedulerLiveData, ShipConnectivityLiveData shipConnectivityLiveData) {
        return (PinViewModelFactory) Preconditions.checkNotNullFromProvides(dclOnBoardPinModule.providePinViewModelFactory$dcl_onboard_pin_release(pinRepository, refreshSchedulerLiveData, shipConnectivityLiveData));
    }
}
