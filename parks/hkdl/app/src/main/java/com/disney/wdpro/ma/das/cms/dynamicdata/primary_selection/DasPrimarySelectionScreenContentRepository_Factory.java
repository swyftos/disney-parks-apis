package com.disney.wdpro.ma.das.cms.dynamicdata.primary_selection;

import com.disney.wdpro.ma.das.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.das.cms.dynamicdata.PrimaryGuest;
import com.disney.wdpro.ma.das.cms.dynamicdata.common.content.DasCommonScreenContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import dl0.e;
import dl0.j;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public final class DasPrimarySelectionScreenContentRepository_Factory implements e<DasPrimarySelectionScreenContentRepository> {
    private final j<ModelMapper<CommonContent, DasCommonScreenContent>> commonMapperProvider;
    private final j<n> crashHelperProvider;
    private final j<MagicAccessDynamicData<DasCMSDocument>> dynamicDataDaoProvider;
    private final j<ModelMapper<PrimaryGuest, DasPrimarySelectionSpecificContent>> primarySelectionMapperProvider;

    private DasPrimarySelectionScreenContentRepository_Factory(j<MagicAccessDynamicData<DasCMSDocument>> jVar, j<ModelMapper<PrimaryGuest, DasPrimarySelectionSpecificContent>> jVar2, j<ModelMapper<CommonContent, DasCommonScreenContent>> jVar3, j<n> jVar4) {
        this.dynamicDataDaoProvider = jVar;
        this.primarySelectionMapperProvider = jVar2;
        this.commonMapperProvider = jVar3;
        this.crashHelperProvider = jVar4;
    }

    public static DasPrimarySelectionScreenContentRepository_Factory create(j<MagicAccessDynamicData<DasCMSDocument>> jVar, j<ModelMapper<PrimaryGuest, DasPrimarySelectionSpecificContent>> jVar2, j<ModelMapper<CommonContent, DasCommonScreenContent>> jVar3, j<n> jVar4) {
        return new DasPrimarySelectionScreenContentRepository_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static DasPrimarySelectionScreenContentRepository newInstance(MagicAccessDynamicData<DasCMSDocument> magicAccessDynamicData, ModelMapper<PrimaryGuest, DasPrimarySelectionSpecificContent> modelMapper, ModelMapper<CommonContent, DasCommonScreenContent> modelMapper2, n nVar) {
        return new DasPrimarySelectionScreenContentRepository(magicAccessDynamicData, modelMapper, modelMapper2, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasPrimarySelectionScreenContentRepository m46get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataDaoProvider.get(), (ModelMapper) this.primarySelectionMapperProvider.get(), (ModelMapper) this.commonMapperProvider.get(), (n) this.crashHelperProvider.get());
    }
}
