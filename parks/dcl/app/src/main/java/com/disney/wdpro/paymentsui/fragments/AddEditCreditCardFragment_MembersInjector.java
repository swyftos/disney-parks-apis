package com.disney.wdpro.paymentsui.fragments;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes4.dex */
public final class AddEditCreditCardFragment_MembersInjector implements MembersInjector<AddEditCreditCardFragment> {
    public static void injectPayViewModelFactory(AddEditCreditCardFragment addEditCreditCardFragment, PaymentViewModelFactory paymentViewModelFactory) {
        addEditCreditCardFragment.payViewModelFactory = paymentViewModelFactory;
    }

    public static void injectViewModelFactory(AddEditCreditCardFragment addEditCreditCardFragment, ViewModelProvider.Factory factory) {
        addEditCreditCardFragment.viewModelFactory = factory;
    }
}
