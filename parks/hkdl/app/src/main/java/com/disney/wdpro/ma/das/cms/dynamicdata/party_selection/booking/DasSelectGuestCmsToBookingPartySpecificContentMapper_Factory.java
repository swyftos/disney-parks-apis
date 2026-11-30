package com.disney.wdpro.ma.das.cms.dynamicdata.party_selection.booking;

import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public final class DasSelectGuestCmsToBookingPartySpecificContentMapper_Factory implements e<DasSelectGuestCmsToBookingPartySpecificContentMapper> {
    private final j<MAAssetCache<DasCMSDocument>> assetCacheProvider;

    private DasSelectGuestCmsToBookingPartySpecificContentMapper_Factory(j<MAAssetCache<DasCMSDocument>> jVar) {
        this.assetCacheProvider = jVar;
    }

    public static DasSelectGuestCmsToBookingPartySpecificContentMapper_Factory create(j<MAAssetCache<DasCMSDocument>> jVar) {
        return new DasSelectGuestCmsToBookingPartySpecificContentMapper_Factory(jVar);
    }

    public static DasSelectGuestCmsToBookingPartySpecificContentMapper newInstance(MAAssetCache<DasCMSDocument> mAAssetCache) {
        return new DasSelectGuestCmsToBookingPartySpecificContentMapper(mAAssetCache);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasSelectGuestCmsToBookingPartySpecificContentMapper m44get() {
        return newInstance((MAAssetCache) this.assetCacheProvider.get());
    }
}
