package com.disney.wdpro.myplanrevamp.di;

import androidx.lifecycle.ViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanCalenderViewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyPlanRevampUIModule_ProvideMyPlanCalenderViewModelFactory implements Factory {
    private final Provider<MyPlanCalenderViewModel> modelProvider;
    private final MyPlanRevampUIModule module;

    public MyPlanRevampUIModule_ProvideMyPlanCalenderViewModelFactory(MyPlanRevampUIModule myPlanRevampUIModule, Provider<MyPlanCalenderViewModel> provider) {
        this.module = myPlanRevampUIModule;
        this.modelProvider = provider;
    }

    public static MyPlanRevampUIModule_ProvideMyPlanCalenderViewModelFactory create(MyPlanRevampUIModule myPlanRevampUIModule, Provider<MyPlanCalenderViewModel> provider) {
        return new MyPlanRevampUIModule_ProvideMyPlanCalenderViewModelFactory(myPlanRevampUIModule, provider);
    }

    public static ViewModel provideInstance(MyPlanRevampUIModule myPlanRevampUIModule, Provider<MyPlanCalenderViewModel> provider) {
        return proxyProvideMyPlanCalenderViewModel(myPlanRevampUIModule, provider.get());
    }

    public static ViewModel proxyProvideMyPlanCalenderViewModel(MyPlanRevampUIModule myPlanRevampUIModule, MyPlanCalenderViewModel myPlanCalenderViewModel) {
        return (ViewModel) Preconditions.checkNotNull(myPlanRevampUIModule.provideMyPlanCalenderViewModel(myPlanCalenderViewModel), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public ViewModel get() {
        return provideInstance(this.module, this.modelProvider);
    }
}
