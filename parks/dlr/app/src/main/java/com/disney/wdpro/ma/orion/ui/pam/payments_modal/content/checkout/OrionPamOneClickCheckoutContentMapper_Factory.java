package com.disney.wdpro.ma.orion.ui.pam.payments_modal.content.checkout;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPamOneClickCheckoutContentMapper_Factory implements e<OrionPamOneClickCheckoutContentMapper> {
    private final j<MAAssetCache<OrionCMSDocument>> assetCacheProvider;
    private final j<MagicAccessDynamicData<OrionCMSDocument>> cmsDynamicDataProvider;

    private OrionPamOneClickCheckoutContentMapper_Factory(j<MAAssetCache<OrionCMSDocument>> jVar, j<MagicAccessDynamicData<OrionCMSDocument>> jVar2) {
        this.assetCacheProvider = jVar;
        this.cmsDynamicDataProvider = jVar2;
    }

    public static OrionPamOneClickCheckoutContentMapper_Factory create(j<MAAssetCache<OrionCMSDocument>> jVar, j<MagicAccessDynamicData<OrionCMSDocument>> jVar2) {
        return new OrionPamOneClickCheckoutContentMapper_Factory(jVar, jVar2);
    }

    public static OrionPamOneClickCheckoutContentMapper newInstance(MAAssetCache<OrionCMSDocument> mAAssetCache, MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData) {
        return new OrionPamOneClickCheckoutContentMapper(mAAssetCache, magicAccessDynamicData);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamOneClickCheckoutContentMapper m568get() {
        return newInstance((MAAssetCache) this.assetCacheProvider.get(), (MagicAccessDynamicData) this.cmsDynamicDataProvider.get());
    }
}
