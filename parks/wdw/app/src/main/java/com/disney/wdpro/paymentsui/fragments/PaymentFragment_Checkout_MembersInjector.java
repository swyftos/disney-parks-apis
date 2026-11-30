package com.disney.wdpro.paymentsui.fragments;

import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;

/* JADX INFO: loaded from: classes22.dex */
public final class PaymentFragment_Checkout_MembersInjector implements im0.b<PaymentFragment.Checkout> {
    private final jm0.j<PaymentViewModelFactory> viewModelFactoryProvider;

    private PaymentFragment_Checkout_MembersInjector(jm0.j<PaymentViewModelFactory> jVar) {
        this.viewModelFactoryProvider = jVar;
    }

    public static im0.b<PaymentFragment.Checkout> create(jm0.j<PaymentViewModelFactory> jVar) {
        return new PaymentFragment_Checkout_MembersInjector(jVar);
    }

    public static void injectViewModelFactory(PaymentFragment.Checkout checkout, PaymentViewModelFactory paymentViewModelFactory) {
        checkout.viewModelFactory = paymentViewModelFactory;
    }

    public void injectMembers(PaymentFragment.Checkout checkout) {
        injectViewModelFactory(checkout, (PaymentViewModelFactory) this.viewModelFactoryProvider.get());
    }
}
