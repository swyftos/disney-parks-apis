package com.disney.wdpro.paymentsui.di;

import androidx.lifecycle.r1;
import com.disney.wdpro.paymentsui.viewmodel.CreditCardEntryViewModel;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes22.dex */
public final class PaymentsUIModule_ProvideCreditCardEntryViewModelFactory implements e<r1> {
    private final j<CreditCardEntryViewModel> modelProvider;
    private final PaymentsUIModule module;

    private PaymentsUIModule_ProvideCreditCardEntryViewModelFactory(PaymentsUIModule paymentsUIModule, j<CreditCardEntryViewModel> jVar) {
        this.module = paymentsUIModule;
        this.modelProvider = jVar;
    }

    public static PaymentsUIModule_ProvideCreditCardEntryViewModelFactory create(PaymentsUIModule paymentsUIModule, j<CreditCardEntryViewModel> jVar) {
        return new PaymentsUIModule_ProvideCreditCardEntryViewModelFactory(paymentsUIModule, jVar);
    }

    public static r1 provideCreditCardEntryViewModel(PaymentsUIModule paymentsUIModule, CreditCardEntryViewModel creditCardEntryViewModel) {
        return (r1) i.e(paymentsUIModule.provideCreditCardEntryViewModel(creditCardEntryViewModel));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m13get() {
        return provideCreditCardEntryViewModel(this.module, (CreditCardEntryViewModel) this.modelProvider.get());
    }
}
