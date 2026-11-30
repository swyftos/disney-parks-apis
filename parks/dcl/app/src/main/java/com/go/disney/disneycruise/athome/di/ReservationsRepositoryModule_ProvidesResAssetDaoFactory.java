package com.go.disney.disneycruise.athome.di;

import com.go.disney.disneycruise.athome.database.reservations.ReservationsDatabase;
import com.go.disney.disneycruise.athome.database.reservations.daos.ResAssetDao;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ReservationsRepositoryModule_ProvidesResAssetDaoFactory implements Factory<ResAssetDao> {
    private final Provider<ReservationsDatabase> databaseProvider;
    private final ReservationsRepositoryModule module;

    private ReservationsRepositoryModule_ProvidesResAssetDaoFactory(ReservationsRepositoryModule module, Provider<ReservationsDatabase> databaseProvider) {
        this.module = module;
        this.databaseProvider = databaseProvider;
    }

    @Override // javax.inject.Provider
    public ResAssetDao get() {
        return providesResAssetDao(this.module, this.databaseProvider.get());
    }

    public static ReservationsRepositoryModule_ProvidesResAssetDaoFactory create(ReservationsRepositoryModule module, Provider<ReservationsDatabase> databaseProvider) {
        return new ReservationsRepositoryModule_ProvidesResAssetDaoFactory(module, databaseProvider);
    }

    public static ResAssetDao providesResAssetDao(ReservationsRepositoryModule instance, ReservationsDatabase database) {
        return (ResAssetDao) Preconditions.checkNotNullFromProvides(instance.providesResAssetDao(database));
    }
}
