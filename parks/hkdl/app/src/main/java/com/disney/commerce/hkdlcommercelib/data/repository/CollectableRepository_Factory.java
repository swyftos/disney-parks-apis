package com.disney.commerce.hkdlcommercelib.data.repository;

import com.disney.commerce.hkdlcommercelib.data.datasource.LocalCollectableDataSource;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CollectableRepository_Factory implements e<CollectableRepository> {
    private final j<LocalCollectableDataSource> localCollectableDataSourceProvider;

    private CollectableRepository_Factory(j<LocalCollectableDataSource> jVar) {
        this.localCollectableDataSourceProvider = jVar;
    }

    public static CollectableRepository_Factory create(j<LocalCollectableDataSource> jVar) {
        return new CollectableRepository_Factory(jVar);
    }

    public static CollectableRepository newInstance(LocalCollectableDataSource localCollectableDataSource) {
        return new CollectableRepository(localCollectableDataSource);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CollectableRepository m22get() {
        return newInstance((LocalCollectableDataSource) this.localCollectableDataSourceProvider.get());
    }
}
