package com.disney.wdpro.ma.das.cms.dynamicdata.common.mapper;

import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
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
    public DasCmsTextWithIconMapper m14get() {
        return newInstance((MAAssetCache) this.assetCacheProvider.get());
    }
}
