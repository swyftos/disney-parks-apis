package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.legal.helper;

import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_important_details.OrionCMSPreArrivalImportantDetailsDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_important_details.OrionCMSPremierImportantDetailsDocument;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class PamDocumentLegalDetailsProviderImpl_Factory implements e<PamDocumentLegalDetailsProviderImpl> {
    private final j<MagicAccessDynamicData<OrionCMSPreArrivalImportantDetailsDocument>> dynamicPreArrivalImportantDetailsDataDaoProvider;
    private final j<MagicAccessDynamicData<OrionCMSPremierImportantDetailsDocument>> dynamicPremierImportantDetailsDataDaoProvider;
    private final j<MAParkAppConfiguration> parkAppConfigurationProvider;

    private PamDocumentLegalDetailsProviderImpl_Factory(j<MagicAccessDynamicData<OrionCMSPreArrivalImportantDetailsDocument>> jVar, j<MagicAccessDynamicData<OrionCMSPremierImportantDetailsDocument>> jVar2, j<MAParkAppConfiguration> jVar3) {
        this.dynamicPreArrivalImportantDetailsDataDaoProvider = jVar;
        this.dynamicPremierImportantDetailsDataDaoProvider = jVar2;
        this.parkAppConfigurationProvider = jVar3;
    }

    public static PamDocumentLegalDetailsProviderImpl_Factory create(j<MagicAccessDynamicData<OrionCMSPreArrivalImportantDetailsDocument>> jVar, j<MagicAccessDynamicData<OrionCMSPremierImportantDetailsDocument>> jVar2, j<MAParkAppConfiguration> jVar3) {
        return new PamDocumentLegalDetailsProviderImpl_Factory(jVar, jVar2, jVar3);
    }

    public static PamDocumentLegalDetailsProviderImpl newInstance(MagicAccessDynamicData<OrionCMSPreArrivalImportantDetailsDocument> magicAccessDynamicData, MagicAccessDynamicData<OrionCMSPremierImportantDetailsDocument> magicAccessDynamicData2, MAParkAppConfiguration mAParkAppConfiguration) {
        return new PamDocumentLegalDetailsProviderImpl(magicAccessDynamicData, magicAccessDynamicData2, mAParkAppConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PamDocumentLegalDetailsProviderImpl m250get() {
        return newInstance((MagicAccessDynamicData) this.dynamicPreArrivalImportantDetailsDataDaoProvider.get(), (MagicAccessDynamicData) this.dynamicPremierImportantDetailsDataDaoProvider.get(), (MAParkAppConfiguration) this.parkAppConfigurationProvider.get());
    }
}
