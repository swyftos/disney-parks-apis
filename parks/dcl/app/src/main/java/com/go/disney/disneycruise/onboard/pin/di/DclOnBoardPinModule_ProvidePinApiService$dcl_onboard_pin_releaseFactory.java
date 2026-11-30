package com.go.disney.disneycruise.onboard.pin.di;

import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.config.ConfigBaseProxy;
import com.go.disney.disneycruise.onboard.pin.data.remote.PinApiService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardPinModule_ProvidePinApiService$dcl_onboard_pin_releaseFactory implements Factory<PinApiService> {
    private final Provider<ConfigBaseProxy> configBaseProxyProvider;
    private final DclOnBoardPinModule module;
    private final Provider<RetrofitHelper> retrofitHelperProvider;

    private DclOnBoardPinModule_ProvidePinApiService$dcl_onboard_pin_releaseFactory(DclOnBoardPinModule dclOnBoardPinModule, Provider<ConfigBaseProxy> provider, Provider<RetrofitHelper> provider2) {
        this.module = dclOnBoardPinModule;
        this.configBaseProxyProvider = provider;
        this.retrofitHelperProvider = provider2;
    }

    @Override // javax.inject.Provider
    public PinApiService get() {
        return providePinApiService$dcl_onboard_pin_release(this.module, this.configBaseProxyProvider.get(), this.retrofitHelperProvider.get());
    }

    public static DclOnBoardPinModule_ProvidePinApiService$dcl_onboard_pin_releaseFactory create(DclOnBoardPinModule dclOnBoardPinModule, Provider<ConfigBaseProxy> provider, Provider<RetrofitHelper> provider2) {
        return new DclOnBoardPinModule_ProvidePinApiService$dcl_onboard_pin_releaseFactory(dclOnBoardPinModule, provider, provider2);
    }

    public static PinApiService providePinApiService$dcl_onboard_pin_release(DclOnBoardPinModule dclOnBoardPinModule, ConfigBaseProxy configBaseProxy, RetrofitHelper retrofitHelper) {
        return (PinApiService) Preconditions.checkNotNullFromProvides(dclOnBoardPinModule.providePinApiService$dcl_onboard_pin_release(configBaseProxy, retrofitHelper));
    }
}
