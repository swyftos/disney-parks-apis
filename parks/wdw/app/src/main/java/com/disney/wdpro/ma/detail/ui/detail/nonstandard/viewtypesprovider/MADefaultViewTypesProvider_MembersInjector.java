package com.disney.wdpro.ma.detail.ui.detail.nonstandard.viewtypesprovider;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import im0.b;
import jm0.j;

/* JADX INFO: loaded from: classes8.dex */
public final class MADefaultViewTypesProvider_MembersInjector implements b<MADefaultViewTypesProvider> {
    private final j<MAAssetCache<MADetailCMSDocument>> assetCacheProvider;

    private MADefaultViewTypesProvider_MembersInjector(j<MAAssetCache<MADetailCMSDocument>> jVar) {
        this.assetCacheProvider = jVar;
    }

    public static b<MADefaultViewTypesProvider> create(j<MAAssetCache<MADetailCMSDocument>> jVar) {
        return new MADefaultViewTypesProvider_MembersInjector(jVar);
    }

    public void injectMembers(MADefaultViewTypesProvider mADefaultViewTypesProvider) {
        MABaseNonStandardPassDetailsViewTypesProvider_MembersInjector.injectAssetCache(mADefaultViewTypesProvider, (MAAssetCache) this.assetCacheProvider.get());
    }
}
