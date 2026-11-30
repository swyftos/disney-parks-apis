package com.disney.wdpro.ma.das.cms.dynamicdata.common.content;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.das.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class DasCommonContentRepository_Factory implements e<DasCommonContentRepository> {
    private final j<o> crashHelperProvider;
    private final j<MagicAccessDynamicData<DasCMSDocument>> dynamicDataDaoProvider;
    private final j<ModelMapper<CommonContent, DasCommonScreenContent>> mapperProvider;

    private DasCommonContentRepository_Factory(j<MagicAccessDynamicData<DasCMSDocument>> jVar, j<ModelMapper<CommonContent, DasCommonScreenContent>> jVar2, j<o> jVar3) {
        this.dynamicDataDaoProvider = jVar;
        this.mapperProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static DasCommonContentRepository_Factory create(j<MagicAccessDynamicData<DasCMSDocument>> jVar, j<ModelMapper<CommonContent, DasCommonScreenContent>> jVar2, j<o> jVar3) {
        return new DasCommonContentRepository_Factory(jVar, jVar2, jVar3);
    }

    public static DasCommonContentRepository newInstance(MagicAccessDynamicData<DasCMSDocument> magicAccessDynamicData, ModelMapper<CommonContent, DasCommonScreenContent> modelMapper, o oVar) {
        return new DasCommonContentRepository(magicAccessDynamicData, modelMapper, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasCommonContentRepository m209get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataDaoProvider.get(), (ModelMapper) this.mapperProvider.get(), (o) this.crashHelperProvider.get());
    }
}
