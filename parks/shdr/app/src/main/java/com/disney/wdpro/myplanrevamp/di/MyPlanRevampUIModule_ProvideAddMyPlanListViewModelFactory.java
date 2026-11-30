package com.disney.wdpro.myplanrevamp.di;

import androidx.lifecycle.ViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.AddMyPlanListViewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyPlanRevampUIModule_ProvideAddMyPlanListViewModelFactory implements Factory {
    private final Provider<AddMyPlanListViewModel> modelProvider;
    private final MyPlanRevampUIModule module;

    public MyPlanRevampUIModule_ProvideAddMyPlanListViewModelFactory(MyPlanRevampUIModule myPlanRevampUIModule, Provider<AddMyPlanListViewModel> provider) {
        this.module = myPlanRevampUIModule;
        this.modelProvider = provider;
    }

    public static MyPlanRevampUIModule_ProvideAddMyPlanListViewModelFactory create(MyPlanRevampUIModule myPlanRevampUIModule, Provider<AddMyPlanListViewModel> provider) {
        return new MyPlanRevampUIModule_ProvideAddMyPlanListViewModelFactory(myPlanRevampUIModule, provider);
    }

    public static ViewModel provideInstance(MyPlanRevampUIModule myPlanRevampUIModule, Provider<AddMyPlanListViewModel> provider) {
        return proxyProvideAddMyPlanListViewModel(myPlanRevampUIModule, provider.get());
    }

    public static ViewModel proxyProvideAddMyPlanListViewModel(MyPlanRevampUIModule myPlanRevampUIModule, AddMyPlanListViewModel addMyPlanListViewModel) {
        return (ViewModel) Preconditions.checkNotNull(myPlanRevampUIModule.provideAddMyPlanListViewModel(addMyPlanListViewModel), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public ViewModel get() {
        return provideInstance(this.module, this.modelProvider);
    }
}
