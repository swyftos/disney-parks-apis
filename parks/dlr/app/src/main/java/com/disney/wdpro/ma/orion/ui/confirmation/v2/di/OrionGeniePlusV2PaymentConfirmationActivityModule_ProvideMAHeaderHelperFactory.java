package com.disney.wdpro.ma.orion.ui.confirmation.v2.di;

import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2PaymentConfirmationActivityModule_ProvideMAHeaderHelperFactory implements e<MAHeaderHelper> {
    private final OrionGeniePlusV2PaymentConfirmationActivityModule module;

    private OrionGeniePlusV2PaymentConfirmationActivityModule_ProvideMAHeaderHelperFactory(OrionGeniePlusV2PaymentConfirmationActivityModule orionGeniePlusV2PaymentConfirmationActivityModule) {
        this.module = orionGeniePlusV2PaymentConfirmationActivityModule;
    }

    public static OrionGeniePlusV2PaymentConfirmationActivityModule_ProvideMAHeaderHelperFactory create(OrionGeniePlusV2PaymentConfirmationActivityModule orionGeniePlusV2PaymentConfirmationActivityModule) {
        return new OrionGeniePlusV2PaymentConfirmationActivityModule_ProvideMAHeaderHelperFactory(orionGeniePlusV2PaymentConfirmationActivityModule);
    }

    public static MAHeaderHelper provideMAHeaderHelper(OrionGeniePlusV2PaymentConfirmationActivityModule orionGeniePlusV2PaymentConfirmationActivityModule) {
        return (MAHeaderHelper) i.e(orionGeniePlusV2PaymentConfirmationActivityModule.provideMAHeaderHelper());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAHeaderHelper m93get() {
        return provideMAHeaderHelper(this.module);
    }
}
