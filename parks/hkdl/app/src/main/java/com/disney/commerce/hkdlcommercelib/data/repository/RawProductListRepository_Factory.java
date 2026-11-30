package com.disney.commerce.hkdlcommercelib.data.repository;

import com.disney.commerce.hkdlcommercelib.data.datasource.RemoteProductListDataSource;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class RawProductListRepository_Factory implements e<RawProductListRepository> {
    private final j<RemoteProductListDataSource> remoteProductListDataSourceProvider;

    private RawProductListRepository_Factory(j<RemoteProductListDataSource> jVar) {
        this.remoteProductListDataSourceProvider = jVar;
    }

    public static RawProductListRepository_Factory create(j<RemoteProductListDataSource> jVar) {
        return new RawProductListRepository_Factory(jVar);
    }

    public static RawProductListRepository newInstance(RemoteProductListDataSource remoteProductListDataSource) {
        return new RawProductListRepository(remoteProductListDataSource);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RawProductListRepository m31get() {
        return newInstance((RemoteProductListDataSource) this.remoteProductListDataSourceProvider.get());
    }
}
