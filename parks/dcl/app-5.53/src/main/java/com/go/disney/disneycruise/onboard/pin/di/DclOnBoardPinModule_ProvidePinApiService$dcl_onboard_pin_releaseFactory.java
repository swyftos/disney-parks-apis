package com.go.disney.disneycruise.onboard.pin.di;

import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.config.ConfigBaseProxy;
import com.go.disney.disneycruise.onboard.pin.data.remote.PinApiService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardPinModule_ProvidePinApiService$dcl_onboard_pin_releaseFactory implements Factory<PinApiService> {
    private final Provider<ConfigBaseProxy> configBaseProxyProvider;
    private final DclOnBoardPinModule module;
    private final Provider<RetrofitHelper> retrofitHelperProvider;

    private DclOnBoardPinModule_ProvidePinApiService$dcl_onboard_pin_releaseFactory(DclOnBoardPinModule dclOnBoardPinModule, Provider<ConfigBaseProxy> provider, Provider<RetrofitHelper> provider2) {
        this.module = dclOnBoardPinModule;
        this.configBaseProxyProvider = provider;
        this.retrofitHelperProvider = provider2;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PinApiService m1610get() {
        return providePinApiService$dcl_onboard_pin_release(this.module, (ConfigBaseProxy) this.configBaseProxyProvider.get(), (RetrofitHelper) this.retrofitHelperProvider.get());
    }

    public static DclOnBoardPinModule_ProvidePinApiService$dcl_onboard_pin_releaseFactory create(DclOnBoardPinModule dclOnBoardPinModule, Provider<ConfigBaseProxy> provider, Provider<RetrofitHelper> provider2) {
        return new DclOnBoardPinModule_ProvidePinApiService$dcl_onboard_pin_releaseFactory(dclOnBoardPinModule, provider, provider2);
    }

    public static PinApiService providePinApiService$dcl_onboard_pin_release(DclOnBoardPinModule dclOnBoardPinModule, ConfigBaseProxy configBaseProxy, RetrofitHelper retrofitHelper) {
        return (PinApiService) Preconditions.checkNotNullFromProvides(dclOnBoardPinModule.providePinApiService$dcl_onboard_pin_release(configBaseProxy, retrofitHelper));
    }
}
