package com.disney.wdpro.paymentsui.fragments;

import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes4.dex */
public final class PaymentCheckoutFragment_MembersInjector implements MembersInjector<PaymentCheckoutFragment> {
    public static void injectViewModelFactory(PaymentCheckoutFragment paymentCheckoutFragment, PaymentViewModelFactory paymentViewModelFactory) {
        paymentCheckoutFragment.viewModelFactory = paymentViewModelFactory;
    }
}
