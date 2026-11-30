package com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.confirm;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionFlexModsSelectionConfirmedContentMapper_Factory implements e<OrionFlexModsSelectionConfirmedContentMapper> {
    private final j<MAAssetCache<OrionCMSDocument>> assetCacheProvider;
    private final j<o> crashHelperProvider;

    private OrionFlexModsSelectionConfirmedContentMapper_Factory(j<o> jVar, j<MAAssetCache<OrionCMSDocument>> jVar2) {
        this.crashHelperProvider = jVar;
        this.assetCacheProvider = jVar2;
    }

    public static OrionFlexModsSelectionConfirmedContentMapper_Factory create(j<o> jVar, j<MAAssetCache<OrionCMSDocument>> jVar2) {
        return new OrionFlexModsSelectionConfirmedContentMapper_Factory(jVar, jVar2);
    }

    public static OrionFlexModsSelectionConfirmedContentMapper newInstance(o oVar, MAAssetCache<OrionCMSDocument> mAAssetCache) {
        return new OrionFlexModsSelectionConfirmedContentMapper(oVar, mAAssetCache);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexModsSelectionConfirmedContentMapper m196get() {
        return newInstance((o) this.crashHelperProvider.get(), (MAAssetCache) this.assetCacheProvider.get());
    }
}
