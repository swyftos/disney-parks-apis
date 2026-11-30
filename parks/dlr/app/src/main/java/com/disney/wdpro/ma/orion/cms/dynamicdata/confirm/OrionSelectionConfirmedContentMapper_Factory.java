package com.disney.wdpro.ma.orion.cms.dynamicdata.confirm;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionSelectionConfirmedContentMapper_Factory implements e<OrionSelectionConfirmedContentMapper> {
    private final j<MAAssetCache<OrionCMSDocument>> assetCacheProvider;
    private final j<o> crashHelperProvider;

    private OrionSelectionConfirmedContentMapper_Factory(j<o> jVar, j<MAAssetCache<OrionCMSDocument>> jVar2) {
        this.crashHelperProvider = jVar;
        this.assetCacheProvider = jVar2;
    }

    public static OrionSelectionConfirmedContentMapper_Factory create(j<o> jVar, j<MAAssetCache<OrionCMSDocument>> jVar2) {
        return new OrionSelectionConfirmedContentMapper_Factory(jVar, jVar2);
    }

    public static OrionSelectionConfirmedContentMapper newInstance(o oVar, MAAssetCache<OrionCMSDocument> mAAssetCache) {
        return new OrionSelectionConfirmedContentMapper(oVar, mAAssetCache);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionSelectionConfirmedContentMapper m33get() {
        return newInstance((o) this.crashHelperProvider.get(), (MAAssetCache) this.assetCacheProvider.get());
    }
}
