package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content.OrionCommonGeniePlusProductContentMapperV2;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content.OrionCommonScreenContentV2;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieCommonV2RawContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionScreenContentMappersModule_ProvideGeniePlusProductMapperFactory implements e<ModelMapper<OrionGenieCommonV2RawContent.OrionGenieCommonV2ProductOptionRawContent, OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent>> {
    private final j<OrionCommonGeniePlusProductContentMapperV2> mapperProvider;
    private final OrionScreenContentMappersModule module;

    private OrionScreenContentMappersModule_ProvideGeniePlusProductMapperFactory(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionCommonGeniePlusProductContentMapperV2> jVar) {
        this.module = orionScreenContentMappersModule;
        this.mapperProvider = jVar;
    }

    public static OrionScreenContentMappersModule_ProvideGeniePlusProductMapperFactory create(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionCommonGeniePlusProductContentMapperV2> jVar) {
        return new OrionScreenContentMappersModule_ProvideGeniePlusProductMapperFactory(orionScreenContentMappersModule, jVar);
    }

    public static ModelMapper<OrionGenieCommonV2RawContent.OrionGenieCommonV2ProductOptionRawContent, OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent> provideGeniePlusProductMapper(OrionScreenContentMappersModule orionScreenContentMappersModule, OrionCommonGeniePlusProductContentMapperV2 orionCommonGeniePlusProductContentMapperV2) {
        return (ModelMapper) i.e(orionScreenContentMappersModule.provideGeniePlusProductMapper(orionCommonGeniePlusProductContentMapperV2));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<OrionGenieCommonV2RawContent.OrionGenieCommonV2ProductOptionRawContent, OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent> m130get() {
        return provideGeniePlusProductMapper(this.module, (OrionCommonGeniePlusProductContentMapperV2) this.mapperProvider.get());
    }
}
