package com.disney.wdpro.myplanrevamp.di;

import androidx.lifecycle.ViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.AllPlanViewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyPlanRevampUIModule_ProvideAllPlanViewModelFactory implements Factory {
    private final Provider<AllPlanViewModel> modelProvider;
    private final MyPlanRevampUIModule module;

    public MyPlanRevampUIModule_ProvideAllPlanViewModelFactory(MyPlanRevampUIModule myPlanRevampUIModule, Provider<AllPlanViewModel> provider) {
        this.module = myPlanRevampUIModule;
        this.modelProvider = provider;
    }

    public static MyPlanRevampUIModule_ProvideAllPlanViewModelFactory create(MyPlanRevampUIModule myPlanRevampUIModule, Provider<AllPlanViewModel> provider) {
        return new MyPlanRevampUIModule_ProvideAllPlanViewModelFactory(myPlanRevampUIModule, provider);
    }

    public static ViewModel provideInstance(MyPlanRevampUIModule myPlanRevampUIModule, Provider<AllPlanViewModel> provider) {
        return proxyProvideAllPlanViewModel(myPlanRevampUIModule, provider.get());
    }

    public static ViewModel proxyProvideAllPlanViewModel(MyPlanRevampUIModule myPlanRevampUIModule, AllPlanViewModel allPlanViewModel) {
        return (ViewModel) Preconditions.checkNotNull(myPlanRevampUIModule.provideAllPlanViewModel(allPlanViewModel), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public ViewModel get() {
        return provideInstance(this.module, this.modelProvider);
    }
}
