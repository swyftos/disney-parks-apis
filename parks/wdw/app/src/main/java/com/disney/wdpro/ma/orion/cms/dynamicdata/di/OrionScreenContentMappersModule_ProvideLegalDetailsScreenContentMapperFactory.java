package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.ReviewOrder;
import com.disney.wdpro.ma.orion.cms.dynamicdata.legal.OrionLegalDetailsScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.legal.OrionLegalDetailsToScreenContentMapper;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.util.Map;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes9.dex */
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
    public ModelMapper<Map<String, ReviewOrder.LegalDetails>, OrionLegalDetailsScreenContent> m138get() {
        return provideLegalDetailsScreenContentMapper(this.module, (OrionLegalDetailsToScreenContentMapper) this.legalDetailsMapperProvider.get());
    }
}
