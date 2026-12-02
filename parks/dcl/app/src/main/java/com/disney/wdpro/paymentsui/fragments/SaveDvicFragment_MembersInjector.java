package com.disney.wdpro.paymentsui.fragments;

import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes4.dex */
public final class SaveDvicFragment_MembersInjector implements MembersInjector<SaveDvicFragment> {
    public static void injectViewModelFactory(SaveDvicFragment saveDvicFragment, PaymentViewModelFactory paymentViewModelFactory) {
        saveDvicFragment.viewModelFactory = paymentViewModelFactory;
    }
}
