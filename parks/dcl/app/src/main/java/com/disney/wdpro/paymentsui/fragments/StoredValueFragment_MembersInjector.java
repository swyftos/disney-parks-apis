package com.disney.wdpro.paymentsui.fragments;

import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes4.dex */
public final class StoredValueFragment_MembersInjector implements MembersInjector<StoredValueFragment> {
    public static void injectViewModelFactory(StoredValueFragment storedValueFragment, PaymentViewModelFactory paymentViewModelFactory) {
        storedValueFragment.viewModelFactory = paymentViewModelFactory;
    }
}
