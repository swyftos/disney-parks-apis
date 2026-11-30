package com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_show_party_modal.helper;

import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.OrionCMSPreArrivalCommonDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_common.OrionCMSPremierCommonDocument;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class PamShowPartyDocumentProviderImpl_Factory implements e<PamShowPartyDocumentProviderImpl> {
    private final j<MagicAccessDynamicData<OrionCMSPreArrivalCommonDocument>> dynamicPreArrivalDataDatasourceProvider;
    private final j<MagicAccessDynamicData<OrionCMSPremierCommonDocument>> dynamicPremierDataDatasourceProvider;
    private final j<MAParkAppConfiguration> parkAppConfigurationProvider;

    private PamShowPartyDocumentProviderImpl_Factory(j<MagicAccessDynamicData<OrionCMSPreArrivalCommonDocument>> jVar, j<MagicAccessDynamicData<OrionCMSPremierCommonDocument>> jVar2, j<MAParkAppConfiguration> jVar3) {
        this.dynamicPreArrivalDataDatasourceProvider = jVar;
        this.dynamicPremierDataDatasourceProvider = jVar2;
        this.parkAppConfigurationProvider = jVar3;
    }

    public static PamShowPartyDocumentProviderImpl_Factory create(j<MagicAccessDynamicData<OrionCMSPreArrivalCommonDocument>> jVar, j<MagicAccessDynamicData<OrionCMSPremierCommonDocument>> jVar2, j<MAParkAppConfiguration> jVar3) {
        return new PamShowPartyDocumentProviderImpl_Factory(jVar, jVar2, jVar3);
    }

    public static PamShowPartyDocumentProviderImpl newInstance(MagicAccessDynamicData<OrionCMSPreArrivalCommonDocument> magicAccessDynamicData, MagicAccessDynamicData<OrionCMSPremierCommonDocument> magicAccessDynamicData2, MAParkAppConfiguration mAParkAppConfiguration) {
        return new PamShowPartyDocumentProviderImpl(magicAccessDynamicData, magicAccessDynamicData2, mAParkAppConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PamShowPartyDocumentProviderImpl m235get() {
        return newInstance((MagicAccessDynamicData) this.dynamicPreArrivalDataDatasourceProvider.get(), (MagicAccessDynamicData) this.dynamicPremierDataDatasourceProvider.get(), (MAParkAppConfiguration) this.parkAppConfigurationProvider.get());
    }
}
