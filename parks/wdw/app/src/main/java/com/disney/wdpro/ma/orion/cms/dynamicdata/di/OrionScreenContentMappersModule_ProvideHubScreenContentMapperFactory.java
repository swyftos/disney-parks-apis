package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.hub.OrionHubScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.hub.OrionHubScreenContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.hub.raw.HubContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes9.dex */
public final class OrionScreenContentMappersModule_ProvideHubScreenContentMapperFactory implements e<ModelMapper<HubContent, OrionHubScreenContent>> {
    private final j<OrionHubScreenContentMapper> hubScreenContentMapperProvider;
    private final OrionScreenContentMappersModule module;

    private OrionScreenContentMappersModule_ProvideHubScreenContentMapperFactory(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionHubScreenContentMapper> jVar) {
        this.module = orionScreenContentMappersModule;
        this.hubScreenContentMapperProvider = jVar;
    }

    public static OrionScreenContentMappersModule_ProvideHubScreenContentMapperFactory create(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionHubScreenContentMapper> jVar) {
        return new OrionScreenContentMappersModule_ProvideHubScreenContentMapperFactory(orionScreenContentMappersModule, jVar);
    }

    public static ModelMapper<HubContent, OrionHubScreenContent> provideHubScreenContentMapper(OrionScreenContentMappersModule orionScreenContentMappersModule, OrionHubScreenContentMapper orionHubScreenContentMapper) {
        return (ModelMapper) i.e(orionScreenContentMappersModule.provideHubScreenContentMapper(orionHubScreenContentMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<HubContent, OrionHubScreenContent> m133get() {
        return provideHubScreenContentMapper(this.module, (OrionHubScreenContentMapper) this.hubScreenContentMapperProvider.get());
    }
}
