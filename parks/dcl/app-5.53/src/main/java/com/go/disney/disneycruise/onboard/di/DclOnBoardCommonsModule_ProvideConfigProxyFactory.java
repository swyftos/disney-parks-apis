package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.onboard.config.ConfigBaseProxy;
import com.go.disney.disneycruise.onboard.config.ConfigBaseProxyImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardCommonsModule_ProvideConfigProxyFactory implements Factory<ConfigBaseProxy> {
    private final Provider<ConfigBaseProxyImpl> configProxyImplProvider;
    private final DclOnBoardCommonsModule module;

    private DclOnBoardCommonsModule_ProvideConfigProxyFactory(DclOnBoardCommonsModule module, Provider<ConfigBaseProxyImpl> configProxyImplProvider) {
        this.module = module;
        this.configProxyImplProvider = configProxyImplProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ConfigBaseProxy m1375get() {
        return provideConfigProxy(this.module, (ConfigBaseProxyImpl) this.configProxyImplProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideConfigProxyFactory create(DclOnBoardCommonsModule module, Provider<ConfigBaseProxyImpl> configProxyImplProvider) {
        return new DclOnBoardCommonsModule_ProvideConfigProxyFactory(module, configProxyImplProvider);
    }

    public static ConfigBaseProxy provideConfigProxy(DclOnBoardCommonsModule instance, ConfigBaseProxyImpl configProxyImpl) {
        return (ConfigBaseProxy) Preconditions.checkNotNullFromProvides(instance.provideConfigProxy(configProxyImpl));
    }
}
