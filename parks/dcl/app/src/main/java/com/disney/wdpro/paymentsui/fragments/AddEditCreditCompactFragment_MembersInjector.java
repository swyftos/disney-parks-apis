package com.disney.wdpro.paymentsui.fragments;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes4.dex */
public final class AddEditCreditCompactFragment_MembersInjector implements MembersInjector<AddEditCreditCompactFragment> {
    public static void injectPayViewModelFactory(AddEditCreditCompactFragment addEditCreditCompactFragment, PaymentViewModelFactory paymentViewModelFactory) {
        addEditCreditCompactFragment.payViewModelFactory = paymentViewModelFactory;
    }

    public static void injectViewModelFactory(AddEditCreditCompactFragment addEditCreditCompactFragment, ViewModelProvider.Factory factory) {
        addEditCreditCompactFragment.viewModelFactory = factory;
    }
}
