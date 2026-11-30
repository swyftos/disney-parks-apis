package com.disney.wdpro.ma.orion.ui.terms_and_condition.di;

import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.confirmation.navigation.OrionPaymentConfirmationNavOutputs;
import com.disney.wdpro.ma.orion.ui.legal.v2.navigation.OrionLegalDetailsScreenV2Navigator;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionTermsAndConditionsFragmentModule_ProvidePaymentConfirmationNavOutputs$orion_ui_releaseFactory implements e<OrionPaymentConfirmationNavOutputs> {
    private final j<ScreenNavigationHelper> helperProvider;
    private final j<OrionLegalDetailsScreenV2Navigator> legalDetailsScreenNavigatorProvider;
    private final OrionTermsAndConditionsFragmentModule module;

    private OrionTermsAndConditionsFragmentModule_ProvidePaymentConfirmationNavOutputs$orion_ui_releaseFactory(OrionTermsAndConditionsFragmentModule orionTermsAndConditionsFragmentModule, j<ScreenNavigationHelper> jVar, j<OrionLegalDetailsScreenV2Navigator> jVar2) {
        this.module = orionTermsAndConditionsFragmentModule;
        this.helperProvider = jVar;
        this.legalDetailsScreenNavigatorProvider = jVar2;
    }

    public static OrionTermsAndConditionsFragmentModule_ProvidePaymentConfirmationNavOutputs$orion_ui_releaseFactory create(OrionTermsAndConditionsFragmentModule orionTermsAndConditionsFragmentModule, j<ScreenNavigationHelper> jVar, j<OrionLegalDetailsScreenV2Navigator> jVar2) {
        return new OrionTermsAndConditionsFragmentModule_ProvidePaymentConfirmationNavOutputs$orion_ui_releaseFactory(orionTermsAndConditionsFragmentModule, jVar, jVar2);
    }

    public static OrionPaymentConfirmationNavOutputs providePaymentConfirmationNavOutputs$orion_ui_release(OrionTermsAndConditionsFragmentModule orionTermsAndConditionsFragmentModule, ScreenNavigationHelper screenNavigationHelper, OrionLegalDetailsScreenV2Navigator orionLegalDetailsScreenV2Navigator) {
        return (OrionPaymentConfirmationNavOutputs) i.e(orionTermsAndConditionsFragmentModule.providePaymentConfirmationNavOutputs$orion_ui_release(screenNavigationHelper, orionLegalDetailsScreenV2Navigator));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPaymentConfirmationNavOutputs m964get() {
        return providePaymentConfirmationNavOutputs$orion_ui_release(this.module, (ScreenNavigationHelper) this.helperProvider.get(), (OrionLegalDetailsScreenV2Navigator) this.legalDetailsScreenNavigatorProvider.get());
    }
}
