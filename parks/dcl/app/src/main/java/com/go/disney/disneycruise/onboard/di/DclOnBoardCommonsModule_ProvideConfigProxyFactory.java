package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.onboard.config.ConfigBaseProxy;
import com.go.disney.disneycruise.onboard.config.ConfigBaseProxyImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardCommonsModule_ProvideConfigProxyFactory implements Factory<ConfigBaseProxy> {
    private final Provider<ConfigBaseProxyImpl> configProxyImplProvider;
    private final DclOnBoardCommonsModule module;

    private DclOnBoardCommonsModule_ProvideConfigProxyFactory(DclOnBoardCommonsModule module, Provider<ConfigBaseProxyImpl> configProxyImplProvider) {
        this.module = module;
        this.configProxyImplProvider = configProxyImplProvider;
    }

    @Override // javax.inject.Provider
    public ConfigBaseProxy get() {
        return provideConfigProxy(this.module, this.configProxyImplProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideConfigProxyFactory create(DclOnBoardCommonsModule module, Provider<ConfigBaseProxyImpl> configProxyImplProvider) {
        return new DclOnBoardCommonsModule_ProvideConfigProxyFactory(module, configProxyImplProvider);
    }

    public static ConfigBaseProxy provideConfigProxy(DclOnBoardCommonsModule instance, ConfigBaseProxyImpl configProxyImpl) {
        return (ConfigBaseProxy) Preconditions.checkNotNullFromProvides(instance.provideConfigProxy(configProxyImpl));
    }
}
