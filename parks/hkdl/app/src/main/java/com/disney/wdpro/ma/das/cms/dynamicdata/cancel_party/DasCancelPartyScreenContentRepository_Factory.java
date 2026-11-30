package com.disney.wdpro.ma.das.cms.dynamicdata.cancel_party;

import com.disney.wdpro.ma.das.cms.dynamicdata.CancelParty;
import com.disney.wdpro.ma.das.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.das.cms.dynamicdata.common.content.DasCommonScreenContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import dl0.e;
import dl0.j;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public final class DasCancelPartyScreenContentRepository_Factory implements e<DasCancelPartyScreenContentRepository> {
    private final j<ModelMapper<CancelParty, DasCancelPartySpecificContent>> cancelPartyMapperProvider;
    private final j<ModelMapper<CommonContent, DasCommonScreenContent>> commonMapperProvider;
    private final j<n> crashHelperProvider;
    private final j<MagicAccessDynamicData<DasCMSDocument>> dynamicDataDaoProvider;

    private DasCancelPartyScreenContentRepository_Factory(j<MagicAccessDynamicData<DasCMSDocument>> jVar, j<ModelMapper<CancelParty, DasCancelPartySpecificContent>> jVar2, j<ModelMapper<CommonContent, DasCommonScreenContent>> jVar3, j<n> jVar4) {
        this.dynamicDataDaoProvider = jVar;
        this.cancelPartyMapperProvider = jVar2;
        this.commonMapperProvider = jVar3;
        this.crashHelperProvider = jVar4;
    }

    public static DasCancelPartyScreenContentRepository_Factory create(j<MagicAccessDynamicData<DasCMSDocument>> jVar, j<ModelMapper<CancelParty, DasCancelPartySpecificContent>> jVar2, j<ModelMapper<CommonContent, DasCommonScreenContent>> jVar3, j<n> jVar4) {
        return new DasCancelPartyScreenContentRepository_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static DasCancelPartyScreenContentRepository newInstance(MagicAccessDynamicData<DasCMSDocument> magicAccessDynamicData, ModelMapper<CancelParty, DasCancelPartySpecificContent> modelMapper, ModelMapper<CommonContent, DasCommonScreenContent> modelMapper2, n nVar) {
        return new DasCancelPartyScreenContentRepository(magicAccessDynamicData, modelMapper, modelMapper2, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasCancelPartyScreenContentRepository m10get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataDaoProvider.get(), (ModelMapper) this.cancelPartyMapperProvider.get(), (ModelMapper) this.commonMapperProvider.get(), (n) this.crashHelperProvider.get());
    }
}
