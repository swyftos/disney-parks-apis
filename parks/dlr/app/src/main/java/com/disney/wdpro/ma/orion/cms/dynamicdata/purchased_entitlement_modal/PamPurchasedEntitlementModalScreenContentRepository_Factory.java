package com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_entitlement_modal;

import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.bundle_banner.OrionCMSBundleBannerDocument;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class PamPurchasedEntitlementModalScreenContentRepository_Factory implements e<PamPurchasedEntitlementModalScreenContentRepository> {
    private final j<MagicAccessDynamicData<OrionCMSBundleBannerDocument>> dynamicDataDatasourceProvider;
    private final j<ModelMapper<OrionCMSBundleBannerDocument, PamPurchasedEntitlementModalScreenContent>> screenContentMapperProvider;

    private PamPurchasedEntitlementModalScreenContentRepository_Factory(j<MagicAccessDynamicData<OrionCMSBundleBannerDocument>> jVar, j<ModelMapper<OrionCMSBundleBannerDocument, PamPurchasedEntitlementModalScreenContent>> jVar2) {
        this.dynamicDataDatasourceProvider = jVar;
        this.screenContentMapperProvider = jVar2;
    }

    public static PamPurchasedEntitlementModalScreenContentRepository_Factory create(j<MagicAccessDynamicData<OrionCMSBundleBannerDocument>> jVar, j<ModelMapper<OrionCMSBundleBannerDocument, PamPurchasedEntitlementModalScreenContent>> jVar2) {
        return new PamPurchasedEntitlementModalScreenContentRepository_Factory(jVar, jVar2);
    }

    public static PamPurchasedEntitlementModalScreenContentRepository newInstance(MagicAccessDynamicData<OrionCMSBundleBannerDocument> magicAccessDynamicData, ModelMapper<OrionCMSBundleBannerDocument, PamPurchasedEntitlementModalScreenContent> modelMapper) {
        return new PamPurchasedEntitlementModalScreenContentRepository(magicAccessDynamicData, modelMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PamPurchasedEntitlementModalScreenContentRepository m230get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataDatasourceProvider.get(), (ModelMapper) this.screenContentMapperProvider.get());
    }
}
