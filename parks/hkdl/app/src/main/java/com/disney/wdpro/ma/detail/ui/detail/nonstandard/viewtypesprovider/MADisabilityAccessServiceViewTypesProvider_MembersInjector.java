package com.disney.wdpro.ma.detail.ui.detail.nonstandard.viewtypesprovider;

import bl0.b;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MADisabilityAccessServiceViewTypesProvider_MembersInjector implements b<MADisabilityAccessServiceViewTypesProvider> {
    private final j<MAAssetCache<MADetailCMSDocument>> assetCacheProvider;

    private MADisabilityAccessServiceViewTypesProvider_MembersInjector(j<MAAssetCache<MADetailCMSDocument>> jVar) {
        this.assetCacheProvider = jVar;
    }

    public static b<MADisabilityAccessServiceViewTypesProvider> create(j<MAAssetCache<MADetailCMSDocument>> jVar) {
        return new MADisabilityAccessServiceViewTypesProvider_MembersInjector(jVar);
    }

    public void injectMembers(MADisabilityAccessServiceViewTypesProvider mADisabilityAccessServiceViewTypesProvider) {
        MABaseNonStandardPassDetailsViewTypesProvider_MembersInjector.injectAssetCache(mADisabilityAccessServiceViewTypesProvider, (MAAssetCache) this.assetCacheProvider.get());
    }
}
