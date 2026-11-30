package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionJamDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.jam.OrionJamContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.jam.OrionJamDocumentToContentMapper;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes9.dex */
public final class OrionScreenContentMappersModule_ProvideJamToJamScreenContentMapperFactory implements e<ModelMapper<OrionJamDocument, OrionJamContent>> {
    private final j<OrionJamDocumentToContentMapper> jamScreenContentMapperProvider;
    private final OrionScreenContentMappersModule module;

    private OrionScreenContentMappersModule_ProvideJamToJamScreenContentMapperFactory(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionJamDocumentToContentMapper> jVar) {
        this.module = orionScreenContentMappersModule;
        this.jamScreenContentMapperProvider = jVar;
    }

    public static OrionScreenContentMappersModule_ProvideJamToJamScreenContentMapperFactory create(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionJamDocumentToContentMapper> jVar) {
        return new OrionScreenContentMappersModule_ProvideJamToJamScreenContentMapperFactory(orionScreenContentMappersModule, jVar);
    }

    public static ModelMapper<OrionJamDocument, OrionJamContent> provideJamToJamScreenContentMapper(OrionScreenContentMappersModule orionScreenContentMappersModule, OrionJamDocumentToContentMapper orionJamDocumentToContentMapper) {
        return (ModelMapper) i.e(orionScreenContentMappersModule.provideJamToJamScreenContentMapper(orionJamDocumentToContentMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<OrionJamDocument, OrionJamContent> m137get() {
        return provideJamToJamScreenContentMapper(this.module, (OrionJamDocumentToContentMapper) this.jamScreenContentMapperProvider.get());
    }
}
