package com.disney.wdpro.paymentsui.activities;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class DpayOpenWalletActivity_MembersInjector implements MembersInjector<DpayOpenWalletActivity> {
    public static void injectPayViewModelFactory(DpayOpenWalletActivity dpayOpenWalletActivity, PaymentViewModelFactory paymentViewModelFactory) {
        dpayOpenWalletActivity.payViewModelFactory = paymentViewModelFactory;
    }

    public static void injectViewModelFactory(DpayOpenWalletActivity dpayOpenWalletActivity, ViewModelProvider.Factory factory) {
        dpayOpenWalletActivity.viewModelFactory = factory;
    }
}
