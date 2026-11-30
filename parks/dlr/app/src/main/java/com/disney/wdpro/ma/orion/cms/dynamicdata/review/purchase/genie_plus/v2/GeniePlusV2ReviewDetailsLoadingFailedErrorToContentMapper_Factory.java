package com.disney.wdpro.ma.orion.cms.dynamicdata.review.purchase.genie_plus.v2;

import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionCMSGeniePlusV2Document;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class GeniePlusV2ReviewDetailsLoadingFailedErrorToContentMapper_Factory implements e<GeniePlusV2ReviewDetailsLoadingFailedErrorToContentMapper> {
    private final j<MAAssetCache<OrionCMSGeniePlusV2Document>> assetCacheProvider;

    private GeniePlusV2ReviewDetailsLoadingFailedErrorToContentMapper_Factory(j<MAAssetCache<OrionCMSGeniePlusV2Document>> jVar) {
        this.assetCacheProvider = jVar;
    }

    public static GeniePlusV2ReviewDetailsLoadingFailedErrorToContentMapper_Factory create(j<MAAssetCache<OrionCMSGeniePlusV2Document>> jVar) {
        return new GeniePlusV2ReviewDetailsLoadingFailedErrorToContentMapper_Factory(jVar);
    }

    public static GeniePlusV2ReviewDetailsLoadingFailedErrorToContentMapper newInstance(MAAssetCache<OrionCMSGeniePlusV2Document> mAAssetCache) {
        return new GeniePlusV2ReviewDetailsLoadingFailedErrorToContentMapper(mAAssetCache);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GeniePlusV2ReviewDetailsLoadingFailedErrorToContentMapper m239get() {
        return newInstance((MAAssetCache) this.assetCacheProvider.get());
    }
}
