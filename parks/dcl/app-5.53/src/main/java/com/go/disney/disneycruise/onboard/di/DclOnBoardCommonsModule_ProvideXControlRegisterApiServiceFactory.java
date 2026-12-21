package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.remote.xcontrol.XControlRegisterApiService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardCommonsModule_ProvideXControlRegisterApiServiceFactory implements Factory<XControlRegisterApiService> {
    private final DclOnBoardCommonsModule module;
    private final Provider<RemoteConfig> remoteConfigProvider;
    private final Provider<RetrofitHelper> retrofitHelperProvider;

    private DclOnBoardCommonsModule_ProvideXControlRegisterApiServiceFactory(DclOnBoardCommonsModule module, Provider<RetrofitHelper> retrofitHelperProvider, Provider<RemoteConfig> remoteConfigProvider) {
        this.module = module;
        this.retrofitHelperProvider = retrofitHelperProvider;
        this.remoteConfigProvider = remoteConfigProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public XControlRegisterApiService m1412get() {
        return provideXControlRegisterApiService(this.module, (RetrofitHelper) this.retrofitHelperProvider.get(), (RemoteConfig) this.remoteConfigProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideXControlRegisterApiServiceFactory create(DclOnBoardCommonsModule module, Provider<RetrofitHelper> retrofitHelperProvider, Provider<RemoteConfig> remoteConfigProvider) {
        return new DclOnBoardCommonsModule_ProvideXControlRegisterApiServiceFactory(module, retrofitHelperProvider, remoteConfigProvider);
    }

    public static XControlRegisterApiService provideXControlRegisterApiService(DclOnBoardCommonsModule instance, RetrofitHelper retrofitHelper, RemoteConfig remoteConfig) {
        return (XControlRegisterApiService) Preconditions.checkNotNullFromProvides(instance.provideXControlRegisterApiService(retrofitHelper, remoteConfig));
    }
}
