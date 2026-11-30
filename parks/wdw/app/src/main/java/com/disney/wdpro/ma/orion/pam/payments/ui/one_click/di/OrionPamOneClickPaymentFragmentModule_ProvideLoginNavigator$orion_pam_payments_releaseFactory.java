package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.di;

import com.disney.wdpro.ma.orion.pam.payments.ui.navigation.OrionPamPaymentsLoginNavigator;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes10.dex */
public final class OrionPamOneClickPaymentFragmentModule_ProvideLoginNavigator$orion_pam_payments_releaseFactory implements e<OrionPamPaymentsLoginNavigator> {
    private final OrionPamOneClickPaymentFragmentModule module;

    private OrionPamOneClickPaymentFragmentModule_ProvideLoginNavigator$orion_pam_payments_releaseFactory(OrionPamOneClickPaymentFragmentModule orionPamOneClickPaymentFragmentModule) {
        this.module = orionPamOneClickPaymentFragmentModule;
    }

    public static OrionPamOneClickPaymentFragmentModule_ProvideLoginNavigator$orion_pam_payments_releaseFactory create(OrionPamOneClickPaymentFragmentModule orionPamOneClickPaymentFragmentModule) {
        return new OrionPamOneClickPaymentFragmentModule_ProvideLoginNavigator$orion_pam_payments_releaseFactory(orionPamOneClickPaymentFragmentModule);
    }

    public static OrionPamPaymentsLoginNavigator provideLoginNavigator$orion_pam_payments_release(OrionPamOneClickPaymentFragmentModule orionPamOneClickPaymentFragmentModule) {
        return (OrionPamPaymentsLoginNavigator) i.e(orionPamOneClickPaymentFragmentModule.provideLoginNavigator$orion_pam_payments_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamPaymentsLoginNavigator m162get() {
        return provideLoginNavigator$orion_pam_payments_release(this.module);
    }
}
