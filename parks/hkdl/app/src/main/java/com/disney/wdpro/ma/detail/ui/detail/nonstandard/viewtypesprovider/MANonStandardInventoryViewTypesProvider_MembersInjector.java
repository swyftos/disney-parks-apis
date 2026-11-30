package com.disney.wdpro.ma.detail.ui.detail.nonstandard.viewtypesprovider;

import bl0.b;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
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
