package com.disney.wdpro.paymentsui.fragments;

import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class PaymentFragment_Checkout_MembersInjector implements sk0.b<PaymentFragment.Checkout> {
    private final tk0.j<PaymentViewModelFactory> viewModelFactoryProvider;

    private PaymentFragment_Checkout_MembersInjector(tk0.j<PaymentViewModelFactory> jVar) {
        this.viewModelFactoryProvider = jVar;
    }

    public static sk0.b<PaymentFragment.Checkout> create(tk0.j<PaymentViewModelFactory> jVar) {
        return new PaymentFragment_Checkout_MembersInjector(jVar);
    }

    public static void injectViewModelFactory(PaymentFragment.Checkout checkout, PaymentViewModelFactory paymentViewModelFactory) {
        checkout.viewModelFactory = paymentViewModelFactory;
    }

    public void injectMembers(PaymentFragment.Checkout checkout) {
        injectViewModelFactory(checkout, (PaymentViewModelFactory) this.viewModelFactoryProvider.get());
    }
}
