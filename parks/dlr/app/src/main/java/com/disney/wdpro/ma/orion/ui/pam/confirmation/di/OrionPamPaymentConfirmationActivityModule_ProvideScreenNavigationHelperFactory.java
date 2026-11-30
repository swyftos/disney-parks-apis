package com.disney.wdpro.ma.orion.ui.pam.confirmation.di;

import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPamPaymentConfirmationActivityModule_ProvideScreenNavigationHelperFactory implements e<ScreenNavigationHelper> {
    private final OrionPamPaymentConfirmationActivityModule module;

    private OrionPamPaymentConfirmationActivityModule_ProvideScreenNavigationHelperFactory(OrionPamPaymentConfirmationActivityModule orionPamPaymentConfirmationActivityModule) {
        this.module = orionPamPaymentConfirmationActivityModule;
    }

    public static OrionPamPaymentConfirmationActivityModule_ProvideScreenNavigationHelperFactory create(OrionPamPaymentConfirmationActivityModule orionPamPaymentConfirmationActivityModule) {
        return new OrionPamPaymentConfirmationActivityModule_ProvideScreenNavigationHelperFactory(orionPamPaymentConfirmationActivityModule);
    }

    public static ScreenNavigationHelper provideScreenNavigationHelper(OrionPamPaymentConfirmationActivityModule orionPamPaymentConfirmationActivityModule) {
        return (ScreenNavigationHelper) i.e(orionPamPaymentConfirmationActivityModule.provideScreenNavigationHelper());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScreenNavigationHelper m537get() {
        return provideScreenNavigationHelper(this.module);
    }
}
