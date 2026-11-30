package com.disney.wdpro.myplanrevamp.di;

import androidx.lifecycle.ViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanCancelDSPViewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyPlanRevampUIModule_ProvideMyPlanCancelDSPViewModelFactory implements Factory {
    private final Provider<MyPlanCancelDSPViewModel> modelProvider;
    private final MyPlanRevampUIModule module;

    public MyPlanRevampUIModule_ProvideMyPlanCancelDSPViewModelFactory(MyPlanRevampUIModule myPlanRevampUIModule, Provider<MyPlanCancelDSPViewModel> provider) {
        this.module = myPlanRevampUIModule;
        this.modelProvider = provider;
    }

    public static MyPlanRevampUIModule_ProvideMyPlanCancelDSPViewModelFactory create(MyPlanRevampUIModule myPlanRevampUIModule, Provider<MyPlanCancelDSPViewModel> provider) {
        return new MyPlanRevampUIModule_ProvideMyPlanCancelDSPViewModelFactory(myPlanRevampUIModule, provider);
    }

    public static ViewModel provideInstance(MyPlanRevampUIModule myPlanRevampUIModule, Provider<MyPlanCancelDSPViewModel> provider) {
        return proxyProvideMyPlanCancelDSPViewModel(myPlanRevampUIModule, provider.get());
    }

    public static ViewModel proxyProvideMyPlanCancelDSPViewModel(MyPlanRevampUIModule myPlanRevampUIModule, MyPlanCancelDSPViewModel myPlanCancelDSPViewModel) {
        return (ViewModel) Preconditions.checkNotNull(myPlanRevampUIModule.provideMyPlanCancelDSPViewModel(myPlanCancelDSPViewModel), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public ViewModel get() {
        return provideInstance(this.module, this.modelProvider);
    }
}
