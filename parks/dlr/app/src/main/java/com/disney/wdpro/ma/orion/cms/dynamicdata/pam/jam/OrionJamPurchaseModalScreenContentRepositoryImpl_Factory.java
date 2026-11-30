package com.disney.wdpro.ma.orion.cms.dynamicdata.pam.jam;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.modify_multi_pass.OrionCMSModifyMultiPassDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.modify_premier.OrionCMSModifyPremierDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.modify_single_pass.OrionCMSModifySinglePassDocument;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionJamPurchaseModalScreenContentRepositoryImpl_Factory implements e<OrionJamPurchaseModalScreenContentRepositoryImpl> {
    private final j<o> crashHelperProvider;
    private final j<MagicAccessDynamicData<OrionCMSModifyMultiPassDocument>> dynamicDataMultiPassDatasourceProvider;
    private final j<MagicAccessDynamicData<OrionCMSModifyPremierDocument>> dynamicDataPremierDatasourceProvider;
    private final j<MagicAccessDynamicData<OrionCMSModifySinglePassDocument>> dynamicDataSinglePassDatasourceProvider;
    private final j<MagicAccessDynamicData<OrionCMSDocument>> orionCmsDynamicDataProvider;
    private final j<ModelMapper<OrionJamPurchaseModalScreenContentRepositoryImpl.JamGuestScreenContent, OrionJamPurchaseModalScreenContent>> screenContentMapperProvider;

    private OrionJamPurchaseModalScreenContentRepositoryImpl_Factory(j<MagicAccessDynamicData<OrionCMSModifyMultiPassDocument>> jVar, j<MagicAccessDynamicData<OrionCMSModifyPremierDocument>> jVar2, j<MagicAccessDynamicData<OrionCMSModifySinglePassDocument>> jVar3, j<MagicAccessDynamicData<OrionCMSDocument>> jVar4, j<ModelMapper<OrionJamPurchaseModalScreenContentRepositoryImpl.JamGuestScreenContent, OrionJamPurchaseModalScreenContent>> jVar5, j<o> jVar6) {
        this.dynamicDataMultiPassDatasourceProvider = jVar;
        this.dynamicDataPremierDatasourceProvider = jVar2;
        this.dynamicDataSinglePassDatasourceProvider = jVar3;
        this.orionCmsDynamicDataProvider = jVar4;
        this.screenContentMapperProvider = jVar5;
        this.crashHelperProvider = jVar6;
    }

    public static OrionJamPurchaseModalScreenContentRepositoryImpl_Factory create(j<MagicAccessDynamicData<OrionCMSModifyMultiPassDocument>> jVar, j<MagicAccessDynamicData<OrionCMSModifyPremierDocument>> jVar2, j<MagicAccessDynamicData<OrionCMSModifySinglePassDocument>> jVar3, j<MagicAccessDynamicData<OrionCMSDocument>> jVar4, j<ModelMapper<OrionJamPurchaseModalScreenContentRepositoryImpl.JamGuestScreenContent, OrionJamPurchaseModalScreenContent>> jVar5, j<o> jVar6) {
        return new OrionJamPurchaseModalScreenContentRepositoryImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static OrionJamPurchaseModalScreenContentRepositoryImpl newInstance(MagicAccessDynamicData<OrionCMSModifyMultiPassDocument> magicAccessDynamicData, MagicAccessDynamicData<OrionCMSModifyPremierDocument> magicAccessDynamicData2, MagicAccessDynamicData<OrionCMSModifySinglePassDocument> magicAccessDynamicData3, MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData4, ModelMapper<OrionJamPurchaseModalScreenContentRepositoryImpl.JamGuestScreenContent, OrionJamPurchaseModalScreenContent> modelMapper, o oVar) {
        return new OrionJamPurchaseModalScreenContentRepositoryImpl(magicAccessDynamicData, magicAccessDynamicData2, magicAccessDynamicData3, magicAccessDynamicData4, modelMapper, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionJamPurchaseModalScreenContentRepositoryImpl m208get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataMultiPassDatasourceProvider.get(), (MagicAccessDynamicData) this.dynamicDataPremierDatasourceProvider.get(), (MagicAccessDynamicData) this.dynamicDataSinglePassDatasourceProvider.get(), (MagicAccessDynamicData) this.orionCmsDynamicDataProvider.get(), (ModelMapper) this.screenContentMapperProvider.get(), (o) this.crashHelperProvider.get());
    }
}
