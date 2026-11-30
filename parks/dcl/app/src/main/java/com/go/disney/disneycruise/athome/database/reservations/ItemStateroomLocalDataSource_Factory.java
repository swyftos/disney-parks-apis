package com.go.disney.disneycruise.athome.database.reservations;

import com.go.disney.disneycruise.athome.database.reservations.daos.ItemStateroomDao;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ItemStateroomLocalDataSource_Factory implements Factory<ItemStateroomLocalDataSource> {
    private final Provider<ItemStateroomDao> itemStateroomDaoProvider;

    private ItemStateroomLocalDataSource_Factory(Provider<ItemStateroomDao> itemStateroomDaoProvider) {
        this.itemStateroomDaoProvider = itemStateroomDaoProvider;
    }

    @Override // javax.inject.Provider
    public ItemStateroomLocalDataSource get() {
        return newInstance(this.itemStateroomDaoProvider.get());
    }

    public static ItemStateroomLocalDataSource_Factory create(Provider<ItemStateroomDao> itemStateroomDaoProvider) {
        return new ItemStateroomLocalDataSource_Factory(itemStateroomDaoProvider);
    }

    public static ItemStateroomLocalDataSource newInstance(ItemStateroomDao itemStateroomDao) {
        return new ItemStateroomLocalDataSource(itemStateroomDao);
    }
}
