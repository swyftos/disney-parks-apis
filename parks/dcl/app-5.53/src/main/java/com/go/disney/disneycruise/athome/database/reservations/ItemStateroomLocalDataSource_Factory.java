package com.go.disney.disneycruise.athome.database.reservations;

import com.go.disney.disneycruise.athome.database.reservations.daos.ItemStateroomDao;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ItemStateroomLocalDataSource_Factory implements Factory<ItemStateroomLocalDataSource> {
    private final Provider<ItemStateroomDao> itemStateroomDaoProvider;

    private ItemStateroomLocalDataSource_Factory(Provider<ItemStateroomDao> itemStateroomDaoProvider) {
        this.itemStateroomDaoProvider = itemStateroomDaoProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ItemStateroomLocalDataSource m234get() {
        return newInstance((ItemStateroomDao) this.itemStateroomDaoProvider.get());
    }

    public static ItemStateroomLocalDataSource_Factory create(Provider<ItemStateroomDao> itemStateroomDaoProvider) {
        return new ItemStateroomLocalDataSource_Factory(itemStateroomDaoProvider);
    }

    public static ItemStateroomLocalDataSource newInstance(ItemStateroomDao itemStateroomDao) {
        return new ItemStateroomLocalDataSource(itemStateroomDao);
    }
}
