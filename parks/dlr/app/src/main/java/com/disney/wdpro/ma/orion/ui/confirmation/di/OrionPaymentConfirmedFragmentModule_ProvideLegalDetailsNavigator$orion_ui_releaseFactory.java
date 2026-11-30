package com.disney.wdpro.ma.orion.ui.confirmation.di;

import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.legal.navigation.OrionLegalDetailsScreenNavigator;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPaymentConfirmedFragmentModule_ProvideLegalDetailsNavigator$orion_ui_releaseFactory implements e<OrionLegalDetailsScreenNavigator> {
    private final j<ScreenNavigationHelper> helperProvider;
    private final OrionPaymentConfirmedFragmentModule module;

    private OrionPaymentConfirmedFragmentModule_ProvideLegalDetailsNavigator$orion_ui_releaseFactory(OrionPaymentConfirmedFragmentModule orionPaymentConfirmedFragmentModule, j<ScreenNavigationHelper> jVar) {
        this.module = orionPaymentConfirmedFragmentModule;
        this.helperProvider = jVar;
    }

    public static OrionPaymentConfirmedFragmentModule_ProvideLegalDetailsNavigator$orion_ui_releaseFactory create(OrionPaymentConfirmedFragmentModule orionPaymentConfirmedFragmentModule, j<ScreenNavigationHelper> jVar) {
        return new OrionPaymentConfirmedFragmentModule_ProvideLegalDetailsNavigator$orion_ui_releaseFactory(orionPaymentConfirmedFragmentModule, jVar);
    }

    public static OrionLegalDetailsScreenNavigator provideLegalDetailsNavigator$orion_ui_release(OrionPaymentConfirmedFragmentModule orionPaymentConfirmedFragmentModule, ScreenNavigationHelper screenNavigationHelper) {
        return (OrionLegalDetailsScreenNavigator) i.e(orionPaymentConfirmedFragmentModule.provideLegalDetailsNavigator$orion_ui_release(screenNavigationHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionLegalDetailsScreenNavigator m80get() {
        return provideLegalDetailsNavigator$orion_ui_release(this.module, (ScreenNavigationHelper) this.helperProvider.get());
    }
}
