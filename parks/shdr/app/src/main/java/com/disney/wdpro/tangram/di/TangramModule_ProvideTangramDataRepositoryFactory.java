package com.disney.wdpro.tangram.di;

import android.app.Application;
import com.disney.wdpro.tangram.config.api.RemoteTangramApiClient;
import com.disney.wdpro.tangram.config.repository.TangramDataRepository;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class TangramModule_ProvideTangramDataRepositoryFactory implements Factory {
    private final Provider<RemoteTangramApiClient> apiClientProvider;
    private final Provider<Application> applicationProvider;
    private final TangramModule module;

    public TangramModule_ProvideTangramDataRepositoryFactory(TangramModule tangramModule, Provider<Application> provider, Provider<RemoteTangramApiClient> provider2) {
        this.module = tangramModule;
        this.applicationProvider = provider;
        this.apiClientProvider = provider2;
    }

    public static TangramModule_ProvideTangramDataRepositoryFactory create(TangramModule tangramModule, Provider<Application> provider, Provider<RemoteTangramApiClient> provider2) {
        return new TangramModule_ProvideTangramDataRepositoryFactory(tangramModule, provider, provider2);
    }

    public static TangramDataRepository provideInstance(TangramModule tangramModule, Provider<Application> provider, Provider<RemoteTangramApiClient> provider2) {
        return proxyProvideTangramDataRepository(tangramModule, provider.get(), provider2.get());
    }

    public static TangramDataRepository proxyProvideTangramDataRepository(TangramModule tangramModule, Application application, RemoteTangramApiClient remoteTangramApiClient) {
        return (TangramDataRepository) Preconditions.checkNotNull(tangramModule.provideTangramDataRepository(application, remoteTangramApiClient), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public TangramDataRepository get() {
        return provideInstance(this.module, this.applicationProvider, this.apiClientProvider);
    }
}
