package com.disney.wdpro.myplanrevamp.di;

import androidx.lifecycle.ViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.HistoryPlanDetailViewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyPlanRevampUIModule_ProvideHistoryPlanDetailViewModelFactory implements Factory {
    private final Provider<HistoryPlanDetailViewModel> modelProvider;
    private final MyPlanRevampUIModule module;

    public MyPlanRevampUIModule_ProvideHistoryPlanDetailViewModelFactory(MyPlanRevampUIModule myPlanRevampUIModule, Provider<HistoryPlanDetailViewModel> provider) {
        this.module = myPlanRevampUIModule;
        this.modelProvider = provider;
    }

    public static MyPlanRevampUIModule_ProvideHistoryPlanDetailViewModelFactory create(MyPlanRevampUIModule myPlanRevampUIModule, Provider<HistoryPlanDetailViewModel> provider) {
        return new MyPlanRevampUIModule_ProvideHistoryPlanDetailViewModelFactory(myPlanRevampUIModule, provider);
    }

    public static ViewModel provideInstance(MyPlanRevampUIModule myPlanRevampUIModule, Provider<HistoryPlanDetailViewModel> provider) {
        return proxyProvideHistoryPlanDetailViewModel(myPlanRevampUIModule, provider.get());
    }

    public static ViewModel proxyProvideHistoryPlanDetailViewModel(MyPlanRevampUIModule myPlanRevampUIModule, HistoryPlanDetailViewModel historyPlanDetailViewModel) {
        return (ViewModel) Preconditions.checkNotNull(myPlanRevampUIModule.provideHistoryPlanDetailViewModel(historyPlanDetailViewModel), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public ViewModel get() {
        return provideInstance(this.module, this.modelProvider);
    }
}
