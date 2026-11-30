package com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_entitlement_modal.helper;

import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.bundle_banner.OrionCMSBundleBannerDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.OrionCMSPreArrivalCommonDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_common.OrionCMSPremierCommonDocument;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class PamDocumentProviderImpl_Factory implements e<PamDocumentProviderImpl> {
    private final j<MagicAccessDynamicData<OrionCMSBundleBannerDocument>> dynamicBannerDataDatasourceProvider;
    private final j<MagicAccessDynamicData<OrionCMSPreArrivalCommonDocument>> dynamicPreArrivalDataDatasourceProvider;
    private final j<MagicAccessDynamicData<OrionCMSPremierCommonDocument>> dynamicPremierDataDatasourceProvider;
    private final j<MAParkAppConfiguration> parkAppConfigurationProvider;

    private PamDocumentProviderImpl_Factory(j<MagicAccessDynamicData<OrionCMSBundleBannerDocument>> jVar, j<MagicAccessDynamicData<OrionCMSPreArrivalCommonDocument>> jVar2, j<MagicAccessDynamicData<OrionCMSPremierCommonDocument>> jVar3, j<MAParkAppConfiguration> jVar4) {
        this.dynamicBannerDataDatasourceProvider = jVar;
        this.dynamicPreArrivalDataDatasourceProvider = jVar2;
        this.dynamicPremierDataDatasourceProvider = jVar3;
        this.parkAppConfigurationProvider = jVar4;
    }

    public static PamDocumentProviderImpl_Factory create(j<MagicAccessDynamicData<OrionCMSBundleBannerDocument>> jVar, j<MagicAccessDynamicData<OrionCMSPreArrivalCommonDocument>> jVar2, j<MagicAccessDynamicData<OrionCMSPremierCommonDocument>> jVar3, j<MAParkAppConfiguration> jVar4) {
        return new PamDocumentProviderImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static PamDocumentProviderImpl newInstance(MagicAccessDynamicData<OrionCMSBundleBannerDocument> magicAccessDynamicData, MagicAccessDynamicData<OrionCMSPreArrivalCommonDocument> magicAccessDynamicData2, MagicAccessDynamicData<OrionCMSPremierCommonDocument> magicAccessDynamicData3, MAParkAppConfiguration mAParkAppConfiguration) {
        return new PamDocumentProviderImpl(magicAccessDynamicData, magicAccessDynamicData2, magicAccessDynamicData3, mAParkAppConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PamDocumentProviderImpl m231get() {
        return newInstance((MagicAccessDynamicData) this.dynamicBannerDataDatasourceProvider.get(), (MagicAccessDynamicData) this.dynamicPreArrivalDataDatasourceProvider.get(), (MagicAccessDynamicData) this.dynamicPremierDataDatasourceProvider.get(), (MAParkAppConfiguration) this.parkAppConfigurationProvider.get());
    }
}
