package com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content;

import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionCMSGeniePlusV2Document;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionCommonGeniePlusProductContentMapperV2_Factory implements e<OrionCommonGeniePlusProductContentMapperV2> {
    private final j<MAAssetCache<OrionCMSGeniePlusV2Document>> assetCacheProvider;

    private OrionCommonGeniePlusProductContentMapperV2_Factory(j<MAAssetCache<OrionCMSGeniePlusV2Document>> jVar) {
        this.assetCacheProvider = jVar;
    }

    public static OrionCommonGeniePlusProductContentMapperV2_Factory create(j<MAAssetCache<OrionCMSGeniePlusV2Document>> jVar) {
        return new OrionCommonGeniePlusProductContentMapperV2_Factory(jVar);
    }

    public static OrionCommonGeniePlusProductContentMapperV2 newInstance(MAAssetCache<OrionCMSGeniePlusV2Document> mAAssetCache) {
        return new OrionCommonGeniePlusProductContentMapperV2(mAAssetCache);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionCommonGeniePlusProductContentMapperV2 m220get() {
        return newInstance((MAAssetCache) this.assetCacheProvider.get());
    }
}
