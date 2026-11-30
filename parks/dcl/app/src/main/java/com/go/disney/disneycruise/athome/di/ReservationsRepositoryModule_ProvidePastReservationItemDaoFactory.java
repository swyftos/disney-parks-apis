package com.go.disney.disneycruise.athome.di;

import com.go.disney.disneycruise.athome.database.reservations.ReservationsDatabase;
import com.go.disney.disneycruise.athome.database.reservations.daos.PastVoyageItemDao;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ReservationsRepositoryModule_ProvidePastReservationItemDaoFactory implements Factory<PastVoyageItemDao> {
    private final Provider<ReservationsDatabase> databaseProvider;
    private final ReservationsRepositoryModule module;

    private ReservationsRepositoryModule_ProvidePastReservationItemDaoFactory(ReservationsRepositoryModule module, Provider<ReservationsDatabase> databaseProvider) {
        this.module = module;
        this.databaseProvider = databaseProvider;
    }

    @Override // javax.inject.Provider
    public PastVoyageItemDao get() {
        return providePastReservationItemDao(this.module, this.databaseProvider.get());
    }

    public static ReservationsRepositoryModule_ProvidePastReservationItemDaoFactory create(ReservationsRepositoryModule module, Provider<ReservationsDatabase> databaseProvider) {
        return new ReservationsRepositoryModule_ProvidePastReservationItemDaoFactory(module, databaseProvider);
    }

    public static PastVoyageItemDao providePastReservationItemDao(ReservationsRepositoryModule instance, ReservationsDatabase database) {
        return (PastVoyageItemDao) Preconditions.checkNotNullFromProvides(instance.providePastReservationItemDao(database));
    }
}
