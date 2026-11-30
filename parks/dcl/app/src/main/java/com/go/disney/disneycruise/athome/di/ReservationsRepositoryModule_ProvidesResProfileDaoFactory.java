package com.go.disney.disneycruise.athome.di;

import com.go.disney.disneycruise.athome.database.reservations.ReservationsDatabase;
import com.go.disney.disneycruise.athome.database.reservations.daos.ResProfileDao;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ReservationsRepositoryModule_ProvidesResProfileDaoFactory implements Factory<ResProfileDao> {
    private final Provider<ReservationsDatabase> databaseProvider;
    private final ReservationsRepositoryModule module;

    private ReservationsRepositoryModule_ProvidesResProfileDaoFactory(ReservationsRepositoryModule module, Provider<ReservationsDatabase> databaseProvider) {
        this.module = module;
        this.databaseProvider = databaseProvider;
    }

    @Override // javax.inject.Provider
    public ResProfileDao get() {
        return providesResProfileDao(this.module, this.databaseProvider.get());
    }

    public static ReservationsRepositoryModule_ProvidesResProfileDaoFactory create(ReservationsRepositoryModule module, Provider<ReservationsDatabase> databaseProvider) {
        return new ReservationsRepositoryModule_ProvidesResProfileDaoFactory(module, databaseProvider);
    }

    public static ResProfileDao providesResProfileDao(ReservationsRepositoryModule instance, ReservationsDatabase database) {
        return (ResProfileDao) Preconditions.checkNotNullFromProvides(instance.providesResProfileDao(database));
    }
}
