package com.disney.wdpro.myplanrevamp.di;

import androidx.lifecycle.ViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanMapListViewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyPlanRevampUIModule_ProvideMyPlanMapListViewModelFactory implements Factory {
    private final Provider<MyPlanMapListViewModel> modelProvider;
    private final MyPlanRevampUIModule module;

    public MyPlanRevampUIModule_ProvideMyPlanMapListViewModelFactory(MyPlanRevampUIModule myPlanRevampUIModule, Provider<MyPlanMapListViewModel> provider) {
        this.module = myPlanRevampUIModule;
        this.modelProvider = provider;
    }

    public static MyPlanRevampUIModule_ProvideMyPlanMapListViewModelFactory create(MyPlanRevampUIModule myPlanRevampUIModule, Provider<MyPlanMapListViewModel> provider) {
        return new MyPlanRevampUIModule_ProvideMyPlanMapListViewModelFactory(myPlanRevampUIModule, provider);
    }

    public static ViewModel provideInstance(MyPlanRevampUIModule myPlanRevampUIModule, Provider<MyPlanMapListViewModel> provider) {
        return proxyProvideMyPlanMapListViewModel(myPlanRevampUIModule, provider.get());
    }

    public static ViewModel proxyProvideMyPlanMapListViewModel(MyPlanRevampUIModule myPlanRevampUIModule, MyPlanMapListViewModel myPlanMapListViewModel) {
        return (ViewModel) Preconditions.checkNotNull(myPlanRevampUIModule.provideMyPlanMapListViewModel(myPlanMapListViewModel), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public ViewModel get() {
        return provideInstance(this.module, this.modelProvider);
    }
}
