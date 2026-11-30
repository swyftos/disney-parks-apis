package com.disney.wdpro.ma.orion.cms.dynamicdata.oneclick.payment.order_confirmed;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.PaymentConfirmed;
import com.disney.wdpro.ma.orion.cms.dynamicdata.configuration.OrionRawCmsConfiguration;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionPaymentOrderConfirmedScreenContentRepository_Factory implements e<OrionPaymentOrderConfirmedScreenContentRepository> {
    private final j<MagicAccessDynamicData<OrionRawCmsConfiguration>> configDaoProvider;
    private final j<o> crashHelperProvider;
    private final j<MagicAccessDynamicData<OrionCMSDocument>> documentDaoProvider;
    private final j<ModelMapper<PaymentConfirmed, OrionPaymentOrderConfirmedScreenContent>> mapperProvider;

    private OrionPaymentOrderConfirmedScreenContentRepository_Factory(j<o> jVar, j<MagicAccessDynamicData<OrionCMSDocument>> jVar2, j<MagicAccessDynamicData<OrionRawCmsConfiguration>> jVar3, j<ModelMapper<PaymentConfirmed, OrionPaymentOrderConfirmedScreenContent>> jVar4) {
        this.crashHelperProvider = jVar;
        this.documentDaoProvider = jVar2;
        this.configDaoProvider = jVar3;
        this.mapperProvider = jVar4;
    }

    public static OrionPaymentOrderConfirmedScreenContentRepository_Factory create(j<o> jVar, j<MagicAccessDynamicData<OrionCMSDocument>> jVar2, j<MagicAccessDynamicData<OrionRawCmsConfiguration>> jVar3, j<ModelMapper<PaymentConfirmed, OrionPaymentOrderConfirmedScreenContent>> jVar4) {
        return new OrionPaymentOrderConfirmedScreenContentRepository_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static OrionPaymentOrderConfirmedScreenContentRepository newInstance(o oVar, MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, MagicAccessDynamicData<OrionRawCmsConfiguration> magicAccessDynamicData2, ModelMapper<PaymentConfirmed, OrionPaymentOrderConfirmedScreenContent> modelMapper) {
        return new OrionPaymentOrderConfirmedScreenContentRepository(oVar, magicAccessDynamicData, magicAccessDynamicData2, modelMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPaymentOrderConfirmedScreenContentRepository m204get() {
        return newInstance((o) this.crashHelperProvider.get(), (MagicAccessDynamicData) this.documentDaoProvider.get(), (MagicAccessDynamicData) this.configDaoProvider.get(), (ModelMapper) this.mapperProvider.get());
    }
}
