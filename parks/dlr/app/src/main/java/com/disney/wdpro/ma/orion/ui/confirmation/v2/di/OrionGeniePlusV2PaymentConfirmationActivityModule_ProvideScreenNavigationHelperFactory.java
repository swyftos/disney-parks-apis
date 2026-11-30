package com.disney.wdpro.ma.orion.ui.confirmation.v2.di;

import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2PaymentConfirmationActivityModule_ProvideScreenNavigationHelperFactory implements e<ScreenNavigationHelper> {
    private final OrionGeniePlusV2PaymentConfirmationActivityModule module;

    private OrionGeniePlusV2PaymentConfirmationActivityModule_ProvideScreenNavigationHelperFactory(OrionGeniePlusV2PaymentConfirmationActivityModule orionGeniePlusV2PaymentConfirmationActivityModule) {
        this.module = orionGeniePlusV2PaymentConfirmationActivityModule;
    }

    public static OrionGeniePlusV2PaymentConfirmationActivityModule_ProvideScreenNavigationHelperFactory create(OrionGeniePlusV2PaymentConfirmationActivityModule orionGeniePlusV2PaymentConfirmationActivityModule) {
        return new OrionGeniePlusV2PaymentConfirmationActivityModule_ProvideScreenNavigationHelperFactory(orionGeniePlusV2PaymentConfirmationActivityModule);
    }

    public static ScreenNavigationHelper provideScreenNavigationHelper(OrionGeniePlusV2PaymentConfirmationActivityModule orionGeniePlusV2PaymentConfirmationActivityModule) {
        return (ScreenNavigationHelper) i.e(orionGeniePlusV2PaymentConfirmationActivityModule.provideScreenNavigationHelper());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScreenNavigationHelper m94get() {
        return provideScreenNavigationHelper(this.module);
    }
}
