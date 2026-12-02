package com.disney.wdpro.paymentsui.fragments;

import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes4.dex */
public final class PaymentCompactFragment_MembersInjector implements MembersInjector<PaymentCompactFragment> {
    public static void injectViewModelFactory(PaymentCompactFragment paymentCompactFragment, PaymentViewModelFactory paymentViewModelFactory) {
        paymentCompactFragment.viewModelFactory = paymentViewModelFactory;
    }
}
