package com.disney.wdpro.hybrid_framework.di;

import com.disney.wdpro.hybrid_framework.hybridactions.profile.bind.AliPayFetcher;
import com.disney.wdpro.hybrid_framework.hybridactions.profile.bind.AuthCodeFetcher;
import com.disney.wdpro.midichlorian.ProxyFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class HybridModule_ProvideZhiFuBaoFetcherFactory implements Factory {
    private final Provider<AliPayFetcher> aliPayFetcherProvider;
    private final HybridModule module;
    private final Provider<ProxyFactory> proxyFactoryProvider;

    public HybridModule_ProvideZhiFuBaoFetcherFactory(HybridModule hybridModule, Provider<ProxyFactory> provider, Provider<AliPayFetcher> provider2) {
        this.module = hybridModule;
        this.proxyFactoryProvider = provider;
        this.aliPayFetcherProvider = provider2;
    }

    public static HybridModule_ProvideZhiFuBaoFetcherFactory create(HybridModule hybridModule, Provider<ProxyFactory> provider, Provider<AliPayFetcher> provider2) {
        return new HybridModule_ProvideZhiFuBaoFetcherFactory(hybridModule, provider, provider2);
    }

    public static AuthCodeFetcher provideInstance(HybridModule hybridModule, Provider<ProxyFactory> provider, Provider<AliPayFetcher> provider2) {
        return proxyProvideZhiFuBaoFetcher(hybridModule, provider.get(), provider2.get());
    }

    public static AuthCodeFetcher proxyProvideZhiFuBaoFetcher(HybridModule hybridModule, ProxyFactory proxyFactory, AliPayFetcher aliPayFetcher) {
        return (AuthCodeFetcher) Preconditions.checkNotNull(hybridModule.provideZhiFuBaoFetcher(proxyFactory, aliPayFetcher), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public AuthCodeFetcher get() {
        return provideInstance(this.module, this.proxyFactoryProvider, this.aliPayFetcherProvider);
    }
}
