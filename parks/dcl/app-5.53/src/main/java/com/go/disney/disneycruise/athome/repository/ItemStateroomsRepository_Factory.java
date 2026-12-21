package com.go.disney.disneycruise.athome.repository;

import com.go.disney.disneycruise.athome.database.reservations.ItemStateroomLocalDataSource;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ItemStateroomsRepository_Factory implements Factory<ItemStateroomsRepository> {
    private final Provider<ItemStateroomLocalDataSource> itemStateroomLocalDataSourceProvider;

    private ItemStateroomsRepository_Factory(Provider<ItemStateroomLocalDataSource> itemStateroomLocalDataSourceProvider) {
        this.itemStateroomLocalDataSourceProvider = itemStateroomLocalDataSourceProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ItemStateroomsRepository m472get() {
        return newInstance((ItemStateroomLocalDataSource) this.itemStateroomLocalDataSourceProvider.get());
    }

    public static ItemStateroomsRepository_Factory create(Provider<ItemStateroomLocalDataSource> itemStateroomLocalDataSourceProvider) {
        return new ItemStateroomsRepository_Factory(itemStateroomLocalDataSourceProvider);
    }

    public static ItemStateroomsRepository newInstance(ItemStateroomLocalDataSource itemStateroomLocalDataSource) {
        return new ItemStateroomsRepository(itemStateroomLocalDataSource);
    }
}
