package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content.OrionCommonGateErrorContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content.OrionCommonScreenContentV2;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieCommonV2RawContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionScreenContentMappersModule_ProvideGateErrorsMapperV2Factory implements e<ModelMapper<OrionGenieCommonV2RawContent.OrionGateErrorsRawContent, OrionCommonScreenContentV2.OrionUserEligibilityGateErrors>> {
    private final j<OrionCommonGateErrorContentMapper> mapperProvider;
    private final OrionScreenContentMappersModule module;

    private OrionScreenContentMappersModule_ProvideGateErrorsMapperV2Factory(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionCommonGateErrorContentMapper> jVar) {
        this.module = orionScreenContentMappersModule;
        this.mapperProvider = jVar;
    }

    public static OrionScreenContentMappersModule_ProvideGateErrorsMapperV2Factory create(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionCommonGateErrorContentMapper> jVar) {
        return new OrionScreenContentMappersModule_ProvideGateErrorsMapperV2Factory(orionScreenContentMappersModule, jVar);
    }

    public static ModelMapper<OrionGenieCommonV2RawContent.OrionGateErrorsRawContent, OrionCommonScreenContentV2.OrionUserEligibilityGateErrors> provideGateErrorsMapperV2(OrionScreenContentMappersModule orionScreenContentMappersModule, OrionCommonGateErrorContentMapper orionCommonGateErrorContentMapper) {
        return (ModelMapper) i.e(orionScreenContentMappersModule.provideGateErrorsMapperV2(orionCommonGateErrorContentMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<OrionGenieCommonV2RawContent.OrionGateErrorsRawContent, OrionCommonScreenContentV2.OrionUserEligibilityGateErrors> m127get() {
        return provideGateErrorsMapperV2(this.module, (OrionCommonGateErrorContentMapper) this.mapperProvider.get());
    }
}
