package com.disney.wdpro.ma.assets.adapter;

import com.disney.wdpro.ma.assets.adapter.MAAssetDocument;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import dl0.e;
import dl0.j;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public final class MAAssetDocumentChangeListener_Factory<T extends MAAssetDocument> implements e<MAAssetDocumentChangeListener<T>> {
    private final j<MAAssetCache<T>> assetCacheProvider;
    private final j<n> crashHelperProvider;

    private MAAssetDocumentChangeListener_Factory(j<MAAssetCache<T>> jVar, j<n> jVar2) {
        this.assetCacheProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static <T extends MAAssetDocument> MAAssetDocumentChangeListener_Factory<T> create(j<MAAssetCache<T>> jVar, j<n> jVar2) {
        return new MAAssetDocumentChangeListener_Factory<>(jVar, jVar2);
    }

    public static <T extends MAAssetDocument> MAAssetDocumentChangeListener<T> newInstance(MAAssetCache<T> mAAssetCache, n nVar) {
        return new MAAssetDocumentChangeListener<>(mAAssetCache, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAssetDocumentChangeListener<T> m0get() {
        return newInstance((MAAssetCache) this.assetCacheProvider.get(), (n) this.crashHelperProvider.get());
    }
}
