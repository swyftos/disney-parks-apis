package com.disney.wdpro.paymentsui.fragments;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class AddressListCompactFragment_MembersInjector implements MembersInjector<AddressListCompactFragment> {
    public static void injectPayViewModelFactory(AddressListCompactFragment addressListCompactFragment, PaymentViewModelFactory paymentViewModelFactory) {
        addressListCompactFragment.payViewModelFactory = paymentViewModelFactory;
    }

    public static void injectViewModelFactory(AddressListCompactFragment addressListCompactFragment, ViewModelProvider.Factory factory) {
        addressListCompactFragment.viewModelFactory = factory;
    }
}
