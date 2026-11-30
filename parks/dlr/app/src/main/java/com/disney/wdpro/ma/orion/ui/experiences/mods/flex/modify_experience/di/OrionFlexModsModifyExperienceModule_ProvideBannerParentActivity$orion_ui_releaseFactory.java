package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.di;

import androidx.fragment.app.r;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsModifyExperienceModule_ProvideBannerParentActivity$orion_ui_releaseFactory implements e<r> {
    private final OrionFlexModsModifyExperienceModule module;

    private OrionFlexModsModifyExperienceModule_ProvideBannerParentActivity$orion_ui_releaseFactory(OrionFlexModsModifyExperienceModule orionFlexModsModifyExperienceModule) {
        this.module = orionFlexModsModifyExperienceModule;
    }

    public static OrionFlexModsModifyExperienceModule_ProvideBannerParentActivity$orion_ui_releaseFactory create(OrionFlexModsModifyExperienceModule orionFlexModsModifyExperienceModule) {
        return new OrionFlexModsModifyExperienceModule_ProvideBannerParentActivity$orion_ui_releaseFactory(orionFlexModsModifyExperienceModule);
    }

    public static r provideBannerParentActivity$orion_ui_release(OrionFlexModsModifyExperienceModule orionFlexModsModifyExperienceModule) {
        return (r) i.e(orionFlexModsModifyExperienceModule.provideBannerParentActivity$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r m323get() {
        return provideBannerParentActivity$orion_ui_release(this.module);
    }
}
