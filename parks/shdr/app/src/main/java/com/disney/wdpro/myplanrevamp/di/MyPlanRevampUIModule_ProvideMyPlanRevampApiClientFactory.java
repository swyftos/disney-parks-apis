package com.disney.wdpro.myplanrevamp.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.myplanrevamp.manager.MyPlanRevampApiClient;
import com.disney.wdpro.myplanrevamp.manager.MyPlanRevampApiClientImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyPlanRevampUIModule_ProvideMyPlanRevampApiClientFactory implements Factory {
    private final MyPlanRevampUIModule module;
    private final Provider<MyPlanRevampApiClientImpl> myPlanRevampApiClientImplProvider;
    private final Provider<ProxyFactory> proxyFactoryProvider;

    public MyPlanRevampUIModule_ProvideMyPlanRevampApiClientFactory(MyPlanRevampUIModule myPlanRevampUIModule, Provider<ProxyFactory> provider, Provider<MyPlanRevampApiClientImpl> provider2) {
        this.module = myPlanRevampUIModule;
        this.proxyFactoryProvider = provider;
        this.myPlanRevampApiClientImplProvider = provider2;
    }

    public static MyPlanRevampUIModule_ProvideMyPlanRevampApiClientFactory create(MyPlanRevampUIModule myPlanRevampUIModule, Provider<ProxyFactory> provider, Provider<MyPlanRevampApiClientImpl> provider2) {
        return new MyPlanRevampUIModule_ProvideMyPlanRevampApiClientFactory(myPlanRevampUIModule, provider, provider2);
    }

    public static MyPlanRevampApiClient provideInstance(MyPlanRevampUIModule myPlanRevampUIModule, Provider<ProxyFactory> provider, Provider<MyPlanRevampApiClientImpl> provider2) {
        return proxyProvideMyPlanRevampApiClient(myPlanRevampUIModule, provider.get(), provider2.get());
    }

    public static MyPlanRevampApiClient proxyProvideMyPlanRevampApiClient(MyPlanRevampUIModule myPlanRevampUIModule, ProxyFactory proxyFactory, MyPlanRevampApiClientImpl myPlanRevampApiClientImpl) {
        return (MyPlanRevampApiClient) Preconditions.checkNotNull(myPlanRevampUIModule.provideMyPlanRevampApiClient(proxyFactory, myPlanRevampApiClientImpl), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public MyPlanRevampApiClient get() {
        return provideInstance(this.module, this.proxyFactoryProvider, this.myPlanRevampApiClientImplProvider);
    }
}
