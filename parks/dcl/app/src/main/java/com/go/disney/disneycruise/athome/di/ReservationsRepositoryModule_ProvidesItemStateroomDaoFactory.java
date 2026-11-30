package com.go.disney.disneycruise.athome.di;

import com.go.disney.disneycruise.athome.database.reservations.ReservationsDatabase;
import com.go.disney.disneycruise.athome.database.reservations.daos.ItemStateroomDao;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ReservationsRepositoryModule_ProvidesItemStateroomDaoFactory implements Factory<ItemStateroomDao> {
    private final Provider<ReservationsDatabase> databaseProvider;
    private final ReservationsRepositoryModule module;

    private ReservationsRepositoryModule_ProvidesItemStateroomDaoFactory(ReservationsRepositoryModule module, Provider<ReservationsDatabase> databaseProvider) {
        this.module = module;
        this.databaseProvider = databaseProvider;
    }

    @Override // javax.inject.Provider
    public ItemStateroomDao get() {
        return providesItemStateroomDao(this.module, this.databaseProvider.get());
    }

    public static ReservationsRepositoryModule_ProvidesItemStateroomDaoFactory create(ReservationsRepositoryModule module, Provider<ReservationsDatabase> databaseProvider) {
        return new ReservationsRepositoryModule_ProvidesItemStateroomDaoFactory(module, databaseProvider);
    }

    public static ItemStateroomDao providesItemStateroomDao(ReservationsRepositoryModule instance, ReservationsDatabase database) {
        return (ItemStateroomDao) Preconditions.checkNotNullFromProvides(instance.providesItemStateroomDao(database));
    }
}
