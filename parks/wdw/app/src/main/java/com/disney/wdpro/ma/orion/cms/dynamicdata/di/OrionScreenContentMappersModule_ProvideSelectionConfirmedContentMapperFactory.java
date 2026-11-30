package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.BookingConfirmed;
import com.disney.wdpro.ma.orion.cms.dynamicdata.confirm.OrionSelectionConfirmed;
import com.disney.wdpro.ma.orion.cms.dynamicdata.confirm.OrionSelectionConfirmedContentMapper;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes9.dex */
public final class OrionScreenContentMappersModule_ProvideSelectionConfirmedContentMapperFactory implements e<ModelMapper<BookingConfirmed, OrionSelectionConfirmed>> {
    private final j<OrionSelectionConfirmedContentMapper> mapperProvider;
    private final OrionScreenContentMappersModule module;

    private OrionScreenContentMappersModule_ProvideSelectionConfirmedContentMapperFactory(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionSelectionConfirmedContentMapper> jVar) {
        this.module = orionScreenContentMappersModule;
        this.mapperProvider = jVar;
    }

    public static OrionScreenContentMappersModule_ProvideSelectionConfirmedContentMapperFactory create(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionSelectionConfirmedContentMapper> jVar) {
        return new OrionScreenContentMappersModule_ProvideSelectionConfirmedContentMapperFactory(orionScreenContentMappersModule, jVar);
    }

    public static ModelMapper<BookingConfirmed, OrionSelectionConfirmed> provideSelectionConfirmedContentMapper(OrionScreenContentMappersModule orionScreenContentMappersModule, OrionSelectionConfirmedContentMapper orionSelectionConfirmedContentMapper) {
        return (ModelMapper) i.e(orionScreenContentMappersModule.provideSelectionConfirmedContentMapper(orionSelectionConfirmedContentMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<BookingConfirmed, OrionSelectionConfirmed> m148get() {
        return provideSelectionConfirmedContentMapper(this.module, (OrionSelectionConfirmedContentMapper) this.mapperProvider.get());
    }
}
