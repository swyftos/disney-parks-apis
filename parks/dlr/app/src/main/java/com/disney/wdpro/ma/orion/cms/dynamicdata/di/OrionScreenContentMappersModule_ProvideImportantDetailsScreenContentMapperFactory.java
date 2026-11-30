package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.legal.OrionLegalDetailsScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.legal.OrionPreArrivalImportantDetailsToScreenContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_important_details.LegalDetailsRawData;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionScreenContentMappersModule_ProvideImportantDetailsScreenContentMapperFactory implements e<ModelMapper<LegalDetailsRawData, OrionLegalDetailsScreenContent>> {
    private final j<OrionPreArrivalImportantDetailsToScreenContentMapper> importantDetailsMapperProvider;
    private final OrionScreenContentMappersModule module;

    private OrionScreenContentMappersModule_ProvideImportantDetailsScreenContentMapperFactory(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionPreArrivalImportantDetailsToScreenContentMapper> jVar) {
        this.module = orionScreenContentMappersModule;
        this.importantDetailsMapperProvider = jVar;
    }

    public static OrionScreenContentMappersModule_ProvideImportantDetailsScreenContentMapperFactory create(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionPreArrivalImportantDetailsToScreenContentMapper> jVar) {
        return new OrionScreenContentMappersModule_ProvideImportantDetailsScreenContentMapperFactory(orionScreenContentMappersModule, jVar);
    }

    public static ModelMapper<LegalDetailsRawData, OrionLegalDetailsScreenContent> provideImportantDetailsScreenContentMapper(OrionScreenContentMappersModule orionScreenContentMappersModule, OrionPreArrivalImportantDetailsToScreenContentMapper orionPreArrivalImportantDetailsToScreenContentMapper) {
        return (ModelMapper) i.e(orionScreenContentMappersModule.provideImportantDetailsScreenContentMapper(orionPreArrivalImportantDetailsToScreenContentMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<LegalDetailsRawData, OrionLegalDetailsScreenContent> m137get() {
        return provideImportantDetailsScreenContentMapper(this.module, (OrionPreArrivalImportantDetailsToScreenContentMapper) this.importantDetailsMapperProvider.get());
    }
}
