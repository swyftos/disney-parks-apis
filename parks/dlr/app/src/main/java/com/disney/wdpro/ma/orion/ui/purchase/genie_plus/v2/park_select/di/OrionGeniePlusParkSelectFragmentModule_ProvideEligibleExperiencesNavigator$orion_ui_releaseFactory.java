package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.di;

import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.navigation.OrionEligibleExperiencesScreenNavigator;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusParkSelectFragmentModule_ProvideEligibleExperiencesNavigator$orion_ui_releaseFactory implements e<OrionEligibleExperiencesScreenNavigator> {
    private final j<ScreenNavigationHelper> helperProvider;
    private final OrionGeniePlusParkSelectFragmentModule module;

    private OrionGeniePlusParkSelectFragmentModule_ProvideEligibleExperiencesNavigator$orion_ui_releaseFactory(OrionGeniePlusParkSelectFragmentModule orionGeniePlusParkSelectFragmentModule, j<ScreenNavigationHelper> jVar) {
        this.module = orionGeniePlusParkSelectFragmentModule;
        this.helperProvider = jVar;
    }

    public static OrionGeniePlusParkSelectFragmentModule_ProvideEligibleExperiencesNavigator$orion_ui_releaseFactory create(OrionGeniePlusParkSelectFragmentModule orionGeniePlusParkSelectFragmentModule, j<ScreenNavigationHelper> jVar) {
        return new OrionGeniePlusParkSelectFragmentModule_ProvideEligibleExperiencesNavigator$orion_ui_releaseFactory(orionGeniePlusParkSelectFragmentModule, jVar);
    }

    public static OrionEligibleExperiencesScreenNavigator provideEligibleExperiencesNavigator$orion_ui_release(OrionGeniePlusParkSelectFragmentModule orionGeniePlusParkSelectFragmentModule, ScreenNavigationHelper screenNavigationHelper) {
        return (OrionEligibleExperiencesScreenNavigator) i.e(orionGeniePlusParkSelectFragmentModule.provideEligibleExperiencesNavigator$orion_ui_release(screenNavigationHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionEligibleExperiencesScreenNavigator m763get() {
        return provideEligibleExperiencesNavigator$orion_ui_release(this.module, (ScreenNavigationHelper) this.helperProvider.get());
    }
}
