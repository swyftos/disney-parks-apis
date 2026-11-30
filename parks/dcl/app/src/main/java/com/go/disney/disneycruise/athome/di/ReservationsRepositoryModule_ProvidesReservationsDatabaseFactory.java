package com.go.disney.disneycruise.athome.di;

import android.app.Application;
import com.go.disney.disneycruise.athome.database.reservations.ReservationsDatabase;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ReservationsRepositoryModule_ProvidesReservationsDatabaseFactory implements Factory<ReservationsDatabase> {
    private final Provider<Application> applicationProvider;
    private final ReservationsRepositoryModule module;

    private ReservationsRepositoryModule_ProvidesReservationsDatabaseFactory(ReservationsRepositoryModule module, Provider<Application> applicationProvider) {
        this.module = module;
        this.applicationProvider = applicationProvider;
    }

    @Override // javax.inject.Provider
    public ReservationsDatabase get() {
        return providesReservationsDatabase(this.module, this.applicationProvider.get());
    }

    public static ReservationsRepositoryModule_ProvidesReservationsDatabaseFactory create(ReservationsRepositoryModule module, Provider<Application> applicationProvider) {
        return new ReservationsRepositoryModule_ProvidesReservationsDatabaseFactory(module, applicationProvider);
    }

    public static ReservationsDatabase providesReservationsDatabase(ReservationsRepositoryModule instance, Application application) {
        return (ReservationsDatabase) Preconditions.checkNotNullFromProvides(instance.providesReservationsDatabase(application));
    }
}
