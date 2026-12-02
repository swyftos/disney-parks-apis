package com.disney.wdpro.paymentsui.fragments;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes4.dex */
public final class AddEditSVCardFragment_MembersInjector implements MembersInjector<AddEditSVCardFragment> {
    public static void injectPayViewModelFactory(AddEditSVCardFragment addEditSVCardFragment, PaymentViewModelFactory paymentViewModelFactory) {
        addEditSVCardFragment.payViewModelFactory = paymentViewModelFactory;
    }

    public static void injectViewModelFactory(AddEditSVCardFragment addEditSVCardFragment, ViewModelProvider.Factory factory) {
        addEditSVCardFragment.viewModelFactory = factory;
    }
}
