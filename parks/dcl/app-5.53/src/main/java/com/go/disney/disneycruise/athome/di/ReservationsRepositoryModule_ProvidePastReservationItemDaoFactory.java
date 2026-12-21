package com.go.disney.disneycruise.athome.di;

import com.go.disney.disneycruise.athome.database.reservations.ReservationsDatabase;
import com.go.disney.disneycruise.athome.database.reservations.daos.PastVoyageItemDao;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ReservationsRepositoryModule_ProvidePastReservationItemDaoFactory implements Factory<PastVoyageItemDao> {
    private final Provider<ReservationsDatabase> databaseProvider;
    private final ReservationsRepositoryModule module;

    private ReservationsRepositoryModule_ProvidePastReservationItemDaoFactory(ReservationsRepositoryModule module, Provider<ReservationsDatabase> databaseProvider) {
        this.module = module;
        this.databaseProvider = databaseProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PastVoyageItemDao m305get() {
        return providePastReservationItemDao(this.module, (ReservationsDatabase) this.databaseProvider.get());
    }

    public static ReservationsRepositoryModule_ProvidePastReservationItemDaoFactory create(ReservationsRepositoryModule module, Provider<ReservationsDatabase> databaseProvider) {
        return new ReservationsRepositoryModule_ProvidePastReservationItemDaoFactory(module, databaseProvider);
    }

    public static PastVoyageItemDao providePastReservationItemDao(ReservationsRepositoryModule instance, ReservationsDatabase database) {
        return (PastVoyageItemDao) Preconditions.checkNotNullFromProvides(instance.providePastReservationItemDao(database));
    }
}
