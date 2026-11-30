package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.di;

import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsModifyExperienceModule_ProvidePixelDimensionTransformer$orion_ui_releaseFactory implements e<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> {
    private final OrionFlexModsModifyExperienceModule module;

    private OrionFlexModsModifyExperienceModule_ProvidePixelDimensionTransformer$orion_ui_releaseFactory(OrionFlexModsModifyExperienceModule orionFlexModsModifyExperienceModule) {
        this.module = orionFlexModsModifyExperienceModule;
    }

    public static OrionFlexModsModifyExperienceModule_ProvidePixelDimensionTransformer$orion_ui_releaseFactory create(OrionFlexModsModifyExperienceModule orionFlexModsModifyExperienceModule) {
        return new OrionFlexModsModifyExperienceModule_ProvidePixelDimensionTransformer$orion_ui_releaseFactory(orionFlexModsModifyExperienceModule);
    }

    public static MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> providePixelDimensionTransformer$orion_ui_release(OrionFlexModsModifyExperienceModule orionFlexModsModifyExperienceModule) {
        return (MADimensionSpecTransformer) i.e(orionFlexModsModifyExperienceModule.providePixelDimensionTransformer$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> m329get() {
        return providePixelDimensionTransformer$orion_ui_release(this.module);
    }
}
