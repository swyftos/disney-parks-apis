package com.go.disney.disneycruise.athome.di;

import com.go.disney.disneycruise.athome.database.reservations.ReservationsDatabase;
import com.go.disney.disneycruise.athome.database.reservations.daos.ReservationItemDao;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ReservationsRepositoryModule_ProvidesReservationItemDaoFactory implements Factory<ReservationItemDao> {
    private final Provider<ReservationsDatabase> databaseProvider;
    private final ReservationsRepositoryModule module;

    private ReservationsRepositoryModule_ProvidesReservationItemDaoFactory(ReservationsRepositoryModule module, Provider<ReservationsDatabase> databaseProvider) {
        this.module = module;
        this.databaseProvider = databaseProvider;
    }

    @Override // javax.inject.Provider
    public ReservationItemDao get() {
        return providesReservationItemDao(this.module, this.databaseProvider.get());
    }

    public static ReservationsRepositoryModule_ProvidesReservationItemDaoFactory create(ReservationsRepositoryModule module, Provider<ReservationsDatabase> databaseProvider) {
        return new ReservationsRepositoryModule_ProvidesReservationItemDaoFactory(module, databaseProvider);
    }

    public static ReservationItemDao providesReservationItemDao(ReservationsRepositoryModule instance, ReservationsDatabase database) {
        return (ReservationItemDao) Preconditions.checkNotNullFromProvides(instance.providesReservationItemDao(database));
    }
}
