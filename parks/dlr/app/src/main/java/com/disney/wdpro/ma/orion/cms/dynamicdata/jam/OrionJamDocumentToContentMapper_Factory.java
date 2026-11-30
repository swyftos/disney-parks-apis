package com.disney.wdpro.ma.orion.cms.dynamicdata.jam;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionJamDocumentToContentMapper_Factory implements e<OrionJamDocumentToContentMapper> {
    private final j<MAAssetCache<OrionCMSDocument>> assetCacheProvider;

    private OrionJamDocumentToContentMapper_Factory(j<MAAssetCache<OrionCMSDocument>> jVar) {
        this.assetCacheProvider = jVar;
    }

    public static OrionJamDocumentToContentMapper_Factory create(j<MAAssetCache<OrionCMSDocument>> jVar) {
        return new OrionJamDocumentToContentMapper_Factory(jVar);
    }

    public static OrionJamDocumentToContentMapper newInstance(MAAssetCache<OrionCMSDocument> mAAssetCache) {
        return new OrionJamDocumentToContentMapper(mAAssetCache);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionJamDocumentToContentMapper m192get() {
        return newInstance((MAAssetCache) this.assetCacheProvider.get());
    }
}
