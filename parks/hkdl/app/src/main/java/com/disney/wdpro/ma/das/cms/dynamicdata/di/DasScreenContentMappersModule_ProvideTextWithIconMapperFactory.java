package com.disney.wdpro.ma.das.cms.dynamicdata.di;

import com.disney.wdpro.ma.das.cms.dynamicdata.DasCmsTextWithIcon;
import com.disney.wdpro.ma.das.cms.dynamicdata.common.DasTextWithIcon;
import com.disney.wdpro.ma.das.cms.dynamicdata.common.mapper.DasCmsTextWithIconMapper;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public final class DasScreenContentMappersModule_ProvideTextWithIconMapperFactory implements e<ModelMapper<DasCmsTextWithIcon, DasTextWithIcon>> {
    private final DasScreenContentMappersModule module;
    private final j<DasCmsTextWithIconMapper> textWithIconMapperProvider;

    private DasScreenContentMappersModule_ProvideTextWithIconMapperFactory(DasScreenContentMappersModule dasScreenContentMappersModule, j<DasCmsTextWithIconMapper> jVar) {
        this.module = dasScreenContentMappersModule;
        this.textWithIconMapperProvider = jVar;
    }

    public static DasScreenContentMappersModule_ProvideTextWithIconMapperFactory create(DasScreenContentMappersModule dasScreenContentMappersModule, j<DasCmsTextWithIconMapper> jVar) {
        return new DasScreenContentMappersModule_ProvideTextWithIconMapperFactory(dasScreenContentMappersModule, jVar);
    }

    public static ModelMapper<DasCmsTextWithIcon, DasTextWithIcon> provideTextWithIconMapper(DasScreenContentMappersModule dasScreenContentMappersModule, DasCmsTextWithIconMapper dasCmsTextWithIconMapper) {
        return (ModelMapper) i.e(dasScreenContentMappersModule.provideTextWithIconMapper(dasCmsTextWithIconMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<DasCmsTextWithIcon, DasTextWithIcon> m36get() {
        return provideTextWithIconMapper(this.module, (DasCmsTextWithIconMapper) this.textWithIconMapperProvider.get());
    }
}
