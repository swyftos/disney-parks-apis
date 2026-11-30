package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.SelectTime;
import com.disney.wdpro.ma.orion.cms.dynamicdata.select_time.OrionSelectTime;
import com.disney.wdpro.ma.orion.cms.dynamicdata.select_time.OrionSelectTimeMapper;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes9.dex */
public final class OrionScreenContentMappersModule_ProvideSelectTimeContentMapperFactory implements e<ModelMapper<SelectTime, OrionSelectTime>> {
    private final OrionScreenContentMappersModule module;
    private final j<OrionSelectTimeMapper> selectTimeContentMapperProvider;

    private OrionScreenContentMappersModule_ProvideSelectTimeContentMapperFactory(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionSelectTimeMapper> jVar) {
        this.module = orionScreenContentMappersModule;
        this.selectTimeContentMapperProvider = jVar;
    }

    public static OrionScreenContentMappersModule_ProvideSelectTimeContentMapperFactory create(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionSelectTimeMapper> jVar) {
        return new OrionScreenContentMappersModule_ProvideSelectTimeContentMapperFactory(orionScreenContentMappersModule, jVar);
    }

    public static ModelMapper<SelectTime, OrionSelectTime> provideSelectTimeContentMapper(OrionScreenContentMappersModule orionScreenContentMappersModule, OrionSelectTimeMapper orionSelectTimeMapper) {
        return (ModelMapper) i.e(orionScreenContentMappersModule.provideSelectTimeContentMapper(orionSelectTimeMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<SelectTime, OrionSelectTime> m147get() {
        return provideSelectTimeContentMapper(this.module, (OrionSelectTimeMapper) this.selectTimeContentMapperProvider.get());
    }
}
