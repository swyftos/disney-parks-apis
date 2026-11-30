package com.disney.wdpro.myplanrevamp.di;

import androidx.lifecycle.ViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.TemplateListViewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyPlanRevampUIModule_ProvideTemplateListViewModelFactory implements Factory {
    private final Provider<TemplateListViewModel> modelProvider;
    private final MyPlanRevampUIModule module;

    public MyPlanRevampUIModule_ProvideTemplateListViewModelFactory(MyPlanRevampUIModule myPlanRevampUIModule, Provider<TemplateListViewModel> provider) {
        this.module = myPlanRevampUIModule;
        this.modelProvider = provider;
    }

    public static MyPlanRevampUIModule_ProvideTemplateListViewModelFactory create(MyPlanRevampUIModule myPlanRevampUIModule, Provider<TemplateListViewModel> provider) {
        return new MyPlanRevampUIModule_ProvideTemplateListViewModelFactory(myPlanRevampUIModule, provider);
    }

    public static ViewModel provideInstance(MyPlanRevampUIModule myPlanRevampUIModule, Provider<TemplateListViewModel> provider) {
        return proxyProvideTemplateListViewModel(myPlanRevampUIModule, provider.get());
    }

    public static ViewModel proxyProvideTemplateListViewModel(MyPlanRevampUIModule myPlanRevampUIModule, TemplateListViewModel templateListViewModel) {
        return (ViewModel) Preconditions.checkNotNull(myPlanRevampUIModule.provideTemplateListViewModel(templateListViewModel), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public ViewModel get() {
        return provideInstance(this.module, this.modelProvider);
    }
}
