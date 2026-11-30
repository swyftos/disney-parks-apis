package com.disney.wdpro.myplanrevamp.di;

import androidx.lifecycle.ViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.EditPlanInfoViewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyPlanRevampUIModule_ProvideEditPlanInfoViewModelFactory implements Factory {
    private final Provider<EditPlanInfoViewModel> modelProvider;
    private final MyPlanRevampUIModule module;

    public MyPlanRevampUIModule_ProvideEditPlanInfoViewModelFactory(MyPlanRevampUIModule myPlanRevampUIModule, Provider<EditPlanInfoViewModel> provider) {
        this.module = myPlanRevampUIModule;
        this.modelProvider = provider;
    }

    public static MyPlanRevampUIModule_ProvideEditPlanInfoViewModelFactory create(MyPlanRevampUIModule myPlanRevampUIModule, Provider<EditPlanInfoViewModel> provider) {
        return new MyPlanRevampUIModule_ProvideEditPlanInfoViewModelFactory(myPlanRevampUIModule, provider);
    }

    public static ViewModel provideInstance(MyPlanRevampUIModule myPlanRevampUIModule, Provider<EditPlanInfoViewModel> provider) {
        return proxyProvideEditPlanInfoViewModel(myPlanRevampUIModule, provider.get());
    }

    public static ViewModel proxyProvideEditPlanInfoViewModel(MyPlanRevampUIModule myPlanRevampUIModule, EditPlanInfoViewModel editPlanInfoViewModel) {
        return (ViewModel) Preconditions.checkNotNull(myPlanRevampUIModule.provideEditPlanInfoViewModel(editPlanInfoViewModel), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public ViewModel get() {
        return provideInstance(this.module, this.modelProvider);
    }
}
