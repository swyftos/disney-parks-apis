package com.go.disney.disneycruise.athome.di;

import com.go.disney.disneycruise.athome.database.reservations.ReservationsDatabase;
import com.go.disney.disneycruise.athome.database.reservations.daos.LabelsDao;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ReservationsRepositoryModule_ProvidesReservationListLabelsFactory implements Factory<LabelsDao> {
    private final Provider<ReservationsDatabase> databaseProvider;
    private final ReservationsRepositoryModule module;

    private ReservationsRepositoryModule_ProvidesReservationListLabelsFactory(ReservationsRepositoryModule module, Provider<ReservationsDatabase> databaseProvider) {
        this.module = module;
        this.databaseProvider = databaseProvider;
    }

    @Override // javax.inject.Provider
    public LabelsDao get() {
        return providesReservationListLabels(this.module, this.databaseProvider.get());
    }

    public static ReservationsRepositoryModule_ProvidesReservationListLabelsFactory create(ReservationsRepositoryModule module, Provider<ReservationsDatabase> databaseProvider) {
        return new ReservationsRepositoryModule_ProvidesReservationListLabelsFactory(module, databaseProvider);
    }

    public static LabelsDao providesReservationListLabels(ReservationsRepositoryModule instance, ReservationsDatabase database) {
        return (LabelsDao) Preconditions.checkNotNullFromProvides(instance.providesReservationListLabels(database));
    }
}
