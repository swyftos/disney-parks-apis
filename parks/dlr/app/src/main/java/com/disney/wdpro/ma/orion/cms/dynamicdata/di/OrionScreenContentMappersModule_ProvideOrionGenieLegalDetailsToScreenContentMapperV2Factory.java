package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.legal.OrionGenieLegalDetailsScreenContentRepositoryV2;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.legal.OrionGenieLegalDetailsScreenContentV2;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.legal.OrionGenieLegalDetailsToScreenContentMapperV2;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionScreenContentMappersModule_ProvideOrionGenieLegalDetailsToScreenContentMapperV2Factory implements e<ModelMapper<OrionGenieLegalDetailsScreenContentRepositoryV2.LegalDetail, OrionGenieLegalDetailsScreenContentV2>> {
    private final j<OrionGenieLegalDetailsToScreenContentMapperV2> mapperProvider;
    private final OrionScreenContentMappersModule module;

    private OrionScreenContentMappersModule_ProvideOrionGenieLegalDetailsToScreenContentMapperV2Factory(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionGenieLegalDetailsToScreenContentMapperV2> jVar) {
        this.module = orionScreenContentMappersModule;
        this.mapperProvider = jVar;
    }

    public static OrionScreenContentMappersModule_ProvideOrionGenieLegalDetailsToScreenContentMapperV2Factory create(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionGenieLegalDetailsToScreenContentMapperV2> jVar) {
        return new OrionScreenContentMappersModule_ProvideOrionGenieLegalDetailsToScreenContentMapperV2Factory(orionScreenContentMappersModule, jVar);
    }

    public static ModelMapper<OrionGenieLegalDetailsScreenContentRepositoryV2.LegalDetail, OrionGenieLegalDetailsScreenContentV2> provideOrionGenieLegalDetailsToScreenContentMapperV2(OrionScreenContentMappersModule orionScreenContentMappersModule, OrionGenieLegalDetailsToScreenContentMapperV2 orionGenieLegalDetailsToScreenContentMapperV2) {
        return (ModelMapper) i.e(orionScreenContentMappersModule.provideOrionGenieLegalDetailsToScreenContentMapperV2(orionGenieLegalDetailsToScreenContentMapperV2));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<OrionGenieLegalDetailsScreenContentRepositoryV2.LegalDetail, OrionGenieLegalDetailsScreenContentV2> m143get() {
        return provideOrionGenieLegalDetailsToScreenContentMapperV2(this.module, (OrionGenieLegalDetailsToScreenContentMapperV2) this.mapperProvider.get());
    }
}
