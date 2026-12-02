package com.disney.wdpro.paymentsui.fragments;

import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes4.dex */
public final class PaymentOneClickFragment_MembersInjector implements MembersInjector<PaymentOneClickFragment> {
    public static void injectViewModelFactory(PaymentOneClickFragment paymentOneClickFragment, PaymentViewModelFactory paymentViewModelFactory) {
        paymentOneClickFragment.viewModelFactory = paymentViewModelFactory;
    }
}
