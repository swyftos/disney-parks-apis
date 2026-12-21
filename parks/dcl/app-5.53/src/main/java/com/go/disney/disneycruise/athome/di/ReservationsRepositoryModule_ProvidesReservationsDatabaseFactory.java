package com.go.disney.disneycruise.athome.di;

import android.app.Application;
import com.go.disney.disneycruise.athome.database.reservations.ReservationsDatabase;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ReservationsRepositoryModule_ProvidesReservationsDatabaseFactory implements Factory<ReservationsDatabase> {
    private final Provider<Application> applicationProvider;
    private final ReservationsRepositoryModule module;

    private ReservationsRepositoryModule_ProvidesReservationsDatabaseFactory(ReservationsRepositoryModule module, Provider<Application> applicationProvider) {
        this.module = module;
        this.applicationProvider = applicationProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReservationsDatabase m312get() {
        return providesReservationsDatabase(this.module, (Application) this.applicationProvider.get());
    }

    public static ReservationsRepositoryModule_ProvidesReservationsDatabaseFactory create(ReservationsRepositoryModule module, Provider<Application> applicationProvider) {
        return new ReservationsRepositoryModule_ProvidesReservationsDatabaseFactory(module, applicationProvider);
    }

    public static ReservationsDatabase providesReservationsDatabase(ReservationsRepositoryModule instance, Application application) {
        return (ReservationsDatabase) Preconditions.checkNotNullFromProvides(instance.providesReservationsDatabase(application));
    }
}
