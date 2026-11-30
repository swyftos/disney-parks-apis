package com.disney.wdpro.ma.das.cms.dynamicdata.cancel_party;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.das.cms.dynamicdata.CancelParty;
import com.disney.wdpro.ma.das.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.das.cms.dynamicdata.common.content.DasCommonScreenContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class DasCancelPartyScreenContentRepository_Factory implements e<DasCancelPartyScreenContentRepository> {
    private final j<ModelMapper<CancelParty, DasCancelPartySpecificContent>> cancelPartyMapperProvider;
    private final j<ModelMapper<CommonContent, DasCommonScreenContent>> commonMapperProvider;
    private final j<o> crashHelperProvider;
    private final j<MagicAccessDynamicData<DasCMSDocument>> dynamicDataDaoProvider;

    private DasCancelPartyScreenContentRepository_Factory(j<MagicAccessDynamicData<DasCMSDocument>> jVar, j<ModelMapper<CancelParty, DasCancelPartySpecificContent>> jVar2, j<ModelMapper<CommonContent, DasCommonScreenContent>> jVar3, j<o> jVar4) {
        this.dynamicDataDaoProvider = jVar;
        this.cancelPartyMapperProvider = jVar2;
        this.commonMapperProvider = jVar3;
        this.crashHelperProvider = jVar4;
    }

    public static DasCancelPartyScreenContentRepository_Factory create(j<MagicAccessDynamicData<DasCMSDocument>> jVar, j<ModelMapper<CancelParty, DasCancelPartySpecificContent>> jVar2, j<ModelMapper<CommonContent, DasCommonScreenContent>> jVar3, j<o> jVar4) {
        return new DasCancelPartyScreenContentRepository_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static DasCancelPartyScreenContentRepository newInstance(MagicAccessDynamicData<DasCMSDocument> magicAccessDynamicData, ModelMapper<CancelParty, DasCancelPartySpecificContent> modelMapper, ModelMapper<CommonContent, DasCommonScreenContent> modelMapper2, o oVar) {
        return new DasCancelPartyScreenContentRepository(magicAccessDynamicData, modelMapper, modelMapper2, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasCancelPartyScreenContentRepository m207get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataDaoProvider.get(), (ModelMapper) this.cancelPartyMapperProvider.get(), (ModelMapper) this.commonMapperProvider.get(), (o) this.crashHelperProvider.get());
    }
}
