package com.go.disney.disneycruise.athome.viewmodel;

import com.go.disney.disneycruise.athome.manager.APIRepo;
import com.go.disney.disneycruise.athome.repository.ReservationsRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class OlciViewModelFactory_Factory implements Factory<OlciViewModelFactory> {
    private final Provider<APIRepo> apiRepoProvider;
    private final Provider<ReservationsRepository> reservationsRepositoryProvider;

    private OlciViewModelFactory_Factory(Provider<APIRepo> apiRepoProvider, Provider<ReservationsRepository> reservationsRepositoryProvider) {
        this.apiRepoProvider = apiRepoProvider;
        this.reservationsRepositoryProvider = reservationsRepositoryProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OlciViewModelFactory m536get() {
        return newInstance((APIRepo) this.apiRepoProvider.get(), (ReservationsRepository) this.reservationsRepositoryProvider.get());
    }

    public static OlciViewModelFactory_Factory create(Provider<APIRepo> apiRepoProvider, Provider<ReservationsRepository> reservationsRepositoryProvider) {
        return new OlciViewModelFactory_Factory(apiRepoProvider, reservationsRepositoryProvider);
    }

    public static OlciViewModelFactory newInstance(APIRepo apiRepo, ReservationsRepository reservationsRepository) {
        return new OlciViewModelFactory(apiRepo, reservationsRepository);
    }
}
