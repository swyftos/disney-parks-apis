package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content.OrionCommonLoaderContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content.OrionCommonScreenContentV2;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieCommonV2RawContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionScreenContentMappersModule_ProvideCommonLoaderContentMapperV2Factory implements e<ModelMapper<OrionGenieCommonV2RawContent.OrionGenieCommonLoaderRawContent, OrionCommonScreenContentV2.OrionLoaderContentV2>> {
    private final j<OrionCommonLoaderContentMapper> mapperProvider;
    private final OrionScreenContentMappersModule module;

    private OrionScreenContentMappersModule_ProvideCommonLoaderContentMapperV2Factory(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionCommonLoaderContentMapper> jVar) {
        this.module = orionScreenContentMappersModule;
        this.mapperProvider = jVar;
    }

    public static OrionScreenContentMappersModule_ProvideCommonLoaderContentMapperV2Factory create(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionCommonLoaderContentMapper> jVar) {
        return new OrionScreenContentMappersModule_ProvideCommonLoaderContentMapperV2Factory(orionScreenContentMappersModule, jVar);
    }

    public static ModelMapper<OrionGenieCommonV2RawContent.OrionGenieCommonLoaderRawContent, OrionCommonScreenContentV2.OrionLoaderContentV2> provideCommonLoaderContentMapperV2(OrionScreenContentMappersModule orionScreenContentMappersModule, OrionCommonLoaderContentMapper orionCommonLoaderContentMapper) {
        return (ModelMapper) i.e(orionScreenContentMappersModule.provideCommonLoaderContentMapperV2(orionCommonLoaderContentMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<OrionGenieCommonV2RawContent.OrionGenieCommonLoaderRawContent, OrionCommonScreenContentV2.OrionLoaderContentV2> m121get() {
        return provideCommonLoaderContentMapperV2(this.module, (OrionCommonLoaderContentMapper) this.mapperProvider.get());
    }
}
