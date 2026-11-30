package com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.park_select;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionGenieMultipleParksToContentMapper_Factory implements e<OrionGenieMultipleParksToContentMapper> {
    private final j<MAAssetCache<OrionCMSDocument>> assetCacheProvider;

    private OrionGenieMultipleParksToContentMapper_Factory(j<MAAssetCache<OrionCMSDocument>> jVar) {
        this.assetCacheProvider = jVar;
    }

    public static OrionGenieMultipleParksToContentMapper_Factory create(j<MAAssetCache<OrionCMSDocument>> jVar) {
        return new OrionGenieMultipleParksToContentMapper_Factory(jVar);
    }

    public static OrionGenieMultipleParksToContentMapper newInstance(MAAssetCache<OrionCMSDocument> mAAssetCache) {
        return new OrionGenieMultipleParksToContentMapper(mAAssetCache);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGenieMultipleParksToContentMapper m226get() {
        return newInstance((MAAssetCache) this.assetCacheProvider.get());
    }
}
