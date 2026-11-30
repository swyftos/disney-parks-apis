package com.disney.wdpro.ma.orion.ui.pam.payments_modal.content.legal.helper;

import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_important_details.OrionCMSPreArrivalImportantDetailsDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_important_details.OrionCMSPremierImportantDetailsDocument;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class PamHalfStackRawDataDocumentProviderImpl_Factory implements e<PamHalfStackRawDataDocumentProviderImpl> {
    private final j<MagicAccessDynamicData<OrionCMSPreArrivalImportantDetailsDocument>> dynamicPreArrivalImportantDetailsDataDaoProvider;
    private final j<MagicAccessDynamicData<OrionCMSPremierImportantDetailsDocument>> dynamicPremierImportantDetailsDataDaoProvider;
    private final j<MAParkAppConfiguration> parkAppConfigurationProvider;

    private PamHalfStackRawDataDocumentProviderImpl_Factory(j<MagicAccessDynamicData<OrionCMSPreArrivalImportantDetailsDocument>> jVar, j<MagicAccessDynamicData<OrionCMSPremierImportantDetailsDocument>> jVar2, j<MAParkAppConfiguration> jVar3) {
        this.dynamicPreArrivalImportantDetailsDataDaoProvider = jVar;
        this.dynamicPremierImportantDetailsDataDaoProvider = jVar2;
        this.parkAppConfigurationProvider = jVar3;
    }

    public static PamHalfStackRawDataDocumentProviderImpl_Factory create(j<MagicAccessDynamicData<OrionCMSPreArrivalImportantDetailsDocument>> jVar, j<MagicAccessDynamicData<OrionCMSPremierImportantDetailsDocument>> jVar2, j<MAParkAppConfiguration> jVar3) {
        return new PamHalfStackRawDataDocumentProviderImpl_Factory(jVar, jVar2, jVar3);
    }

    public static PamHalfStackRawDataDocumentProviderImpl newInstance(MagicAccessDynamicData<OrionCMSPreArrivalImportantDetailsDocument> magicAccessDynamicData, MagicAccessDynamicData<OrionCMSPremierImportantDetailsDocument> magicAccessDynamicData2, MAParkAppConfiguration mAParkAppConfiguration) {
        return new PamHalfStackRawDataDocumentProviderImpl(magicAccessDynamicData, magicAccessDynamicData2, mAParkAppConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PamHalfStackRawDataDocumentProviderImpl m573get() {
        return newInstance((MagicAccessDynamicData) this.dynamicPreArrivalImportantDetailsDataDaoProvider.get(), (MagicAccessDynamicData) this.dynamicPremierImportantDetailsDataDaoProvider.get(), (MAParkAppConfiguration) this.parkAppConfigurationProvider.get());
    }
}
