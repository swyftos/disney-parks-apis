package com.disney.wdpro.ma.orion.cms.dynamicdata.party;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionPartySelectionScreenContentMapper_Factory implements e<OrionPartySelectionScreenContentMapper> {
    private final j<MAAssetCache<OrionCMSDocument>> assetCacheProvider;

    private OrionPartySelectionScreenContentMapper_Factory(j<MAAssetCache<OrionCMSDocument>> jVar) {
        this.assetCacheProvider = jVar;
    }

    public static OrionPartySelectionScreenContentMapper_Factory create(j<MAAssetCache<OrionCMSDocument>> jVar) {
        return new OrionPartySelectionScreenContentMapper_Factory(jVar);
    }

    public static OrionPartySelectionScreenContentMapper newInstance(MAAssetCache<OrionCMSDocument> mAAssetCache) {
        return new OrionPartySelectionScreenContentMapper(mAAssetCache);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPartySelectionScreenContentMapper m210get() {
        return newInstance((MAAssetCache) this.assetCacheProvider.get());
    }
}
