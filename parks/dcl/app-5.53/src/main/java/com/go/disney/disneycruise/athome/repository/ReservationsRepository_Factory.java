package com.go.disney.disneycruise.athome.repository;

import com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource;
import com.go.disney.disneycruise.athome.manager.APIRepo;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ReservationsRepository_Factory implements Factory<ReservationsRepository> {
    private final Provider<APIRepo> apiRepoProvider;
    private final Provider<ReservationsLocalDataSource> reservationsLocalDataSourceProvider;

    private ReservationsRepository_Factory(Provider<ReservationsLocalDataSource> reservationsLocalDataSourceProvider, Provider<APIRepo> apiRepoProvider) {
        this.reservationsLocalDataSourceProvider = reservationsLocalDataSourceProvider;
        this.apiRepoProvider = apiRepoProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReservationsRepository m473get() {
        return newInstance((ReservationsLocalDataSource) this.reservationsLocalDataSourceProvider.get(), (APIRepo) this.apiRepoProvider.get());
    }

    public static ReservationsRepository_Factory create(Provider<ReservationsLocalDataSource> reservationsLocalDataSourceProvider, Provider<APIRepo> apiRepoProvider) {
        return new ReservationsRepository_Factory(reservationsLocalDataSourceProvider, apiRepoProvider);
    }

    public static ReservationsRepository newInstance(ReservationsLocalDataSource reservationsLocalDataSource, APIRepo apiRepo) {
        return new ReservationsRepository(reservationsLocalDataSource, apiRepo);
    }
}
