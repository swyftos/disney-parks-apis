package com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes9.dex */
public final class OrionCommonGateErrorContentMapper_Factory implements e<OrionCommonGateErrorContentMapper> {
    private final j<MAAssetCache<OrionCMSDocument>> assetCacheProvider;

    private OrionCommonGateErrorContentMapper_Factory(j<MAAssetCache<OrionCMSDocument>> jVar) {
        this.assetCacheProvider = jVar;
    }

    public static OrionCommonGateErrorContentMapper_Factory create(j<MAAssetCache<OrionCMSDocument>> jVar) {
        return new OrionCommonGateErrorContentMapper_Factory(jVar);
    }

    public static OrionCommonGateErrorContentMapper newInstance(MAAssetCache<OrionCMSDocument> mAAssetCache) {
        return new OrionCommonGateErrorContentMapper(mAAssetCache);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionCommonGateErrorContentMapper m217get() {
        return newInstance((MAAssetCache) this.assetCacheProvider.get());
    }
}
