package com.disney.wdpro.myplanrevamp.di;

import androidx.lifecycle.ViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.TemplateFilterViewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyPlanRevampUIModule_ProvideTemplateFilterViewModelFactory implements Factory {
    private final Provider<TemplateFilterViewModel> modelProvider;
    private final MyPlanRevampUIModule module;

    public MyPlanRevampUIModule_ProvideTemplateFilterViewModelFactory(MyPlanRevampUIModule myPlanRevampUIModule, Provider<TemplateFilterViewModel> provider) {
        this.module = myPlanRevampUIModule;
        this.modelProvider = provider;
    }

    public static MyPlanRevampUIModule_ProvideTemplateFilterViewModelFactory create(MyPlanRevampUIModule myPlanRevampUIModule, Provider<TemplateFilterViewModel> provider) {
        return new MyPlanRevampUIModule_ProvideTemplateFilterViewModelFactory(myPlanRevampUIModule, provider);
    }

    public static ViewModel provideInstance(MyPlanRevampUIModule myPlanRevampUIModule, Provider<TemplateFilterViewModel> provider) {
        return proxyProvideTemplateFilterViewModel(myPlanRevampUIModule, provider.get());
    }

    public static ViewModel proxyProvideTemplateFilterViewModel(MyPlanRevampUIModule myPlanRevampUIModule, TemplateFilterViewModel templateFilterViewModel) {
        return (ViewModel) Preconditions.checkNotNull(myPlanRevampUIModule.provideTemplateFilterViewModel(templateFilterViewModel), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public ViewModel get() {
        return provideInstance(this.module, this.modelProvider);
    }
}
