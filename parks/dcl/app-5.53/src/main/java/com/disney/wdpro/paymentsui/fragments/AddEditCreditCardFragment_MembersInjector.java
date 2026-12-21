package com.disney.wdpro.paymentsui.fragments;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class AddEditCreditCardFragment_MembersInjector implements MembersInjector<AddEditCreditCardFragment> {
    public static void injectPayViewModelFactory(AddEditCreditCardFragment addEditCreditCardFragment, PaymentViewModelFactory paymentViewModelFactory) {
        addEditCreditCardFragment.payViewModelFactory = paymentViewModelFactory;
    }

    public static void injectViewModelFactory(AddEditCreditCardFragment addEditCreditCardFragment, ViewModelProvider.Factory factory) {
        addEditCreditCardFragment.viewModelFactory = factory;
    }
}
