package com.go.disney.disneycruise.athome.viewmodel;

import com.go.disney.disneycruise.athome.manager.APIRepo;
import com.go.disney.disneycruise.athome.repository.ReservationsRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class OlciViewModelFactory_Factory implements Factory<OlciViewModelFactory> {
    private final Provider<APIRepo> apiRepoProvider;
    private final Provider<ReservationsRepository> reservationsRepositoryProvider;

    private OlciViewModelFactory_Factory(Provider<APIRepo> apiRepoProvider, Provider<ReservationsRepository> reservationsRepositoryProvider) {
        this.apiRepoProvider = apiRepoProvider;
        this.reservationsRepositoryProvider = reservationsRepositoryProvider;
    }

    @Override // javax.inject.Provider
    public OlciViewModelFactory get() {
        return newInstance(this.apiRepoProvider.get(), this.reservationsRepositoryProvider.get());
    }

    public static OlciViewModelFactory_Factory create(Provider<APIRepo> apiRepoProvider, Provider<ReservationsRepository> reservationsRepositoryProvider) {
        return new OlciViewModelFactory_Factory(apiRepoProvider, reservationsRepositoryProvider);
    }

    public static OlciViewModelFactory newInstance(APIRepo apiRepo, ReservationsRepository reservationsRepository) {
        return new OlciViewModelFactory(apiRepo, reservationsRepository);
    }
}
