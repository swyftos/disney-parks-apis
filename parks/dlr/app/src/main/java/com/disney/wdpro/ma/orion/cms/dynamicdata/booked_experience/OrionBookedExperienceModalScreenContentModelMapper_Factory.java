package com.disney.wdpro.ma.orion.cms.dynamicdata.booked_experience;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionBookedExperienceModalScreenContentModelMapper_Factory implements e<OrionBookedExperienceModalScreenContentModelMapper> {
    private final j<MAAssetCache<OrionCMSDocument>> assetCacheProvider;

    private OrionBookedExperienceModalScreenContentModelMapper_Factory(j<MAAssetCache<OrionCMSDocument>> jVar) {
        this.assetCacheProvider = jVar;
    }

    public static OrionBookedExperienceModalScreenContentModelMapper_Factory create(j<MAAssetCache<OrionCMSDocument>> jVar) {
        return new OrionBookedExperienceModalScreenContentModelMapper_Factory(jVar);
    }

    public static OrionBookedExperienceModalScreenContentModelMapper newInstance(MAAssetCache<OrionCMSDocument> mAAssetCache) {
        return new OrionBookedExperienceModalScreenContentModelMapper(mAAssetCache);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionBookedExperienceModalScreenContentModelMapper m2get() {
        return newInstance((MAAssetCache) this.assetCacheProvider.get());
    }
}
