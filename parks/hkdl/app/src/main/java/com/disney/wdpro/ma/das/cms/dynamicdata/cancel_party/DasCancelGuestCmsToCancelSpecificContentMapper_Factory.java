package com.disney.wdpro.ma.das.cms.dynamicdata.cancel_party;

import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public final class DasCancelGuestCmsToCancelSpecificContentMapper_Factory implements e<DasCancelGuestCmsToCancelSpecificContentMapper> {
    private final j<MAAssetCache<DasCMSDocument>> assetCacheProvider;

    private DasCancelGuestCmsToCancelSpecificContentMapper_Factory(j<MAAssetCache<DasCMSDocument>> jVar) {
        this.assetCacheProvider = jVar;
    }

    public static DasCancelGuestCmsToCancelSpecificContentMapper_Factory create(j<MAAssetCache<DasCMSDocument>> jVar) {
        return new DasCancelGuestCmsToCancelSpecificContentMapper_Factory(jVar);
    }

    public static DasCancelGuestCmsToCancelSpecificContentMapper newInstance(MAAssetCache<DasCMSDocument> mAAssetCache) {
        return new DasCancelGuestCmsToCancelSpecificContentMapper(mAAssetCache);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasCancelGuestCmsToCancelSpecificContentMapper m9get() {
        return newInstance((MAAssetCache) this.assetCacheProvider.get());
    }
}
