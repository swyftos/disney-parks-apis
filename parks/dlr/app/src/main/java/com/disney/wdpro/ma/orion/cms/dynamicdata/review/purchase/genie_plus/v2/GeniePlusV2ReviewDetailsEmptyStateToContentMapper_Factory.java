package com.disney.wdpro.ma.orion.cms.dynamicdata.review.purchase.genie_plus.v2;

import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionCMSGeniePlusV2Document;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class GeniePlusV2ReviewDetailsEmptyStateToContentMapper_Factory implements e<GeniePlusV2ReviewDetailsEmptyStateToContentMapper> {
    private final j<MAAssetCache<OrionCMSGeniePlusV2Document>> assetCacheProvider;

    private GeniePlusV2ReviewDetailsEmptyStateToContentMapper_Factory(j<MAAssetCache<OrionCMSGeniePlusV2Document>> jVar) {
        this.assetCacheProvider = jVar;
    }

    public static GeniePlusV2ReviewDetailsEmptyStateToContentMapper_Factory create(j<MAAssetCache<OrionCMSGeniePlusV2Document>> jVar) {
        return new GeniePlusV2ReviewDetailsEmptyStateToContentMapper_Factory(jVar);
    }

    public static GeniePlusV2ReviewDetailsEmptyStateToContentMapper newInstance(MAAssetCache<OrionCMSGeniePlusV2Document> mAAssetCache) {
        return new GeniePlusV2ReviewDetailsEmptyStateToContentMapper(mAAssetCache);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GeniePlusV2ReviewDetailsEmptyStateToContentMapper m238get() {
        return newInstance((MAAssetCache) this.assetCacheProvider.get());
    }
}
