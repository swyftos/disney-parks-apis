package com.disney.wdpro.paymentsui.fragments;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes4.dex */
public final class WalletFragment_MembersInjector implements MembersInjector<WalletFragment> {
    public static void injectPayViewModelFactory(WalletFragment walletFragment, PaymentViewModelFactory paymentViewModelFactory) {
        walletFragment.payViewModelFactory = paymentViewModelFactory;
    }

    public static void injectViewModelFactory(WalletFragment walletFragment, ViewModelProvider.Factory factory) {
        walletFragment.viewModelFactory = factory;
    }
}
