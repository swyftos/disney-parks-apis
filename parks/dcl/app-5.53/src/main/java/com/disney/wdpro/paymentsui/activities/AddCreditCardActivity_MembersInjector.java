package com.disney.wdpro.paymentsui.activities;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class AddCreditCardActivity_MembersInjector implements MembersInjector<AddCreditCardActivity> {
    public static void injectPayViewModelFactory(AddCreditCardActivity addCreditCardActivity, PaymentViewModelFactory paymentViewModelFactory) {
        addCreditCardActivity.payViewModelFactory = paymentViewModelFactory;
    }

    public static void injectViewModelFactory(AddCreditCardActivity addCreditCardActivity, ViewModelProvider.Factory factory) {
        addCreditCardActivity.viewModelFactory = factory;
    }
}
