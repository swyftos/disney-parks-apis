package com.disney.wdpro.paymentsui.di;

import androidx.lifecycle.r1;
import com.disney.wdpro.paymentsui.viewmodel.GiftCardsEntryViewModel;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class PaymentsUIModule_ProvideGiftCardsEntryViewModelFactory implements e<r1> {
    private final j<GiftCardsEntryViewModel> modelProvider;
    private final PaymentsUIModule module;

    private PaymentsUIModule_ProvideGiftCardsEntryViewModelFactory(PaymentsUIModule paymentsUIModule, j<GiftCardsEntryViewModel> jVar) {
        this.module = paymentsUIModule;
        this.modelProvider = jVar;
    }

    public static PaymentsUIModule_ProvideGiftCardsEntryViewModelFactory create(PaymentsUIModule paymentsUIModule, j<GiftCardsEntryViewModel> jVar) {
        return new PaymentsUIModule_ProvideGiftCardsEntryViewModelFactory(paymentsUIModule, jVar);
    }

    public static r1 provideGiftCardsEntryViewModel(PaymentsUIModule paymentsUIModule, GiftCardsEntryViewModel giftCardsEntryViewModel) {
        return (r1) i.e(paymentsUIModule.provideGiftCardsEntryViewModel(giftCardsEntryViewModel));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m15get() {
        return provideGiftCardsEntryViewModel(this.module, (GiftCardsEntryViewModel) this.modelProvider.get());
    }
}
