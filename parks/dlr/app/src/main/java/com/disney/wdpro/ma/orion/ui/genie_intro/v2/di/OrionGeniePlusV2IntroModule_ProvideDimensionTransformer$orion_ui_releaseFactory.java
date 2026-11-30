package com.disney.wdpro.ma.orion.ui.genie_intro.v2.di;

import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2IntroModule_ProvideDimensionTransformer$orion_ui_releaseFactory implements e<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> {
    private final OrionGeniePlusV2IntroModule module;

    private OrionGeniePlusV2IntroModule_ProvideDimensionTransformer$orion_ui_releaseFactory(OrionGeniePlusV2IntroModule orionGeniePlusV2IntroModule) {
        this.module = orionGeniePlusV2IntroModule;
    }

    public static OrionGeniePlusV2IntroModule_ProvideDimensionTransformer$orion_ui_releaseFactory create(OrionGeniePlusV2IntroModule orionGeniePlusV2IntroModule) {
        return new OrionGeniePlusV2IntroModule_ProvideDimensionTransformer$orion_ui_releaseFactory(orionGeniePlusV2IntroModule);
    }

    public static MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> provideDimensionTransformer$orion_ui_release(OrionGeniePlusV2IntroModule orionGeniePlusV2IntroModule) {
        return (MADimensionSpecTransformer) i.e(orionGeniePlusV2IntroModule.provideDimensionTransformer$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> m423get() {
        return provideDimensionTransformer$orion_ui_release(this.module);
    }
}
