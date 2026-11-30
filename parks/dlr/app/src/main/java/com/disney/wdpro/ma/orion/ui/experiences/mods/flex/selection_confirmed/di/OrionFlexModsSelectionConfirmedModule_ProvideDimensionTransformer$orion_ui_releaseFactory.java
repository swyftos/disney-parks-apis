package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.di;

import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsSelectionConfirmedModule_ProvideDimensionTransformer$orion_ui_releaseFactory implements e<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> {
    private final OrionFlexModsSelectionConfirmedModule module;

    private OrionFlexModsSelectionConfirmedModule_ProvideDimensionTransformer$orion_ui_releaseFactory(OrionFlexModsSelectionConfirmedModule orionFlexModsSelectionConfirmedModule) {
        this.module = orionFlexModsSelectionConfirmedModule;
    }

    public static OrionFlexModsSelectionConfirmedModule_ProvideDimensionTransformer$orion_ui_releaseFactory create(OrionFlexModsSelectionConfirmedModule orionFlexModsSelectionConfirmedModule) {
        return new OrionFlexModsSelectionConfirmedModule_ProvideDimensionTransformer$orion_ui_releaseFactory(orionFlexModsSelectionConfirmedModule);
    }

    public static MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> provideDimensionTransformer$orion_ui_release(OrionFlexModsSelectionConfirmedModule orionFlexModsSelectionConfirmedModule) {
        return (MADimensionSpecTransformer) i.e(orionFlexModsSelectionConfirmedModule.provideDimensionTransformer$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> m402get() {
        return provideDimensionTransformer$orion_ui_release(this.module);
    }
}
