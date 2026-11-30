package com.disney.wdpro.ma.orion.ui.pam.confirmation.di;

import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.legal.v2.navigation.OrionLegalDetailsScreenV2Navigator;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPamPaymentConfirmedFragmentModule_ProvideLegalDetailsNavigator$orion_ui_releaseFactory implements e<OrionLegalDetailsScreenV2Navigator> {
    private final j<ScreenNavigationHelper> helperProvider;
    private final OrionPamPaymentConfirmedFragmentModule module;

    private OrionPamPaymentConfirmedFragmentModule_ProvideLegalDetailsNavigator$orion_ui_releaseFactory(OrionPamPaymentConfirmedFragmentModule orionPamPaymentConfirmedFragmentModule, j<ScreenNavigationHelper> jVar) {
        this.module = orionPamPaymentConfirmedFragmentModule;
        this.helperProvider = jVar;
    }

    public static OrionPamPaymentConfirmedFragmentModule_ProvideLegalDetailsNavigator$orion_ui_releaseFactory create(OrionPamPaymentConfirmedFragmentModule orionPamPaymentConfirmedFragmentModule, j<ScreenNavigationHelper> jVar) {
        return new OrionPamPaymentConfirmedFragmentModule_ProvideLegalDetailsNavigator$orion_ui_releaseFactory(orionPamPaymentConfirmedFragmentModule, jVar);
    }

    public static OrionLegalDetailsScreenV2Navigator provideLegalDetailsNavigator$orion_ui_release(OrionPamPaymentConfirmedFragmentModule orionPamPaymentConfirmedFragmentModule, ScreenNavigationHelper screenNavigationHelper) {
        return (OrionLegalDetailsScreenV2Navigator) i.e(orionPamPaymentConfirmedFragmentModule.provideLegalDetailsNavigator$orion_ui_release(screenNavigationHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionLegalDetailsScreenV2Navigator m540get() {
        return provideLegalDetailsNavigator$orion_ui_release(this.module, (ScreenNavigationHelper) this.helperProvider.get());
    }
}
