package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.genie_intro.OrionGeniePlusIntroScreenContentMapperV2;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.genie_intro.OrionGeniePlusIntroScreenContentV2;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionScreenContentMappersModule_ProvideGenieIntroV2ScreenContentMapperFactory implements e<ModelMapper<OrionGeniePlusIntroScreenContentMapperV2.OrionGeniePlusIntroScreenContentMapperV2Input, OrionGeniePlusIntroScreenContentV2>> {
    private final j<OrionGeniePlusIntroScreenContentMapperV2> genieIntroV2ScreenContentMapperProvider;
    private final OrionScreenContentMappersModule module;

    private OrionScreenContentMappersModule_ProvideGenieIntroV2ScreenContentMapperFactory(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionGeniePlusIntroScreenContentMapperV2> jVar) {
        this.module = orionScreenContentMappersModule;
        this.genieIntroV2ScreenContentMapperProvider = jVar;
    }

    public static OrionScreenContentMappersModule_ProvideGenieIntroV2ScreenContentMapperFactory create(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionGeniePlusIntroScreenContentMapperV2> jVar) {
        return new OrionScreenContentMappersModule_ProvideGenieIntroV2ScreenContentMapperFactory(orionScreenContentMappersModule, jVar);
    }

    public static ModelMapper<OrionGeniePlusIntroScreenContentMapperV2.OrionGeniePlusIntroScreenContentMapperV2Input, OrionGeniePlusIntroScreenContentV2> provideGenieIntroV2ScreenContentMapper(OrionScreenContentMappersModule orionScreenContentMappersModule, OrionGeniePlusIntroScreenContentMapperV2 orionGeniePlusIntroScreenContentMapperV2) {
        return (ModelMapper) i.e(orionScreenContentMappersModule.provideGenieIntroV2ScreenContentMapper(orionGeniePlusIntroScreenContentMapperV2));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<OrionGeniePlusIntroScreenContentMapperV2.OrionGeniePlusIntroScreenContentMapperV2Input, OrionGeniePlusIntroScreenContentV2> m128get() {
        return provideGenieIntroV2ScreenContentMapper(this.module, (OrionGeniePlusIntroScreenContentMapperV2) this.genieIntroV2ScreenContentMapperProvider.get());
    }
}
