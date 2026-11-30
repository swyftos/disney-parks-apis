package com.disney.wdpro.paymentsui.di;

import androidx.lifecycle.r1;
import com.disney.wdpro.paymentsui.viewmodel.RewardsCardEntryViewModel;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class PaymentsUIModule_ProvideRewardsCardEntryViewModelFactory implements e<r1> {
    private final j<RewardsCardEntryViewModel> modelProvider;
    private final PaymentsUIModule module;

    private PaymentsUIModule_ProvideRewardsCardEntryViewModelFactory(PaymentsUIModule paymentsUIModule, j<RewardsCardEntryViewModel> jVar) {
        this.module = paymentsUIModule;
        this.modelProvider = jVar;
    }

    public static PaymentsUIModule_ProvideRewardsCardEntryViewModelFactory create(PaymentsUIModule paymentsUIModule, j<RewardsCardEntryViewModel> jVar) {
        return new PaymentsUIModule_ProvideRewardsCardEntryViewModelFactory(paymentsUIModule, jVar);
    }

    public static r1 provideRewardsCardEntryViewModel(PaymentsUIModule paymentsUIModule, RewardsCardEntryViewModel rewardsCardEntryViewModel) {
        return (r1) i.e(paymentsUIModule.provideRewardsCardEntryViewModel(rewardsCardEntryViewModel));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m20get() {
        return provideRewardsCardEntryViewModel(this.module, (RewardsCardEntryViewModel) this.modelProvider.get());
    }
}
