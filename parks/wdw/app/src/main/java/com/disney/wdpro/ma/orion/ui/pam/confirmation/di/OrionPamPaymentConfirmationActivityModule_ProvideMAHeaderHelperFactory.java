package com.disney.wdpro.ma.orion.ui.pam.confirmation.di;

import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionPamPaymentConfirmationActivityModule_ProvideMAHeaderHelperFactory implements e<MAHeaderHelper> {
    private final OrionPamPaymentConfirmationActivityModule module;

    private OrionPamPaymentConfirmationActivityModule_ProvideMAHeaderHelperFactory(OrionPamPaymentConfirmationActivityModule orionPamPaymentConfirmationActivityModule) {
        this.module = orionPamPaymentConfirmationActivityModule;
    }

    public static OrionPamPaymentConfirmationActivityModule_ProvideMAHeaderHelperFactory create(OrionPamPaymentConfirmationActivityModule orionPamPaymentConfirmationActivityModule) {
        return new OrionPamPaymentConfirmationActivityModule_ProvideMAHeaderHelperFactory(orionPamPaymentConfirmationActivityModule);
    }

    public static MAHeaderHelper provideMAHeaderHelper(OrionPamPaymentConfirmationActivityModule orionPamPaymentConfirmationActivityModule) {
        return (MAHeaderHelper) i.e(orionPamPaymentConfirmationActivityModule.provideMAHeaderHelper());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAHeaderHelper m536get() {
        return provideMAHeaderHelper(this.module);
    }
}
