package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionModifyFlexRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.modify_experience.ModifyExperienceRawContentToOrionModifyExperienceScreenContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.modify_experience.OrionFlexModsModifyExperienceScreenContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionScreenContentMappersModule_ProvideFlexModifyExperienceContentMapperFactory implements e<ModelMapper<OrionModifyFlexRawContent.OrionFlexModifyExperienceRawContent, OrionFlexModsModifyExperienceScreenContent>> {
    private final j<ModifyExperienceRawContentToOrionModifyExperienceScreenContentMapper> mapperProvider;
    private final OrionScreenContentMappersModule module;

    private OrionScreenContentMappersModule_ProvideFlexModifyExperienceContentMapperFactory(OrionScreenContentMappersModule orionScreenContentMappersModule, j<ModifyExperienceRawContentToOrionModifyExperienceScreenContentMapper> jVar) {
        this.module = orionScreenContentMappersModule;
        this.mapperProvider = jVar;
    }

    public static OrionScreenContentMappersModule_ProvideFlexModifyExperienceContentMapperFactory create(OrionScreenContentMappersModule orionScreenContentMappersModule, j<ModifyExperienceRawContentToOrionModifyExperienceScreenContentMapper> jVar) {
        return new OrionScreenContentMappersModule_ProvideFlexModifyExperienceContentMapperFactory(orionScreenContentMappersModule, jVar);
    }

    public static ModelMapper<OrionModifyFlexRawContent.OrionFlexModifyExperienceRawContent, OrionFlexModsModifyExperienceScreenContent> provideFlexModifyExperienceContentMapper(OrionScreenContentMappersModule orionScreenContentMappersModule, ModifyExperienceRawContentToOrionModifyExperienceScreenContentMapper modifyExperienceRawContentToOrionModifyExperienceScreenContentMapper) {
        return (ModelMapper) i.e(orionScreenContentMappersModule.provideFlexModifyExperienceContentMapper(modifyExperienceRawContentToOrionModifyExperienceScreenContentMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<OrionModifyFlexRawContent.OrionFlexModifyExperienceRawContent, OrionFlexModsModifyExperienceScreenContent> m125get() {
        return provideFlexModifyExperienceContentMapper(this.module, (ModifyExperienceRawContentToOrionModifyExperienceScreenContentMapper) this.mapperProvider.get());
    }
}
