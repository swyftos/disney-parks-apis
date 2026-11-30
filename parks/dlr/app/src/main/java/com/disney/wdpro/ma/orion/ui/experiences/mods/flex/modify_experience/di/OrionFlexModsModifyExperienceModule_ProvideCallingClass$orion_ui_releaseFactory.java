package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.di;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsModifyExperienceModule_ProvideCallingClass$orion_ui_releaseFactory implements e<String> {
    private final OrionFlexModsModifyExperienceModule module;

    private OrionFlexModsModifyExperienceModule_ProvideCallingClass$orion_ui_releaseFactory(OrionFlexModsModifyExperienceModule orionFlexModsModifyExperienceModule) {
        this.module = orionFlexModsModifyExperienceModule;
    }

    public static OrionFlexModsModifyExperienceModule_ProvideCallingClass$orion_ui_releaseFactory create(OrionFlexModsModifyExperienceModule orionFlexModsModifyExperienceModule) {
        return new OrionFlexModsModifyExperienceModule_ProvideCallingClass$orion_ui_releaseFactory(orionFlexModsModifyExperienceModule);
    }

    public static String provideCallingClass$orion_ui_release(OrionFlexModsModifyExperienceModule orionFlexModsModifyExperienceModule) {
        return (String) i.e(orionFlexModsModifyExperienceModule.provideCallingClass$orion_ui_release());
    }

    public String get() {
        return provideCallingClass$orion_ui_release(this.module);
    }
}
