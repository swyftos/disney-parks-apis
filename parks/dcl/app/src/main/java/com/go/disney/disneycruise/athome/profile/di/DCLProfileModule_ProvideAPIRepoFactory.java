package com.go.disney.disneycruise.athome.profile.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.go.disney.disneycruise.athome.manager.APIRepo;
import com.go.disney.disneycruise.athome.presenter.APIRepoImplementation;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DCLProfileModule_ProvideAPIRepoFactory implements Factory<APIRepo> {
    private final Provider<APIRepoImplementation> apiRepoImplementationProvider;
    private final DCLProfileModule module;
    private final Provider<ProxyFactory> proxyFactoryProvider;

    private DCLProfileModule_ProvideAPIRepoFactory(DCLProfileModule module, Provider<ProxyFactory> proxyFactoryProvider, Provider<APIRepoImplementation> apiRepoImplementationProvider) {
        this.module = module;
        this.proxyFactoryProvider = proxyFactoryProvider;
        this.apiRepoImplementationProvider = apiRepoImplementationProvider;
    }

    @Override // javax.inject.Provider
    public APIRepo get() {
        return provideAPIRepo(this.module, this.proxyFactoryProvider.get(), this.apiRepoImplementationProvider.get());
    }

    public static DCLProfileModule_ProvideAPIRepoFactory create(DCLProfileModule module, Provider<ProxyFactory> proxyFactoryProvider, Provider<APIRepoImplementation> apiRepoImplementationProvider) {
        return new DCLProfileModule_ProvideAPIRepoFactory(module, proxyFactoryProvider, apiRepoImplementationProvider);
    }

    public static APIRepo provideAPIRepo(DCLProfileModule instance, ProxyFactory proxyFactory, APIRepoImplementation apiRepoImplementation) {
        return (APIRepo) Preconditions.checkNotNullFromProvides(instance.provideAPIRepo(proxyFactory, apiRepoImplementation));
    }
}
