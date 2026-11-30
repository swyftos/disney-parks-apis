package com.disney.wdpro.ma.detail.ui.detail.nonstandard.viewtypesprovider;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import im0.b;
import jm0.j;

/* JADX INFO: loaded from: classes8.dex */
public final class MANonStandardInventoryViewTypesProvider_MembersInjector implements b<MANonStandardInventoryViewTypesProvider> {
    private final j<MAAssetCache<MADetailCMSDocument>> assetCacheProvider;

    private MANonStandardInventoryViewTypesProvider_MembersInjector(j<MAAssetCache<MADetailCMSDocument>> jVar) {
        this.assetCacheProvider = jVar;
    }

    public static b<MANonStandardInventoryViewTypesProvider> create(j<MAAssetCache<MADetailCMSDocument>> jVar) {
        return new MANonStandardInventoryViewTypesProvider_MembersInjector(jVar);
    }

    public void injectMembers(MANonStandardInventoryViewTypesProvider mANonStandardInventoryViewTypesProvider) {
        MABaseNonStandardPassDetailsViewTypesProvider_MembersInjector.injectAssetCache(mANonStandardInventoryViewTypesProvider, (MAAssetCache) this.assetCacheProvider.get());
    }
}
