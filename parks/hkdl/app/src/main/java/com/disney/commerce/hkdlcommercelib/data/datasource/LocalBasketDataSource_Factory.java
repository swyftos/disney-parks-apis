package com.disney.commerce.hkdlcommercelib.data.datasource;

import com.disney.commerce.hkdlcommercelib.repos.database.HKDLCommerceDatabase;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocalBasketDataSource_Factory implements e<LocalBasketDataSource> {
    private final j<HKDLCommerceDatabase> commerceDatabaseProvider;

    private LocalBasketDataSource_Factory(j<HKDLCommerceDatabase> jVar) {
        this.commerceDatabaseProvider = jVar;
    }

    public static LocalBasketDataSource_Factory create(j<HKDLCommerceDatabase> jVar) {
        return new LocalBasketDataSource_Factory(jVar);
    }

    public static LocalBasketDataSource newInstance(HKDLCommerceDatabase hKDLCommerceDatabase) {
        return new LocalBasketDataSource(hKDLCommerceDatabase);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocalBasketDataSource m9get() {
        return newInstance((HKDLCommerceDatabase) this.commerceDatabaseProvider.get());
    }
}
