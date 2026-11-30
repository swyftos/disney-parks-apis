package com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_show_party_modal;

import com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_entitlement_modal.PamPurchasedEntitlementModalScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.bundle_banner.OrionCMSBundleBannerDocument;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class PamPurchasedPartyModalScreenContentRepository_Factory implements e<PamPurchasedPartyModalScreenContentRepository> {
    private final j<MagicAccessDynamicData<OrionCMSBundleBannerDocument>> dynamicDataDatasourceProvider;
    private final j<ModelMapper<OrionCMSBundleBannerDocument, PamPurchasedEntitlementModalScreenContent>> screenContentMapperProvider;

    private PamPurchasedPartyModalScreenContentRepository_Factory(j<MagicAccessDynamicData<OrionCMSBundleBannerDocument>> jVar, j<ModelMapper<OrionCMSBundleBannerDocument, PamPurchasedEntitlementModalScreenContent>> jVar2) {
        this.dynamicDataDatasourceProvider = jVar;
        this.screenContentMapperProvider = jVar2;
    }

    public static PamPurchasedPartyModalScreenContentRepository_Factory create(j<MagicAccessDynamicData<OrionCMSBundleBannerDocument>> jVar, j<ModelMapper<OrionCMSBundleBannerDocument, PamPurchasedEntitlementModalScreenContent>> jVar2) {
        return new PamPurchasedPartyModalScreenContentRepository_Factory(jVar, jVar2);
    }

    public static PamPurchasedPartyModalScreenContentRepository newInstance(MagicAccessDynamicData<OrionCMSBundleBannerDocument> magicAccessDynamicData, ModelMapper<OrionCMSBundleBannerDocument, PamPurchasedEntitlementModalScreenContent> modelMapper) {
        return new PamPurchasedPartyModalScreenContentRepository(magicAccessDynamicData, modelMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PamPurchasedPartyModalScreenContentRepository m234get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataDatasourceProvider.get(), (ModelMapper) this.screenContentMapperProvider.get());
    }
}
