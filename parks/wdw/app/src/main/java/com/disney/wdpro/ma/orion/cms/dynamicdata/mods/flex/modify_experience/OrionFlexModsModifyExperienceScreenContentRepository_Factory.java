package com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.modify_experience;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionModifyFlexRawContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes9.dex */
public final class OrionFlexModsModifyExperienceScreenContentRepository_Factory implements e<OrionFlexModsModifyExperienceScreenContentRepository> {
    private final j<MagicAccessDynamicData<OrionCMSDocument>> dynamicDataDatasourceProvider;
    private final j<ModelMapper<OrionModifyFlexRawContent.OrionFlexModifyExperienceRawContent, OrionFlexModsModifyExperienceScreenContent>> mapperProvider;

    private OrionFlexModsModifyExperienceScreenContentRepository_Factory(j<MagicAccessDynamicData<OrionCMSDocument>> jVar, j<ModelMapper<OrionModifyFlexRawContent.OrionFlexModifyExperienceRawContent, OrionFlexModsModifyExperienceScreenContent>> jVar2) {
        this.dynamicDataDatasourceProvider = jVar;
        this.mapperProvider = jVar2;
    }

    public static OrionFlexModsModifyExperienceScreenContentRepository_Factory create(j<MagicAccessDynamicData<OrionCMSDocument>> jVar, j<ModelMapper<OrionModifyFlexRawContent.OrionFlexModifyExperienceRawContent, OrionFlexModsModifyExperienceScreenContent>> jVar2) {
        return new OrionFlexModsModifyExperienceScreenContentRepository_Factory(jVar, jVar2);
    }

    public static OrionFlexModsModifyExperienceScreenContentRepository newInstance(MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, ModelMapper<OrionModifyFlexRawContent.OrionFlexModifyExperienceRawContent, OrionFlexModsModifyExperienceScreenContent> modelMapper) {
        return new OrionFlexModsModifyExperienceScreenContentRepository(magicAccessDynamicData, modelMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexModsModifyExperienceScreenContentRepository m197get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataDatasourceProvider.get(), (ModelMapper) this.mapperProvider.get());
    }
}
