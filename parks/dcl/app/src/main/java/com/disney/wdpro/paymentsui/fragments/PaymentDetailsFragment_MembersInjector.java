package com.disney.wdpro.paymentsui.fragments;

import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes4.dex */
public final class PaymentDetailsFragment_MembersInjector implements MembersInjector<PaymentDetailsFragment> {
    public static void injectPayViewModelFactory(PaymentDetailsFragment paymentDetailsFragment, PaymentViewModelFactory paymentViewModelFactory) {
        paymentDetailsFragment.payViewModelFactory = paymentViewModelFactory;
    }
}
