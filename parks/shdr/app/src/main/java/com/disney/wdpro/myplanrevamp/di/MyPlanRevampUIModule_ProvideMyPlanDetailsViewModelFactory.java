package com.disney.wdpro.myplanrevamp.di;

import androidx.lifecycle.ViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanDetailsViewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyPlanRevampUIModule_ProvideMyPlanDetailsViewModelFactory implements Factory {
    private final Provider<MyPlanDetailsViewModel> modelProvider;
    private final MyPlanRevampUIModule module;

    public MyPlanRevampUIModule_ProvideMyPlanDetailsViewModelFactory(MyPlanRevampUIModule myPlanRevampUIModule, Provider<MyPlanDetailsViewModel> provider) {
        this.module = myPlanRevampUIModule;
        this.modelProvider = provider;
    }

    public static MyPlanRevampUIModule_ProvideMyPlanDetailsViewModelFactory create(MyPlanRevampUIModule myPlanRevampUIModule, Provider<MyPlanDetailsViewModel> provider) {
        return new MyPlanRevampUIModule_ProvideMyPlanDetailsViewModelFactory(myPlanRevampUIModule, provider);
    }

    public static ViewModel provideInstance(MyPlanRevampUIModule myPlanRevampUIModule, Provider<MyPlanDetailsViewModel> provider) {
        return proxyProvideMyPlanDetailsViewModel(myPlanRevampUIModule, provider.get());
    }

    public static ViewModel proxyProvideMyPlanDetailsViewModel(MyPlanRevampUIModule myPlanRevampUIModule, MyPlanDetailsViewModel myPlanDetailsViewModel) {
        return (ViewModel) Preconditions.checkNotNull(myPlanRevampUIModule.provideMyPlanDetailsViewModel(myPlanDetailsViewModel), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public ViewModel get() {
        return provideInstance(this.module, this.modelProvider);
    }
}
