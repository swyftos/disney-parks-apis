package com.disney.wdpro.ma.orion.cms.dynamicdata.oneclick.payment.order_confirmed.v2;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.configuration.OrionRawCmsConfiguration;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionCMSGeniePlusV2Document;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieOrderConfirmedV2RawContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class PaymentConfirmedV2ScreenContentRepository_Factory implements e<PaymentConfirmedV2ScreenContentRepository> {
    private final j<MagicAccessDynamicData<OrionRawCmsConfiguration>> configDaoProvider;
    private final j<o> crashHelperProvider;
    private final j<MagicAccessDynamicData<OrionCMSGeniePlusV2Document>> dynamicDataDaoProvider;
    private final j<MagicAccessDynamicData<OrionCMSDocument>> orionCmsDaoProvider;
    private final j<ModelMapper<OrionGenieOrderConfirmedV2RawContent, OrionPaymentOrderConfirmedV2ScreenContent>> screenContentMapperProvider;

    private PaymentConfirmedV2ScreenContentRepository_Factory(j<o> jVar, j<MagicAccessDynamicData<OrionCMSGeniePlusV2Document>> jVar2, j<MagicAccessDynamicData<OrionCMSDocument>> jVar3, j<MagicAccessDynamicData<OrionRawCmsConfiguration>> jVar4, j<ModelMapper<OrionGenieOrderConfirmedV2RawContent, OrionPaymentOrderConfirmedV2ScreenContent>> jVar5) {
        this.crashHelperProvider = jVar;
        this.dynamicDataDaoProvider = jVar2;
        this.orionCmsDaoProvider = jVar3;
        this.configDaoProvider = jVar4;
        this.screenContentMapperProvider = jVar5;
    }

    public static PaymentConfirmedV2ScreenContentRepository_Factory create(j<o> jVar, j<MagicAccessDynamicData<OrionCMSGeniePlusV2Document>> jVar2, j<MagicAccessDynamicData<OrionCMSDocument>> jVar3, j<MagicAccessDynamicData<OrionRawCmsConfiguration>> jVar4, j<ModelMapper<OrionGenieOrderConfirmedV2RawContent, OrionPaymentOrderConfirmedV2ScreenContent>> jVar5) {
        return new PaymentConfirmedV2ScreenContentRepository_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static PaymentConfirmedV2ScreenContentRepository newInstance(o oVar, MagicAccessDynamicData<OrionCMSGeniePlusV2Document> magicAccessDynamicData, MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData2, MagicAccessDynamicData<OrionRawCmsConfiguration> magicAccessDynamicData3, ModelMapper<OrionGenieOrderConfirmedV2RawContent, OrionPaymentOrderConfirmedV2ScreenContent> modelMapper) {
        return new PaymentConfirmedV2ScreenContentRepository(oVar, magicAccessDynamicData, magicAccessDynamicData2, magicAccessDynamicData3, modelMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentConfirmedV2ScreenContentRepository m206get() {
        return newInstance((o) this.crashHelperProvider.get(), (MagicAccessDynamicData) this.dynamicDataDaoProvider.get(), (MagicAccessDynamicData) this.orionCmsDaoProvider.get(), (MagicAccessDynamicData) this.configDaoProvider.get(), (ModelMapper) this.screenContentMapperProvider.get());
    }
}
