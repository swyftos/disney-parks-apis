package com.go.disney.disneycruise.athome.di;

import com.go.disney.disneycruise.athome.database.reservations.ReservationsDatabase;
import com.go.disney.disneycruise.athome.database.reservations.daos.LinksDao;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ReservationsRepositoryModule_ProvidesLinkDaoFactory implements Factory<LinksDao> {
    private final Provider<ReservationsDatabase> databaseProvider;
    private final ReservationsRepositoryModule module;

    private ReservationsRepositoryModule_ProvidesLinkDaoFactory(ReservationsRepositoryModule module, Provider<ReservationsDatabase> databaseProvider) {
        this.module = module;
        this.databaseProvider = databaseProvider;
    }

    @Override // javax.inject.Provider
    public LinksDao get() {
        return providesLinkDao(this.module, this.databaseProvider.get());
    }

    public static ReservationsRepositoryModule_ProvidesLinkDaoFactory create(ReservationsRepositoryModule module, Provider<ReservationsDatabase> databaseProvider) {
        return new ReservationsRepositoryModule_ProvidesLinkDaoFactory(module, databaseProvider);
    }

    public static LinksDao providesLinkDao(ReservationsRepositoryModule instance, ReservationsDatabase database) {
        return (LinksDao) Preconditions.checkNotNullFromProvides(instance.providesLinkDao(database));
    }
}
