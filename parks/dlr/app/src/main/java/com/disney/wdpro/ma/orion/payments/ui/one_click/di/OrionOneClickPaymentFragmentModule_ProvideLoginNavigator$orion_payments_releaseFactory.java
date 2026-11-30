package com.disney.wdpro.ma.orion.payments.ui.one_click.di;

import com.disney.wdpro.ma.orion.payments.ui.navigation.OrionPaymentsLoginNavigator;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class OrionOneClickPaymentFragmentModule_ProvideLoginNavigator$orion_payments_releaseFactory implements e<OrionPaymentsLoginNavigator> {
    private final OrionOneClickPaymentFragmentModule module;

    private OrionOneClickPaymentFragmentModule_ProvideLoginNavigator$orion_payments_releaseFactory(OrionOneClickPaymentFragmentModule orionOneClickPaymentFragmentModule) {
        this.module = orionOneClickPaymentFragmentModule;
    }

    public static OrionOneClickPaymentFragmentModule_ProvideLoginNavigator$orion_payments_releaseFactory create(OrionOneClickPaymentFragmentModule orionOneClickPaymentFragmentModule) {
        return new OrionOneClickPaymentFragmentModule_ProvideLoginNavigator$orion_payments_releaseFactory(orionOneClickPaymentFragmentModule);
    }

    public static OrionPaymentsLoginNavigator provideLoginNavigator$orion_payments_release(OrionOneClickPaymentFragmentModule orionOneClickPaymentFragmentModule) {
        return (OrionPaymentsLoginNavigator) i.e(orionOneClickPaymentFragmentModule.provideLoginNavigator$orion_payments_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPaymentsLoginNavigator m40get() {
        return provideLoginNavigator$orion_payments_release(this.module);
    }
}
