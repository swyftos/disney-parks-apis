package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content.OrionCommonScreenContentMapperV2;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content.OrionCommonScreenContentV2;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieCommonV2RawContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionScreenContentMappersModule_ProvideCommonScreenContentMapperV2Factory implements e<ModelMapper<OrionGenieCommonV2RawContent, OrionCommonScreenContentV2>> {
    private final j<OrionCommonScreenContentMapperV2> mapperProvider;
    private final OrionScreenContentMappersModule module;

    private OrionScreenContentMappersModule_ProvideCommonScreenContentMapperV2Factory(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionCommonScreenContentMapperV2> jVar) {
        this.module = orionScreenContentMappersModule;
        this.mapperProvider = jVar;
    }

    public static OrionScreenContentMappersModule_ProvideCommonScreenContentMapperV2Factory create(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionCommonScreenContentMapperV2> jVar) {
        return new OrionScreenContentMappersModule_ProvideCommonScreenContentMapperV2Factory(orionScreenContentMappersModule, jVar);
    }

    public static ModelMapper<OrionGenieCommonV2RawContent, OrionCommonScreenContentV2> provideCommonScreenContentMapperV2(OrionScreenContentMappersModule orionScreenContentMappersModule, OrionCommonScreenContentMapperV2 orionCommonScreenContentMapperV2) {
        return (ModelMapper) i.e(orionScreenContentMappersModule.provideCommonScreenContentMapperV2(orionCommonScreenContentMapperV2));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<OrionGenieCommonV2RawContent, OrionCommonScreenContentV2> m122get() {
        return provideCommonScreenContentMapperV2(this.module, (OrionCommonScreenContentMapperV2) this.mapperProvider.get());
    }
}
