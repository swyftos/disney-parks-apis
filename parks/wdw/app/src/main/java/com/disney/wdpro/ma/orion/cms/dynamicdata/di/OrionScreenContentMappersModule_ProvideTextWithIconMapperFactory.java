package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCmsTextWithIcon;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionTextWithIcon;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionCmsTextWithIconMapper;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes9.dex */
public final class OrionScreenContentMappersModule_ProvideTextWithIconMapperFactory implements e<ModelMapper<OrionCmsTextWithIcon, OrionTextWithIcon>> {
    private final OrionScreenContentMappersModule module;
    private final j<OrionCmsTextWithIconMapper> textWithIconMapperProvider;

    private OrionScreenContentMappersModule_ProvideTextWithIconMapperFactory(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionCmsTextWithIconMapper> jVar) {
        this.module = orionScreenContentMappersModule;
        this.textWithIconMapperProvider = jVar;
    }

    public static OrionScreenContentMappersModule_ProvideTextWithIconMapperFactory create(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionCmsTextWithIconMapper> jVar) {
        return new OrionScreenContentMappersModule_ProvideTextWithIconMapperFactory(orionScreenContentMappersModule, jVar);
    }

    public static ModelMapper<OrionCmsTextWithIcon, OrionTextWithIcon> provideTextWithIconMapper(OrionScreenContentMappersModule orionScreenContentMappersModule, OrionCmsTextWithIconMapper orionCmsTextWithIconMapper) {
        return (ModelMapper) i.e(orionScreenContentMappersModule.provideTextWithIconMapper(orionCmsTextWithIconMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<OrionCmsTextWithIcon, OrionTextWithIcon> m149get() {
        return provideTextWithIconMapper(this.module, (OrionCmsTextWithIconMapper) this.textWithIconMapperProvider.get());
    }
}
