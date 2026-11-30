package com.disney.wdpro.ma.orion.ui.pam.confirmation.di;

import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.legal.v2.navigation.OrionLegalDetailsScreenV2Navigator;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.navigation.OrionPamPaymentConfirmationNavOutputs;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPamPaymentConfirmedFragmentModule_ProvidePaymentConfirmationNavOutputs$orion_ui_releaseFactory implements e<OrionPamPaymentConfirmationNavOutputs> {
    private final j<ScreenNavigationHelper> helperProvider;
    private final j<OrionLegalDetailsScreenV2Navigator> legalDetailsScreenNavigatorProvider;
    private final OrionPamPaymentConfirmedFragmentModule module;

    private OrionPamPaymentConfirmedFragmentModule_ProvidePaymentConfirmationNavOutputs$orion_ui_releaseFactory(OrionPamPaymentConfirmedFragmentModule orionPamPaymentConfirmedFragmentModule, j<ScreenNavigationHelper> jVar, j<OrionLegalDetailsScreenV2Navigator> jVar2) {
        this.module = orionPamPaymentConfirmedFragmentModule;
        this.helperProvider = jVar;
        this.legalDetailsScreenNavigatorProvider = jVar2;
    }

    public static OrionPamPaymentConfirmedFragmentModule_ProvidePaymentConfirmationNavOutputs$orion_ui_releaseFactory create(OrionPamPaymentConfirmedFragmentModule orionPamPaymentConfirmedFragmentModule, j<ScreenNavigationHelper> jVar, j<OrionLegalDetailsScreenV2Navigator> jVar2) {
        return new OrionPamPaymentConfirmedFragmentModule_ProvidePaymentConfirmationNavOutputs$orion_ui_releaseFactory(orionPamPaymentConfirmedFragmentModule, jVar, jVar2);
    }

    public static OrionPamPaymentConfirmationNavOutputs providePaymentConfirmationNavOutputs$orion_ui_release(OrionPamPaymentConfirmedFragmentModule orionPamPaymentConfirmedFragmentModule, ScreenNavigationHelper screenNavigationHelper, OrionLegalDetailsScreenV2Navigator orionLegalDetailsScreenV2Navigator) {
        return (OrionPamPaymentConfirmationNavOutputs) i.e(orionPamPaymentConfirmedFragmentModule.providePaymentConfirmationNavOutputs$orion_ui_release(screenNavigationHelper, orionLegalDetailsScreenV2Navigator));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamPaymentConfirmationNavOutputs m544get() {
        return providePaymentConfirmationNavOutputs$orion_ui_release(this.module, (ScreenNavigationHelper) this.helperProvider.get(), (OrionLegalDetailsScreenV2Navigator) this.legalDetailsScreenNavigatorProvider.get());
    }
}
