package com.disney.wdpro.paymentsui.fragments;

import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes4.dex */
public final class PaymentOptionsFragment_MembersInjector implements MembersInjector<PaymentOptionsFragment> {
    public static void injectViewModelFactory(PaymentOptionsFragment paymentOptionsFragment, PaymentViewModelFactory paymentViewModelFactory) {
        paymentOptionsFragment.viewModelFactory = paymentViewModelFactory;
    }
}
