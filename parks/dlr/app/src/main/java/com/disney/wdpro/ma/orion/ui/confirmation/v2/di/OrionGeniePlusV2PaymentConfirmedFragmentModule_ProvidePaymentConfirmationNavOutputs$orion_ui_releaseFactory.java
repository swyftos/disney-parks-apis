package com.disney.wdpro.ma.orion.ui.confirmation.v2.di;

import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.confirmation.navigation.OrionPaymentConfirmationNavOutputs;
import com.disney.wdpro.ma.orion.ui.legal.v2.navigation.OrionLegalDetailsScreenV2Navigator;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2PaymentConfirmedFragmentModule_ProvidePaymentConfirmationNavOutputs$orion_ui_releaseFactory implements e<OrionPaymentConfirmationNavOutputs> {
    private final j<ScreenNavigationHelper> helperProvider;
    private final j<OrionLegalDetailsScreenV2Navigator> legalDetailsScreenNavigatorProvider;
    private final OrionGeniePlusV2PaymentConfirmedFragmentModule module;

    private OrionGeniePlusV2PaymentConfirmedFragmentModule_ProvidePaymentConfirmationNavOutputs$orion_ui_releaseFactory(OrionGeniePlusV2PaymentConfirmedFragmentModule orionGeniePlusV2PaymentConfirmedFragmentModule, j<ScreenNavigationHelper> jVar, j<OrionLegalDetailsScreenV2Navigator> jVar2) {
        this.module = orionGeniePlusV2PaymentConfirmedFragmentModule;
        this.helperProvider = jVar;
        this.legalDetailsScreenNavigatorProvider = jVar2;
    }

    public static OrionGeniePlusV2PaymentConfirmedFragmentModule_ProvidePaymentConfirmationNavOutputs$orion_ui_releaseFactory create(OrionGeniePlusV2PaymentConfirmedFragmentModule orionGeniePlusV2PaymentConfirmedFragmentModule, j<ScreenNavigationHelper> jVar, j<OrionLegalDetailsScreenV2Navigator> jVar2) {
        return new OrionGeniePlusV2PaymentConfirmedFragmentModule_ProvidePaymentConfirmationNavOutputs$orion_ui_releaseFactory(orionGeniePlusV2PaymentConfirmedFragmentModule, jVar, jVar2);
    }

    public static OrionPaymentConfirmationNavOutputs providePaymentConfirmationNavOutputs$orion_ui_release(OrionGeniePlusV2PaymentConfirmedFragmentModule orionGeniePlusV2PaymentConfirmedFragmentModule, ScreenNavigationHelper screenNavigationHelper, OrionLegalDetailsScreenV2Navigator orionLegalDetailsScreenV2Navigator) {
        return (OrionPaymentConfirmationNavOutputs) i.e(orionGeniePlusV2PaymentConfirmedFragmentModule.providePaymentConfirmationNavOutputs$orion_ui_release(screenNavigationHelper, orionLegalDetailsScreenV2Navigator));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPaymentConfirmationNavOutputs m101get() {
        return providePaymentConfirmationNavOutputs$orion_ui_release(this.module, (ScreenNavigationHelper) this.helperProvider.get(), (OrionLegalDetailsScreenV2Navigator) this.legalDetailsScreenNavigatorProvider.get());
    }
}
