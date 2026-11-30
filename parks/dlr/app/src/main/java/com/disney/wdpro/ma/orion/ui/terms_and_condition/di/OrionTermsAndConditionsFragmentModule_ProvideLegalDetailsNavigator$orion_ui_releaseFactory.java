package com.disney.wdpro.ma.orion.ui.terms_and_condition.di;

import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.legal.v2.navigation.OrionLegalDetailsScreenV2Navigator;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionTermsAndConditionsFragmentModule_ProvideLegalDetailsNavigator$orion_ui_releaseFactory implements e<OrionLegalDetailsScreenV2Navigator> {
    private final j<ScreenNavigationHelper> helperProvider;
    private final OrionTermsAndConditionsFragmentModule module;

    private OrionTermsAndConditionsFragmentModule_ProvideLegalDetailsNavigator$orion_ui_releaseFactory(OrionTermsAndConditionsFragmentModule orionTermsAndConditionsFragmentModule, j<ScreenNavigationHelper> jVar) {
        this.module = orionTermsAndConditionsFragmentModule;
        this.helperProvider = jVar;
    }

    public static OrionTermsAndConditionsFragmentModule_ProvideLegalDetailsNavigator$orion_ui_releaseFactory create(OrionTermsAndConditionsFragmentModule orionTermsAndConditionsFragmentModule, j<ScreenNavigationHelper> jVar) {
        return new OrionTermsAndConditionsFragmentModule_ProvideLegalDetailsNavigator$orion_ui_releaseFactory(orionTermsAndConditionsFragmentModule, jVar);
    }

    public static OrionLegalDetailsScreenV2Navigator provideLegalDetailsNavigator$orion_ui_release(OrionTermsAndConditionsFragmentModule orionTermsAndConditionsFragmentModule, ScreenNavigationHelper screenNavigationHelper) {
        return (OrionLegalDetailsScreenV2Navigator) i.e(orionTermsAndConditionsFragmentModule.provideLegalDetailsNavigator$orion_ui_release(screenNavigationHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionLegalDetailsScreenV2Navigator m960get() {
        return provideLegalDetailsNavigator$orion_ui_release(this.module, (ScreenNavigationHelper) this.helperProvider.get());
    }
}
