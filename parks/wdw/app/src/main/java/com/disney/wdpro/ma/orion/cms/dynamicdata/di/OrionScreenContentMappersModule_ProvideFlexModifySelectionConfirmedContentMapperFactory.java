package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionModifyFlexRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.confirm.OrionFlexModsSelectionConfirmedContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.confirm.OrionFlexModsSelectionConfirmedScreenContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes9.dex */
public final class OrionScreenContentMappersModule_ProvideFlexModifySelectionConfirmedContentMapperFactory implements e<ModelMapper<OrionModifyFlexRawContent.OrionFlexModsSelectionConfirmedRawContent, OrionFlexModsSelectionConfirmedScreenContent>> {
    private final j<OrionFlexModsSelectionConfirmedContentMapper> mapperProvider;
    private final OrionScreenContentMappersModule module;

    private OrionScreenContentMappersModule_ProvideFlexModifySelectionConfirmedContentMapperFactory(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionFlexModsSelectionConfirmedContentMapper> jVar) {
        this.module = orionScreenContentMappersModule;
        this.mapperProvider = jVar;
    }

    public static OrionScreenContentMappersModule_ProvideFlexModifySelectionConfirmedContentMapperFactory create(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionFlexModsSelectionConfirmedContentMapper> jVar) {
        return new OrionScreenContentMappersModule_ProvideFlexModifySelectionConfirmedContentMapperFactory(orionScreenContentMappersModule, jVar);
    }

    public static ModelMapper<OrionModifyFlexRawContent.OrionFlexModsSelectionConfirmedRawContent, OrionFlexModsSelectionConfirmedScreenContent> provideFlexModifySelectionConfirmedContentMapper(OrionScreenContentMappersModule orionScreenContentMappersModule, OrionFlexModsSelectionConfirmedContentMapper orionFlexModsSelectionConfirmedContentMapper) {
        return (ModelMapper) i.e(orionScreenContentMappersModule.provideFlexModifySelectionConfirmedContentMapper(orionFlexModsSelectionConfirmedContentMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<OrionModifyFlexRawContent.OrionFlexModsSelectionConfirmedRawContent, OrionFlexModsSelectionConfirmedScreenContent> m124get() {
        return provideFlexModifySelectionConfirmedContentMapper(this.module, (OrionFlexModsSelectionConfirmedContentMapper) this.mapperProvider.get());
    }
}
