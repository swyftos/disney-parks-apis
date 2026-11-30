package com.go.disney.disneycruise.athome.repository;

import com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource;
import com.go.disney.disneycruise.athome.manager.APIRepo;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ReservationsRepository_Factory implements Factory<ReservationsRepository> {
    private final Provider<APIRepo> apiRepoProvider;
    private final Provider<ReservationsLocalDataSource> reservationsLocalDataSourceProvider;

    private ReservationsRepository_Factory(Provider<ReservationsLocalDataSource> reservationsLocalDataSourceProvider, Provider<APIRepo> apiRepoProvider) {
        this.reservationsLocalDataSourceProvider = reservationsLocalDataSourceProvider;
        this.apiRepoProvider = apiRepoProvider;
    }

    @Override // javax.inject.Provider
    public ReservationsRepository get() {
        return newInstance(this.reservationsLocalDataSourceProvider.get(), this.apiRepoProvider.get());
    }

    public static ReservationsRepository_Factory create(Provider<ReservationsLocalDataSource> reservationsLocalDataSourceProvider, Provider<APIRepo> apiRepoProvider) {
        return new ReservationsRepository_Factory(reservationsLocalDataSourceProvider, apiRepoProvider);
    }

    public static ReservationsRepository newInstance(ReservationsLocalDataSource reservationsLocalDataSource, APIRepo apiRepo) {
        return new ReservationsRepository(reservationsLocalDataSource, apiRepo);
    }
}
