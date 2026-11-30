package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.ReviewOrder;
import com.disney.wdpro.ma.orion.cms.dynamicdata.legal.OrionLegalDetailsScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.legal.OrionLegalDetailsToScreenContentMapper;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.util.Map;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionScreenContentMappersModule_ProvideLegalDetailsScreenContentMapperFactory implements e<ModelMapper<Map<String, ReviewOrder.LegalDetails>, OrionLegalDetailsScreenContent>> {
    private final j<OrionLegalDetailsToScreenContentMapper> legalDetailsMapperProvider;
    private final OrionScreenContentMappersModule module;

    private OrionScreenContentMappersModule_ProvideLegalDetailsScreenContentMapperFactory(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionLegalDetailsToScreenContentMapper> jVar) {
        this.module = orionScreenContentMappersModule;
        this.legalDetailsMapperProvider = jVar;
    }

    public static OrionScreenContentMappersModule_ProvideLegalDetailsScreenContentMapperFactory create(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionLegalDetailsToScreenContentMapper> jVar) {
        return new OrionScreenContentMappersModule_ProvideLegalDetailsScreenContentMapperFactory(orionScreenContentMappersModule, jVar);
    }

    public static ModelMapper<Map<String, ReviewOrder.LegalDetails>, OrionLegalDetailsScreenContent> provideLegalDetailsScreenContentMapper(OrionScreenContentMappersModule orionScreenContentMappersModule, OrionLegalDetailsToScreenContentMapper orionLegalDetailsToScreenContentMapper) {
        return (ModelMapper) i.e(orionScreenContentMappersModule.provideLegalDetailsScreenContentMapper(orionLegalDetailsToScreenContentMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<Map<String, ReviewOrder.LegalDetails>, OrionLegalDetailsScreenContent> m140get() {
        return provideLegalDetailsScreenContentMapper(this.module, (OrionLegalDetailsToScreenContentMapper) this.legalDetailsMapperProvider.get());
    }
}
