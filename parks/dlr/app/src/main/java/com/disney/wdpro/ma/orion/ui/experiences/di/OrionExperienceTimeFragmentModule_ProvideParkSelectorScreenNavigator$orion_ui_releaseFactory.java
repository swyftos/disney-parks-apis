package com.disney.wdpro.ma.orion.ui.experiences.di;

import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.experiences.parkselector.navigation.OrionParkSelectorScreenNavigator;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionExperienceTimeFragmentModule_ProvideParkSelectorScreenNavigator$orion_ui_releaseFactory implements e<OrionParkSelectorScreenNavigator> {
    private final j<ScreenNavigationHelper> helperProvider;
    private final OrionExperienceTimeFragmentModule module;

    private OrionExperienceTimeFragmentModule_ProvideParkSelectorScreenNavigator$orion_ui_releaseFactory(OrionExperienceTimeFragmentModule orionExperienceTimeFragmentModule, j<ScreenNavigationHelper> jVar) {
        this.module = orionExperienceTimeFragmentModule;
        this.helperProvider = jVar;
    }

    public static OrionExperienceTimeFragmentModule_ProvideParkSelectorScreenNavigator$orion_ui_releaseFactory create(OrionExperienceTimeFragmentModule orionExperienceTimeFragmentModule, j<ScreenNavigationHelper> jVar) {
        return new OrionExperienceTimeFragmentModule_ProvideParkSelectorScreenNavigator$orion_ui_releaseFactory(orionExperienceTimeFragmentModule, jVar);
    }

    public static OrionParkSelectorScreenNavigator provideParkSelectorScreenNavigator$orion_ui_release(OrionExperienceTimeFragmentModule orionExperienceTimeFragmentModule, ScreenNavigationHelper screenNavigationHelper) {
        return (OrionParkSelectorScreenNavigator) i.e(orionExperienceTimeFragmentModule.provideParkSelectorScreenNavigator$orion_ui_release(screenNavigationHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionParkSelectorScreenNavigator m281get() {
        return provideParkSelectorScreenNavigator$orion_ui_release(this.module, (ScreenNavigationHelper) this.helperProvider.get());
    }
}
