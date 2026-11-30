package com.disney.wdpro.ma.orion.cms.dynamicdata.oneclick.payment.order_confirmed.v2;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionCMSGeniePlusV2Document;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionPaymentOrderConfirmedV2ToContentMapper_Factory implements e<OrionPaymentOrderConfirmedV2ToContentMapper> {
    private final j<MAAssetCache<OrionCMSGeniePlusV2Document>> assetCacheProvider;
    private final j<o> crashHelperProvider;

    private OrionPaymentOrderConfirmedV2ToContentMapper_Factory(j<o> jVar, j<MAAssetCache<OrionCMSGeniePlusV2Document>> jVar2) {
        this.crashHelperProvider = jVar;
        this.assetCacheProvider = jVar2;
    }

    public static OrionPaymentOrderConfirmedV2ToContentMapper_Factory create(j<o> jVar, j<MAAssetCache<OrionCMSGeniePlusV2Document>> jVar2) {
        return new OrionPaymentOrderConfirmedV2ToContentMapper_Factory(jVar, jVar2);
    }

    public static OrionPaymentOrderConfirmedV2ToContentMapper newInstance(o oVar, MAAssetCache<OrionCMSGeniePlusV2Document> mAAssetCache) {
        return new OrionPaymentOrderConfirmedV2ToContentMapper(oVar, mAAssetCache);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPaymentOrderConfirmedV2ToContentMapper m205get() {
        return newInstance((o) this.crashHelperProvider.get(), (MAAssetCache) this.assetCacheProvider.get());
    }
}
