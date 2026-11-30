package com.go.disney.disneycruise.athome.repository;

import com.go.disney.disneycruise.athome.database.reservations.ItemStateroomLocalDataSource;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ItemStateroomsRepository_Factory implements Factory<ItemStateroomsRepository> {
    private final Provider<ItemStateroomLocalDataSource> itemStateroomLocalDataSourceProvider;

    private ItemStateroomsRepository_Factory(Provider<ItemStateroomLocalDataSource> itemStateroomLocalDataSourceProvider) {
        this.itemStateroomLocalDataSourceProvider = itemStateroomLocalDataSourceProvider;
    }

    @Override // javax.inject.Provider
    public ItemStateroomsRepository get() {
        return newInstance(this.itemStateroomLocalDataSourceProvider.get());
    }

    public static ItemStateroomsRepository_Factory create(Provider<ItemStateroomLocalDataSource> itemStateroomLocalDataSourceProvider) {
        return new ItemStateroomsRepository_Factory(itemStateroomLocalDataSourceProvider);
    }

    public static ItemStateroomsRepository newInstance(ItemStateroomLocalDataSource itemStateroomLocalDataSource) {
        return new ItemStateroomsRepository(itemStateroomLocalDataSource);
    }
}
