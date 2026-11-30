package com.disney.wdpro.myplanrevamp.di;

import androidx.lifecycle.ViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanSearchViewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyPlanRevampUIModule_ProvideMyPlanSearchViewModelFactory implements Factory {
    private final Provider<MyPlanSearchViewModel> modelProvider;
    private final MyPlanRevampUIModule module;

    public MyPlanRevampUIModule_ProvideMyPlanSearchViewModelFactory(MyPlanRevampUIModule myPlanRevampUIModule, Provider<MyPlanSearchViewModel> provider) {
        this.module = myPlanRevampUIModule;
        this.modelProvider = provider;
    }

    public static MyPlanRevampUIModule_ProvideMyPlanSearchViewModelFactory create(MyPlanRevampUIModule myPlanRevampUIModule, Provider<MyPlanSearchViewModel> provider) {
        return new MyPlanRevampUIModule_ProvideMyPlanSearchViewModelFactory(myPlanRevampUIModule, provider);
    }

    public static ViewModel provideInstance(MyPlanRevampUIModule myPlanRevampUIModule, Provider<MyPlanSearchViewModel> provider) {
        return proxyProvideMyPlanSearchViewModel(myPlanRevampUIModule, provider.get());
    }

    public static ViewModel proxyProvideMyPlanSearchViewModel(MyPlanRevampUIModule myPlanRevampUIModule, MyPlanSearchViewModel myPlanSearchViewModel) {
        return (ViewModel) Preconditions.checkNotNull(myPlanRevampUIModule.provideMyPlanSearchViewModel(myPlanSearchViewModel), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public ViewModel get() {
        return provideInstance(this.module, this.modelProvider);
    }
}
