package com.disney.wdpro.ma.orion.ui.confirmation.v2.di;

import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.legal.v2.navigation.OrionLegalDetailsScreenV2Navigator;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2PaymentConfirmedFragmentModule_ProvideLegalDetailsNavigator$orion_ui_releaseFactory implements e<OrionLegalDetailsScreenV2Navigator> {
    private final j<ScreenNavigationHelper> helperProvider;
    private final OrionGeniePlusV2PaymentConfirmedFragmentModule module;

    private OrionGeniePlusV2PaymentConfirmedFragmentModule_ProvideLegalDetailsNavigator$orion_ui_releaseFactory(OrionGeniePlusV2PaymentConfirmedFragmentModule orionGeniePlusV2PaymentConfirmedFragmentModule, j<ScreenNavigationHelper> jVar) {
        this.module = orionGeniePlusV2PaymentConfirmedFragmentModule;
        this.helperProvider = jVar;
    }

    public static OrionGeniePlusV2PaymentConfirmedFragmentModule_ProvideLegalDetailsNavigator$orion_ui_releaseFactory create(OrionGeniePlusV2PaymentConfirmedFragmentModule orionGeniePlusV2PaymentConfirmedFragmentModule, j<ScreenNavigationHelper> jVar) {
        return new OrionGeniePlusV2PaymentConfirmedFragmentModule_ProvideLegalDetailsNavigator$orion_ui_releaseFactory(orionGeniePlusV2PaymentConfirmedFragmentModule, jVar);
    }

    public static OrionLegalDetailsScreenV2Navigator provideLegalDetailsNavigator$orion_ui_release(OrionGeniePlusV2PaymentConfirmedFragmentModule orionGeniePlusV2PaymentConfirmedFragmentModule, ScreenNavigationHelper screenNavigationHelper) {
        return (OrionLegalDetailsScreenV2Navigator) i.e(orionGeniePlusV2PaymentConfirmedFragmentModule.provideLegalDetailsNavigator$orion_ui_release(screenNavigationHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionLegalDetailsScreenV2Navigator m97get() {
        return provideLegalDetailsNavigator$orion_ui_release(this.module, (ScreenNavigationHelper) this.helperProvider.get());
    }
}
