package com.disney.wdpro.ma.detail.ui.detail.nonstandard.viewtypesprovider;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class MABaseNonStandardPassDetailsViewTypesProvider_MembersInjector implements b<MABaseNonStandardPassDetailsViewTypesProvider> {
    private final j<MAAssetCache<MADetailCMSDocument>> assetCacheProvider;

    private MABaseNonStandardPassDetailsViewTypesProvider_MembersInjector(j<MAAssetCache<MADetailCMSDocument>> jVar) {
        this.assetCacheProvider = jVar;
    }

    public static b<MABaseNonStandardPassDetailsViewTypesProvider> create(j<MAAssetCache<MADetailCMSDocument>> jVar) {
        return new MABaseNonStandardPassDetailsViewTypesProvider_MembersInjector(jVar);
    }

    public static void injectAssetCache(MABaseNonStandardPassDetailsViewTypesProvider mABaseNonStandardPassDetailsViewTypesProvider, MAAssetCache<MADetailCMSDocument> mAAssetCache) {
        mABaseNonStandardPassDetailsViewTypesProvider.assetCache = mAAssetCache;
    }

    public void injectMembers(MABaseNonStandardPassDetailsViewTypesProvider mABaseNonStandardPassDetailsViewTypesProvider) {
        injectAssetCache(mABaseNonStandardPassDetailsViewTypesProvider, (MAAssetCache) this.assetCacheProvider.get());
    }
}
