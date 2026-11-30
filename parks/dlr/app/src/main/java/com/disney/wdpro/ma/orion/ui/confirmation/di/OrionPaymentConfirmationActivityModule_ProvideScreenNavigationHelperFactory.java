package com.disney.wdpro.ma.orion.ui.confirmation.di;

import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPaymentConfirmationActivityModule_ProvideScreenNavigationHelperFactory implements e<ScreenNavigationHelper> {
    private final OrionPaymentConfirmationActivityModule module;

    private OrionPaymentConfirmationActivityModule_ProvideScreenNavigationHelperFactory(OrionPaymentConfirmationActivityModule orionPaymentConfirmationActivityModule) {
        this.module = orionPaymentConfirmationActivityModule;
    }

    public static OrionPaymentConfirmationActivityModule_ProvideScreenNavigationHelperFactory create(OrionPaymentConfirmationActivityModule orionPaymentConfirmationActivityModule) {
        return new OrionPaymentConfirmationActivityModule_ProvideScreenNavigationHelperFactory(orionPaymentConfirmationActivityModule);
    }

    public static ScreenNavigationHelper provideScreenNavigationHelper(OrionPaymentConfirmationActivityModule orionPaymentConfirmationActivityModule) {
        return (ScreenNavigationHelper) i.e(orionPaymentConfirmationActivityModule.provideScreenNavigationHelper());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScreenNavigationHelper m76get() {
        return provideScreenNavigationHelper(this.module);
    }
}
