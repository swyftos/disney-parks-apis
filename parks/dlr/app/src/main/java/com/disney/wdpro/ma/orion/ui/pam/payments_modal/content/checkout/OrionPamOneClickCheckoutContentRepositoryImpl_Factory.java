package com.disney.wdpro.ma.orion.ui.pam.payments_modal.content.checkout;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.configuration.OrionRawCmsConfiguration;
import com.disney.wdpro.ma.orion.domain.repositories.planning.flowtype.PamFlowTypeRepository;
import com.disney.wdpro.ma.orion.pam.payments.data.content.OrionPamOneClickPaymentScreenContent;
import com.disney.wdpro.ma.orion.ui.pam.payments_modal.content.checkout.helper.OrionPamOneClickPurchaseCmsProvider;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPamOneClickCheckoutContentRepositoryImpl_Factory implements e<OrionPamOneClickCheckoutContentRepositoryImpl> {
    private final j<MagicAccessDynamicData<OrionRawCmsConfiguration>> configDaoProvider;
    private final j<o> crashHelperProvider;
    private final j<MagicAccessDynamicData<OrionCMSDocument>> dynamicDataDaoProvider;
    private final j<ModelMapper<OneClickPurchaseCmsInfo, OrionPamOneClickPaymentScreenContent>> mapperProvider;
    private final j<PamFlowTypeRepository> pamFlowTypeRepoProvider;
    private final j<OrionPamOneClickPurchaseCmsProvider> pamOneClickPurchaseCmsProvider;

    private OrionPamOneClickCheckoutContentRepositoryImpl_Factory(j<MagicAccessDynamicData<OrionCMSDocument>> jVar, j<OrionPamOneClickPurchaseCmsProvider> jVar2, j<MagicAccessDynamicData<OrionRawCmsConfiguration>> jVar3, j<ModelMapper<OneClickPurchaseCmsInfo, OrionPamOneClickPaymentScreenContent>> jVar4, j<o> jVar5, j<PamFlowTypeRepository> jVar6) {
        this.dynamicDataDaoProvider = jVar;
        this.pamOneClickPurchaseCmsProvider = jVar2;
        this.configDaoProvider = jVar3;
        this.mapperProvider = jVar4;
        this.crashHelperProvider = jVar5;
        this.pamFlowTypeRepoProvider = jVar6;
    }

    public static OrionPamOneClickCheckoutContentRepositoryImpl_Factory create(j<MagicAccessDynamicData<OrionCMSDocument>> jVar, j<OrionPamOneClickPurchaseCmsProvider> jVar2, j<MagicAccessDynamicData<OrionRawCmsConfiguration>> jVar3, j<ModelMapper<OneClickPurchaseCmsInfo, OrionPamOneClickPaymentScreenContent>> jVar4, j<o> jVar5, j<PamFlowTypeRepository> jVar6) {
        return new OrionPamOneClickCheckoutContentRepositoryImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static OrionPamOneClickCheckoutContentRepositoryImpl newInstance(MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, OrionPamOneClickPurchaseCmsProvider orionPamOneClickPurchaseCmsProvider, MagicAccessDynamicData<OrionRawCmsConfiguration> magicAccessDynamicData2, ModelMapper<OneClickPurchaseCmsInfo, OrionPamOneClickPaymentScreenContent> modelMapper, o oVar, PamFlowTypeRepository pamFlowTypeRepository) {
        return new OrionPamOneClickCheckoutContentRepositoryImpl(magicAccessDynamicData, orionPamOneClickPurchaseCmsProvider, magicAccessDynamicData2, modelMapper, oVar, pamFlowTypeRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamOneClickCheckoutContentRepositoryImpl m569get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataDaoProvider.get(), (OrionPamOneClickPurchaseCmsProvider) this.pamOneClickPurchaseCmsProvider.get(), (MagicAccessDynamicData) this.configDaoProvider.get(), (ModelMapper) this.mapperProvider.get(), (o) this.crashHelperProvider.get(), (PamFlowTypeRepository) this.pamFlowTypeRepoProvider.get());
    }
}
