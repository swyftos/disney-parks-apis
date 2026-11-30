package com.disney.wdpro.ma.detail.ui.detail.nonstandard.viewtypesprovider;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class MAFDSViewTypesProvider_MembersInjector implements b<MAFDSViewTypesProvider> {
    private final j<MAAssetCache<MADetailCMSDocument>> assetCacheProvider;

    private MAFDSViewTypesProvider_MembersInjector(j<MAAssetCache<MADetailCMSDocument>> jVar) {
        this.assetCacheProvider = jVar;
    }

    public static b<MAFDSViewTypesProvider> create(j<MAAssetCache<MADetailCMSDocument>> jVar) {
        return new MAFDSViewTypesProvider_MembersInjector(jVar);
    }

    public void injectMembers(MAFDSViewTypesProvider mAFDSViewTypesProvider) {
        MABaseNonStandardPassDetailsViewTypesProvider_MembersInjector.injectAssetCache(mAFDSViewTypesProvider, (MAAssetCache) this.assetCacheProvider.get());
    }
}
