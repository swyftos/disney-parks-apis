package com.disney.wdpro.ma.orion.cms.dynamicdata.oneclick.payment.order_confirmed;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionPaymentOrderConfirmedContentMapper_Factory implements e<OrionPaymentOrderConfirmedContentMapper> {
    private final j<MAAssetCache<OrionCMSDocument>> assetCacheProvider;
    private final j<o> crashHelperProvider;

    private OrionPaymentOrderConfirmedContentMapper_Factory(j<o> jVar, j<MAAssetCache<OrionCMSDocument>> jVar2) {
        this.crashHelperProvider = jVar;
        this.assetCacheProvider = jVar2;
    }

    public static OrionPaymentOrderConfirmedContentMapper_Factory create(j<o> jVar, j<MAAssetCache<OrionCMSDocument>> jVar2) {
        return new OrionPaymentOrderConfirmedContentMapper_Factory(jVar, jVar2);
    }

    public static OrionPaymentOrderConfirmedContentMapper newInstance(o oVar, MAAssetCache<OrionCMSDocument> mAAssetCache) {
        return new OrionPaymentOrderConfirmedContentMapper(oVar, mAAssetCache);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPaymentOrderConfirmedContentMapper m203get() {
        return newInstance((o) this.crashHelperProvider.get(), (MAAssetCache) this.assetCacheProvider.get());
    }
}
