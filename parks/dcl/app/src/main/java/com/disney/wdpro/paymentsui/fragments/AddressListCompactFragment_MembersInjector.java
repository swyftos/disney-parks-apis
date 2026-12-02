package com.disney.wdpro.paymentsui.fragments;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes4.dex */
public final class AddressListCompactFragment_MembersInjector implements MembersInjector<AddressListCompactFragment> {
    public static void injectPayViewModelFactory(AddressListCompactFragment addressListCompactFragment, PaymentViewModelFactory paymentViewModelFactory) {
        addressListCompactFragment.payViewModelFactory = paymentViewModelFactory;
    }

    public static void injectViewModelFactory(AddressListCompactFragment addressListCompactFragment, ViewModelProvider.Factory factory) {
        addressListCompactFragment.viewModelFactory = factory;
    }
}
