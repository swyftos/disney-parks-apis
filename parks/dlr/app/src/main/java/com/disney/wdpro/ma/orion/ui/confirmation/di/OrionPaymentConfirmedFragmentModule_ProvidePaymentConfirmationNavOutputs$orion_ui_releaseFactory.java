package com.disney.wdpro.ma.orion.ui.confirmation.di;

import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.confirmation.navigation.OrionPaymentConfirmationNavOutputs;
import com.disney.wdpro.ma.orion.ui.legal.navigation.OrionLegalDetailsScreenNavigator;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPaymentConfirmedFragmentModule_ProvidePaymentConfirmationNavOutputs$orion_ui_releaseFactory implements e<OrionPaymentConfirmationNavOutputs> {
    private final j<ScreenNavigationHelper> helperProvider;
    private final j<OrionLegalDetailsScreenNavigator> legalDetailsScreenNavigatorProvider;
    private final OrionPaymentConfirmedFragmentModule module;

    private OrionPaymentConfirmedFragmentModule_ProvidePaymentConfirmationNavOutputs$orion_ui_releaseFactory(OrionPaymentConfirmedFragmentModule orionPaymentConfirmedFragmentModule, j<ScreenNavigationHelper> jVar, j<OrionLegalDetailsScreenNavigator> jVar2) {
        this.module = orionPaymentConfirmedFragmentModule;
        this.helperProvider = jVar;
        this.legalDetailsScreenNavigatorProvider = jVar2;
    }

    public static OrionPaymentConfirmedFragmentModule_ProvidePaymentConfirmationNavOutputs$orion_ui_releaseFactory create(OrionPaymentConfirmedFragmentModule orionPaymentConfirmedFragmentModule, j<ScreenNavigationHelper> jVar, j<OrionLegalDetailsScreenNavigator> jVar2) {
        return new OrionPaymentConfirmedFragmentModule_ProvidePaymentConfirmationNavOutputs$orion_ui_releaseFactory(orionPaymentConfirmedFragmentModule, jVar, jVar2);
    }

    public static OrionPaymentConfirmationNavOutputs providePaymentConfirmationNavOutputs$orion_ui_release(OrionPaymentConfirmedFragmentModule orionPaymentConfirmedFragmentModule, ScreenNavigationHelper screenNavigationHelper, OrionLegalDetailsScreenNavigator orionLegalDetailsScreenNavigator) {
        return (OrionPaymentConfirmationNavOutputs) i.e(orionPaymentConfirmedFragmentModule.providePaymentConfirmationNavOutputs$orion_ui_release(screenNavigationHelper, orionLegalDetailsScreenNavigator));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPaymentConfirmationNavOutputs m83get() {
        return providePaymentConfirmationNavOutputs$orion_ui_release(this.module, (ScreenNavigationHelper) this.helperProvider.get(), (OrionLegalDetailsScreenNavigator) this.legalDetailsScreenNavigatorProvider.get());
    }
}
