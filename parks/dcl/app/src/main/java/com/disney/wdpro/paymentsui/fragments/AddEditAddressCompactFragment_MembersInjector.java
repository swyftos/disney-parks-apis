package com.disney.wdpro.paymentsui.fragments;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes4.dex */
public final class AddEditAddressCompactFragment_MembersInjector implements MembersInjector<AddEditAddressCompactFragment> {
    public static void injectPayViewModelFactory(AddEditAddressCompactFragment addEditAddressCompactFragment, PaymentViewModelFactory paymentViewModelFactory) {
        addEditAddressCompactFragment.payViewModelFactory = paymentViewModelFactory;
    }

    public static void injectViewModelFactory(AddEditAddressCompactFragment addEditAddressCompactFragment, ViewModelProvider.Factory factory) {
        addEditAddressCompactFragment.viewModelFactory = factory;
    }
}
