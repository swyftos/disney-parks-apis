package com.disney.wdpro.myplanrevamp.di;

import androidx.lifecycle.ViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanEntryPassViewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyPlanRevampUIModule_ProvideMyPlanEntryPassViewModelFactory implements Factory {
    private final Provider<MyPlanEntryPassViewModel> modelProvider;
    private final MyPlanRevampUIModule module;

    public MyPlanRevampUIModule_ProvideMyPlanEntryPassViewModelFactory(MyPlanRevampUIModule myPlanRevampUIModule, Provider<MyPlanEntryPassViewModel> provider) {
        this.module = myPlanRevampUIModule;
        this.modelProvider = provider;
    }

    public static MyPlanRevampUIModule_ProvideMyPlanEntryPassViewModelFactory create(MyPlanRevampUIModule myPlanRevampUIModule, Provider<MyPlanEntryPassViewModel> provider) {
        return new MyPlanRevampUIModule_ProvideMyPlanEntryPassViewModelFactory(myPlanRevampUIModule, provider);
    }

    public static ViewModel provideInstance(MyPlanRevampUIModule myPlanRevampUIModule, Provider<MyPlanEntryPassViewModel> provider) {
        return proxyProvideMyPlanEntryPassViewModel(myPlanRevampUIModule, provider.get());
    }

    public static ViewModel proxyProvideMyPlanEntryPassViewModel(MyPlanRevampUIModule myPlanRevampUIModule, MyPlanEntryPassViewModel myPlanEntryPassViewModel) {
        return (ViewModel) Preconditions.checkNotNull(myPlanRevampUIModule.provideMyPlanEntryPassViewModel(myPlanEntryPassViewModel), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public ViewModel get() {
        return provideInstance(this.module, this.modelProvider);
    }
}
