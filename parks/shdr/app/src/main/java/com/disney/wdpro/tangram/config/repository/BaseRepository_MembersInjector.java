package com.disney.wdpro.tangram.config.repository;

import android.app.Application;
import com.disney.wdpro.tangram.config.api.RemoteTangramApiClient;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class BaseRepository_MembersInjector implements MembersInjector {
    private final Provider<RemoteTangramApiClient> apiClientProvider;
    private final Provider<Application> applicationProvider;

    public BaseRepository_MembersInjector(Provider<Application> provider, Provider<RemoteTangramApiClient> provider2) {
        this.applicationProvider = provider;
        this.apiClientProvider = provider2;
    }

    public static MembersInjector create(Provider<Application> provider, Provider<RemoteTangramApiClient> provider2) {
        return new BaseRepository_MembersInjector(provider, provider2);
    }

    public static void injectApiClient(BaseRepository baseRepository, RemoteTangramApiClient remoteTangramApiClient) {
        baseRepository.apiClient = remoteTangramApiClient;
    }

    public static void injectApplication(BaseRepository baseRepository, Application application) {
        baseRepository.application = application;
    }

    public void injectMembers(BaseRepository baseRepository) {
        injectApplication(baseRepository, this.applicationProvider.get());
        injectApiClient(baseRepository, this.apiClientProvider.get());
    }
}
