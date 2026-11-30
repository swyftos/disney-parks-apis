package com.disney.wdpro.ma.assets.adapter;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.assets.adapter.MAAssetDocument;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
public final class MAAssetDocumentChangeListener_Factory<T extends MAAssetDocument> implements e<MAAssetDocumentChangeListener<T>> {
    private final j<MAAssetCache<T>> assetCacheProvider;
    private final j<o> crashHelperProvider;

    private MAAssetDocumentChangeListener_Factory(j<MAAssetCache<T>> jVar, j<o> jVar2) {
        this.assetCacheProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static <T extends MAAssetDocument> MAAssetDocumentChangeListener_Factory<T> create(j<MAAssetCache<T>> jVar, j<o> jVar2) {
        return new MAAssetDocumentChangeListener_Factory<>(jVar, jVar2);
    }

    public static <T extends MAAssetDocument> MAAssetDocumentChangeListener<T> newInstance(MAAssetCache<T> mAAssetCache, o oVar) {
        return new MAAssetDocumentChangeListener<>(mAAssetCache, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAssetDocumentChangeListener<T> m0get() {
        return newInstance((MAAssetCache) this.assetCacheProvider.get(), (o) this.crashHelperProvider.get());
    }
}
