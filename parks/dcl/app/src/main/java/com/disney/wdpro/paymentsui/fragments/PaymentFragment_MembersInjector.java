package com.disney.wdpro.paymentsui.fragments;

import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes4.dex */
public final class PaymentFragment_MembersInjector implements MembersInjector<PaymentFragment> {
    public static void injectViewModelFactory(PaymentFragment paymentFragment, PaymentViewModelFactory paymentViewModelFactory) {
        paymentFragment.viewModelFactory = paymentViewModelFactory;
    }
}
