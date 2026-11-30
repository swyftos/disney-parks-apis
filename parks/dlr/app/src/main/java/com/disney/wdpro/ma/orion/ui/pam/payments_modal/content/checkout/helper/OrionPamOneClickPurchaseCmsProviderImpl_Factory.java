package com.disney.wdpro.ma.orion.ui.pam.payments_modal.content.checkout.helper;

import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.OrionCMSPreArrivalCommonDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_conflicts_messages.OrionCMSPreArrivalConflictMessageDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_media.OrionCMSPreArrivalMediaDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_common.OrionCMSPremierCommonDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_media.OrionCMSPremierMediaDocument;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPamOneClickPurchaseCmsProviderImpl_Factory implements e<OrionPamOneClickPurchaseCmsProviderImpl> {
    private final j<MagicAccessDynamicData<OrionCMSPreArrivalCommonDocument>> dynamicPreArrivalCommonDataDaoProvider;
    private final j<MagicAccessDynamicData<OrionCMSPreArrivalConflictMessageDocument>> dynamicPreArrivalConflictDataDaoProvider;
    private final j<MagicAccessDynamicData<OrionCMSPreArrivalMediaDocument>> dynamicPreArrivalMediaDataDaoProvider;
    private final j<MagicAccessDynamicData<OrionCMSPremierCommonDocument>> dynamicPremierCommonDataDaoProvider;
    private final j<MagicAccessDynamicData<OrionCMSPremierMediaDocument>> dynamicPremierMediaDaoProvider;
    private final j<MAParkAppConfiguration> parkAppConfigurationProvider;

    private OrionPamOneClickPurchaseCmsProviderImpl_Factory(j<MagicAccessDynamicData<OrionCMSPreArrivalMediaDocument>> jVar, j<MagicAccessDynamicData<OrionCMSPreArrivalConflictMessageDocument>> jVar2, j<MagicAccessDynamicData<OrionCMSPreArrivalCommonDocument>> jVar3, j<MagicAccessDynamicData<OrionCMSPremierCommonDocument>> jVar4, j<MagicAccessDynamicData<OrionCMSPremierMediaDocument>> jVar5, j<MAParkAppConfiguration> jVar6) {
        this.dynamicPreArrivalMediaDataDaoProvider = jVar;
        this.dynamicPreArrivalConflictDataDaoProvider = jVar2;
        this.dynamicPreArrivalCommonDataDaoProvider = jVar3;
        this.dynamicPremierCommonDataDaoProvider = jVar4;
        this.dynamicPremierMediaDaoProvider = jVar5;
        this.parkAppConfigurationProvider = jVar6;
    }

    public static OrionPamOneClickPurchaseCmsProviderImpl_Factory create(j<MagicAccessDynamicData<OrionCMSPreArrivalMediaDocument>> jVar, j<MagicAccessDynamicData<OrionCMSPreArrivalConflictMessageDocument>> jVar2, j<MagicAccessDynamicData<OrionCMSPreArrivalCommonDocument>> jVar3, j<MagicAccessDynamicData<OrionCMSPremierCommonDocument>> jVar4, j<MagicAccessDynamicData<OrionCMSPremierMediaDocument>> jVar5, j<MAParkAppConfiguration> jVar6) {
        return new OrionPamOneClickPurchaseCmsProviderImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static OrionPamOneClickPurchaseCmsProviderImpl newInstance(MagicAccessDynamicData<OrionCMSPreArrivalMediaDocument> magicAccessDynamicData, MagicAccessDynamicData<OrionCMSPreArrivalConflictMessageDocument> magicAccessDynamicData2, MagicAccessDynamicData<OrionCMSPreArrivalCommonDocument> magicAccessDynamicData3, MagicAccessDynamicData<OrionCMSPremierCommonDocument> magicAccessDynamicData4, MagicAccessDynamicData<OrionCMSPremierMediaDocument> magicAccessDynamicData5, MAParkAppConfiguration mAParkAppConfiguration) {
        return new OrionPamOneClickPurchaseCmsProviderImpl(magicAccessDynamicData, magicAccessDynamicData2, magicAccessDynamicData3, magicAccessDynamicData4, magicAccessDynamicData5, mAParkAppConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamOneClickPurchaseCmsProviderImpl m570get() {
        return newInstance((MagicAccessDynamicData) this.dynamicPreArrivalMediaDataDaoProvider.get(), (MagicAccessDynamicData) this.dynamicPreArrivalConflictDataDaoProvider.get(), (MagicAccessDynamicData) this.dynamicPreArrivalCommonDataDaoProvider.get(), (MagicAccessDynamicData) this.dynamicPremierCommonDataDaoProvider.get(), (MagicAccessDynamicData) this.dynamicPremierMediaDaoProvider.get(), (MAParkAppConfiguration) this.parkAppConfigurationProvider.get());
    }
}
