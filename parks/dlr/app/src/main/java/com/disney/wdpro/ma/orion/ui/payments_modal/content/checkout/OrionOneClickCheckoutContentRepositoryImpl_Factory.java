package com.disney.wdpro.ma.orion.ui.payments_modal.content.checkout;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.configuration.OrionRawCmsConfiguration;
import com.disney.wdpro.ma.orion.payments.data.content.OrionOneClickPaymentScreenContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionOneClickCheckoutContentRepositoryImpl_Factory implements e<OrionOneClickCheckoutContentRepositoryImpl> {
    private final j<MagicAccessDynamicData<OrionRawCmsConfiguration>> configDaoProvider;
    private final j<MagicAccessDynamicData<OrionCMSDocument>> dynamicDataDaoProvider;
    private final j<ModelMapper<OneClickPurchaseCmsInfo, OrionOneClickPaymentScreenContent>> mapperProvider;

    private OrionOneClickCheckoutContentRepositoryImpl_Factory(j<MagicAccessDynamicData<OrionCMSDocument>> jVar, j<MagicAccessDynamicData<OrionRawCmsConfiguration>> jVar2, j<ModelMapper<OneClickPurchaseCmsInfo, OrionOneClickPaymentScreenContent>> jVar3) {
        this.dynamicDataDaoProvider = jVar;
        this.configDaoProvider = jVar2;
        this.mapperProvider = jVar3;
    }

    public static OrionOneClickCheckoutContentRepositoryImpl_Factory create(j<MagicAccessDynamicData<OrionCMSDocument>> jVar, j<MagicAccessDynamicData<OrionRawCmsConfiguration>> jVar2, j<ModelMapper<OneClickPurchaseCmsInfo, OrionOneClickPaymentScreenContent>> jVar3) {
        return new OrionOneClickCheckoutContentRepositoryImpl_Factory(jVar, jVar2, jVar3);
    }

    public static OrionOneClickCheckoutContentRepositoryImpl newInstance(MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, MagicAccessDynamicData<OrionRawCmsConfiguration> magicAccessDynamicData2, ModelMapper<OneClickPurchaseCmsInfo, OrionOneClickPaymentScreenContent> modelMapper) {
        return new OrionOneClickCheckoutContentRepositoryImpl(magicAccessDynamicData, magicAccessDynamicData2, modelMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionOneClickCheckoutContentRepositoryImpl m715get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataDaoProvider.get(), (MagicAccessDynamicData) this.configDaoProvider.get(), (ModelMapper) this.mapperProvider.get());
    }
}
