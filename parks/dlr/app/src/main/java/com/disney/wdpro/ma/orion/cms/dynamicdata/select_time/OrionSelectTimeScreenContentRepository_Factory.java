package com.disney.wdpro.ma.orion.cms.dynamicdata.select_time;

import com.disney.wdpro.ma.orion.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.SelectTime;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionCommonContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionSelectTimeScreenContentRepository_Factory implements e<OrionSelectTimeScreenContentRepository> {
    private final j<ModelMapper<CommonContent, OrionCommonContent>> commonContentMapperProvider;
    private final j<MagicAccessDynamicData<OrionCMSDocument>> dynamicDataDaoProvider;
    private final j<ModelMapper<SelectTime, OrionSelectTime>> selectTimeContentMapperProvider;

    private OrionSelectTimeScreenContentRepository_Factory(j<MagicAccessDynamicData<OrionCMSDocument>> jVar, j<ModelMapper<CommonContent, OrionCommonContent>> jVar2, j<ModelMapper<SelectTime, OrionSelectTime>> jVar3) {
        this.dynamicDataDaoProvider = jVar;
        this.commonContentMapperProvider = jVar2;
        this.selectTimeContentMapperProvider = jVar3;
    }

    public static OrionSelectTimeScreenContentRepository_Factory create(j<MagicAccessDynamicData<OrionCMSDocument>> jVar, j<ModelMapper<CommonContent, OrionCommonContent>> jVar2, j<ModelMapper<SelectTime, OrionSelectTime>> jVar3) {
        return new OrionSelectTimeScreenContentRepository_Factory(jVar, jVar2, jVar3);
    }

    public static OrionSelectTimeScreenContentRepository newInstance(MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, ModelMapper<CommonContent, OrionCommonContent> modelMapper, ModelMapper<SelectTime, OrionSelectTime> modelMapper2) {
        return new OrionSelectTimeScreenContentRepository(magicAccessDynamicData, modelMapper, modelMapper2);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionSelectTimeScreenContentRepository m243get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataDaoProvider.get(), (ModelMapper) this.commonContentMapperProvider.get(), (ModelMapper) this.selectTimeContentMapperProvider.get());
    }
}
