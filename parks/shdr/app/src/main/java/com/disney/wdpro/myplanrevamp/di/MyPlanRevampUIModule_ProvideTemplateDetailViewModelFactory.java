package com.disney.wdpro.myplanrevamp.di;

import androidx.lifecycle.ViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.TemplateDetailViewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyPlanRevampUIModule_ProvideTemplateDetailViewModelFactory implements Factory {
    private final Provider<TemplateDetailViewModel> modelProvider;
    private final MyPlanRevampUIModule module;

    public MyPlanRevampUIModule_ProvideTemplateDetailViewModelFactory(MyPlanRevampUIModule myPlanRevampUIModule, Provider<TemplateDetailViewModel> provider) {
        this.module = myPlanRevampUIModule;
        this.modelProvider = provider;
    }

    public static MyPlanRevampUIModule_ProvideTemplateDetailViewModelFactory create(MyPlanRevampUIModule myPlanRevampUIModule, Provider<TemplateDetailViewModel> provider) {
        return new MyPlanRevampUIModule_ProvideTemplateDetailViewModelFactory(myPlanRevampUIModule, provider);
    }

    public static ViewModel provideInstance(MyPlanRevampUIModule myPlanRevampUIModule, Provider<TemplateDetailViewModel> provider) {
        return proxyProvideTemplateDetailViewModel(myPlanRevampUIModule, provider.get());
    }

    public static ViewModel proxyProvideTemplateDetailViewModel(MyPlanRevampUIModule myPlanRevampUIModule, TemplateDetailViewModel templateDetailViewModel) {
        return (ViewModel) Preconditions.checkNotNull(myPlanRevampUIModule.provideTemplateDetailViewModel(templateDetailViewModel), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public ViewModel get() {
        return provideInstance(this.module, this.modelProvider);
    }
}
