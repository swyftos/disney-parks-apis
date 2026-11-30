package com.disney.wdpro.ma.orion.ui.genie_intro.v2.di;

import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.legal.v2.navigation.OrionLegalDetailsScreenV2Navigator;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2IntroModule_ProvideLegalDetailsV2Navigator$orion_ui_releaseFactory implements e<OrionLegalDetailsScreenV2Navigator> {
    private final j<ScreenNavigationHelper> helperProvider;
    private final OrionGeniePlusV2IntroModule module;

    private OrionGeniePlusV2IntroModule_ProvideLegalDetailsV2Navigator$orion_ui_releaseFactory(OrionGeniePlusV2IntroModule orionGeniePlusV2IntroModule, j<ScreenNavigationHelper> jVar) {
        this.module = orionGeniePlusV2IntroModule;
        this.helperProvider = jVar;
    }

    public static OrionGeniePlusV2IntroModule_ProvideLegalDetailsV2Navigator$orion_ui_releaseFactory create(OrionGeniePlusV2IntroModule orionGeniePlusV2IntroModule, j<ScreenNavigationHelper> jVar) {
        return new OrionGeniePlusV2IntroModule_ProvideLegalDetailsV2Navigator$orion_ui_releaseFactory(orionGeniePlusV2IntroModule, jVar);
    }

    public static OrionLegalDetailsScreenV2Navigator provideLegalDetailsV2Navigator$orion_ui_release(OrionGeniePlusV2IntroModule orionGeniePlusV2IntroModule, ScreenNavigationHelper screenNavigationHelper) {
        return (OrionLegalDetailsScreenV2Navigator) i.e(orionGeniePlusV2IntroModule.provideLegalDetailsV2Navigator$orion_ui_release(screenNavigationHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionLegalDetailsScreenV2Navigator m426get() {
        return provideLegalDetailsV2Navigator$orion_ui_release(this.module, (ScreenNavigationHelper) this.helperProvider.get());
    }
}
