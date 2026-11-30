package com.disney.wdpro.ma.das.cms.dynamicdata.common.mapper;

import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class DasCmsTextWithIconMapper_Factory implements e<DasCmsTextWithIconMapper> {
    private final j<MAAssetCache<DasCMSDocument>> assetCacheProvider;

    private DasCmsTextWithIconMapper_Factory(j<MAAssetCache<DasCMSDocument>> jVar) {
        this.assetCacheProvider = jVar;
    }

    public static DasCmsTextWithIconMapper_Factory create(j<MAAssetCache<DasCMSDocument>> jVar) {
        return new DasCmsTextWithIconMapper_Factory(jVar);
    }

    public static DasCmsTextWithIconMapper newInstance(MAAssetCache<DasCMSDocument> mAAssetCache) {
        return new DasCmsTextWithIconMapper(mAAssetCache);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasCmsTextWithIconMapper m211get() {
        return newInstance((MAAssetCache) this.assetCacheProvider.get());
    }
}
