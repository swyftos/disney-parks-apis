package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.di;

import com.disney.wdpro.ma.orion.ui.common.config.OrionFlowConfiguration;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.config.OrionFlexModsModifyExperienceScreenConfig;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsModifyExperienceModule_ProvideOrionFlexModsModifyExperienceScreenConfig$orion_ui_releaseFactory implements e<OrionFlexModsModifyExperienceScreenConfig> {
    private final j<OrionFlowConfiguration> flowConfigurationProvider;
    private final OrionFlexModsModifyExperienceModule module;

    private OrionFlexModsModifyExperienceModule_ProvideOrionFlexModsModifyExperienceScreenConfig$orion_ui_releaseFactory(OrionFlexModsModifyExperienceModule orionFlexModsModifyExperienceModule, j<OrionFlowConfiguration> jVar) {
        this.module = orionFlexModsModifyExperienceModule;
        this.flowConfigurationProvider = jVar;
    }

    public static OrionFlexModsModifyExperienceModule_ProvideOrionFlexModsModifyExperienceScreenConfig$orion_ui_releaseFactory create(OrionFlexModsModifyExperienceModule orionFlexModsModifyExperienceModule, j<OrionFlowConfiguration> jVar) {
        return new OrionFlexModsModifyExperienceModule_ProvideOrionFlexModsModifyExperienceScreenConfig$orion_ui_releaseFactory(orionFlexModsModifyExperienceModule, jVar);
    }

    public static OrionFlexModsModifyExperienceScreenConfig provideOrionFlexModsModifyExperienceScreenConfig$orion_ui_release(OrionFlexModsModifyExperienceModule orionFlexModsModifyExperienceModule, OrionFlowConfiguration orionFlowConfiguration) {
        return (OrionFlexModsModifyExperienceScreenConfig) i.e(orionFlexModsModifyExperienceModule.provideOrionFlexModsModifyExperienceScreenConfig$orion_ui_release(orionFlowConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexModsModifyExperienceScreenConfig m326get() {
        return provideOrionFlexModsModifyExperienceScreenConfig$orion_ui_release(this.module, (OrionFlowConfiguration) this.flowConfigurationProvider.get());
    }
}
