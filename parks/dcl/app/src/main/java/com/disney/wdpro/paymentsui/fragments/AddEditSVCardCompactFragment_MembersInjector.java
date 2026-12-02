package com.disney.wdpro.paymentsui.fragments;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes4.dex */
public final class AddEditSVCardCompactFragment_MembersInjector implements MembersInjector<AddEditSVCardCompactFragment> {
    public static void injectPayViewModelFactory(AddEditSVCardCompactFragment addEditSVCardCompactFragment, PaymentViewModelFactory paymentViewModelFactory) {
        addEditSVCardCompactFragment.payViewModelFactory = paymentViewModelFactory;
    }

    public static void injectViewModelFactory(AddEditSVCardCompactFragment addEditSVCardCompactFragment, ViewModelProvider.Factory factory) {
        addEditSVCardCompactFragment.viewModelFactory = factory;
    }
}
