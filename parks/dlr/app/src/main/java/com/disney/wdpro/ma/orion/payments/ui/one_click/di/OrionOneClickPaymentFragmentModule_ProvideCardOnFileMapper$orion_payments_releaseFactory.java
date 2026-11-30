package com.disney.wdpro.ma.orion.payments.ui.one_click.di;

import com.disney.wdpro.ma.orion.payments.ui.one_click.factory.CardOnFileMapper;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class OrionOneClickPaymentFragmentModule_ProvideCardOnFileMapper$orion_payments_releaseFactory implements e<CardOnFileMapper> {
    private final OrionOneClickPaymentFragmentModule module;

    private OrionOneClickPaymentFragmentModule_ProvideCardOnFileMapper$orion_payments_releaseFactory(OrionOneClickPaymentFragmentModule orionOneClickPaymentFragmentModule) {
        this.module = orionOneClickPaymentFragmentModule;
    }

    public static OrionOneClickPaymentFragmentModule_ProvideCardOnFileMapper$orion_payments_releaseFactory create(OrionOneClickPaymentFragmentModule orionOneClickPaymentFragmentModule) {
        return new OrionOneClickPaymentFragmentModule_ProvideCardOnFileMapper$orion_payments_releaseFactory(orionOneClickPaymentFragmentModule);
    }

    public static CardOnFileMapper provideCardOnFileMapper$orion_payments_release(OrionOneClickPaymentFragmentModule orionOneClickPaymentFragmentModule) {
        return (CardOnFileMapper) i.e(orionOneClickPaymentFragmentModule.provideCardOnFileMapper$orion_payments_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CardOnFileMapper m39get() {
        return provideCardOnFileMapper$orion_payments_release(this.module);
    }
}
