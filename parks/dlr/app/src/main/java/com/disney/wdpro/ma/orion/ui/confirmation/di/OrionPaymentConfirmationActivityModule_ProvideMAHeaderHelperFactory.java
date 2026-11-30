package com.disney.wdpro.ma.orion.ui.confirmation.di;

import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPaymentConfirmationActivityModule_ProvideMAHeaderHelperFactory implements e<MAHeaderHelper> {
    private final OrionPaymentConfirmationActivityModule module;

    private OrionPaymentConfirmationActivityModule_ProvideMAHeaderHelperFactory(OrionPaymentConfirmationActivityModule orionPaymentConfirmationActivityModule) {
        this.module = orionPaymentConfirmationActivityModule;
    }

    public static OrionPaymentConfirmationActivityModule_ProvideMAHeaderHelperFactory create(OrionPaymentConfirmationActivityModule orionPaymentConfirmationActivityModule) {
        return new OrionPaymentConfirmationActivityModule_ProvideMAHeaderHelperFactory(orionPaymentConfirmationActivityModule);
    }

    public static MAHeaderHelper provideMAHeaderHelper(OrionPaymentConfirmationActivityModule orionPaymentConfirmationActivityModule) {
        return (MAHeaderHelper) i.e(orionPaymentConfirmationActivityModule.provideMAHeaderHelper());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAHeaderHelper m75get() {
        return provideMAHeaderHelper(this.module);
    }
}
