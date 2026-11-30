package com.disney.commerce.hkdlcommercelib.data.repository;

import com.disney.commerce.hkdlcommercelib.data.datasource.LocalBasketDataSource;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class BasketRepository_Factory implements e<BasketRepository> {
    private final j<LocalBasketDataSource> localBasketDataSourceProvider;

    private BasketRepository_Factory(j<LocalBasketDataSource> jVar) {
        this.localBasketDataSourceProvider = jVar;
    }

    public static BasketRepository_Factory create(j<LocalBasketDataSource> jVar) {
        return new BasketRepository_Factory(jVar);
    }

    public static BasketRepository newInstance(LocalBasketDataSource localBasketDataSource) {
        return new BasketRepository(localBasketDataSource);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BasketRepository m20get() {
        return newInstance((LocalBasketDataSource) this.localBasketDataSourceProvider.get());
    }
}
