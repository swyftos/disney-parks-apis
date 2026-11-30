package com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionCmsTextWithIconMapper_Factory implements e<OrionCmsTextWithIconMapper> {
    private final j<MAAssetCache<OrionCMSDocument>> assetCacheProvider;

    private OrionCmsTextWithIconMapper_Factory(j<MAAssetCache<OrionCMSDocument>> jVar) {
        this.assetCacheProvider = jVar;
    }

    public static OrionCmsTextWithIconMapper_Factory create(j<MAAssetCache<OrionCMSDocument>> jVar) {
        return new OrionCmsTextWithIconMapper_Factory(jVar);
    }

    public static OrionCmsTextWithIconMapper newInstance(MAAssetCache<OrionCMSDocument> mAAssetCache) {
        return new OrionCmsTextWithIconMapper(mAAssetCache);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionCmsTextWithIconMapper m19get() {
        return newInstance((MAAssetCache) this.assetCacheProvider.get());
    }
}
