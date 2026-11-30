package com.disney.wdpro.ma.das.cms.dynamicdata.jam;

import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public final class DasJamCmsToScreenContentMapper_Factory implements e<DasJamCmsToScreenContentMapper> {
    private final j<MAAssetCache<DasCMSDocument>> assetCacheProvider;

    private DasJamCmsToScreenContentMapper_Factory(j<MAAssetCache<DasCMSDocument>> jVar) {
        this.assetCacheProvider = jVar;
    }

    public static DasJamCmsToScreenContentMapper_Factory create(j<MAAssetCache<DasCMSDocument>> jVar) {
        return new DasJamCmsToScreenContentMapper_Factory(jVar);
    }

    public static DasJamCmsToScreenContentMapper newInstance(MAAssetCache<DasCMSDocument> mAAssetCache) {
        return new DasJamCmsToScreenContentMapper(mAAssetCache);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasJamCmsToScreenContentMapper m40get() {
        return newInstance((MAAssetCache) this.assetCacheProvider.get());
    }
}
