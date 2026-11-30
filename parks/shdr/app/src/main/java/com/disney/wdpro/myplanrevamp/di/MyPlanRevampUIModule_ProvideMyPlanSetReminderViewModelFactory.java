package com.disney.wdpro.myplanrevamp.di;

import androidx.lifecycle.ViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanSetReminderViewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyPlanRevampUIModule_ProvideMyPlanSetReminderViewModelFactory implements Factory {
    private final Provider<MyPlanSetReminderViewModel> modelProvider;
    private final MyPlanRevampUIModule module;

    public MyPlanRevampUIModule_ProvideMyPlanSetReminderViewModelFactory(MyPlanRevampUIModule myPlanRevampUIModule, Provider<MyPlanSetReminderViewModel> provider) {
        this.module = myPlanRevampUIModule;
        this.modelProvider = provider;
    }

    public static MyPlanRevampUIModule_ProvideMyPlanSetReminderViewModelFactory create(MyPlanRevampUIModule myPlanRevampUIModule, Provider<MyPlanSetReminderViewModel> provider) {
        return new MyPlanRevampUIModule_ProvideMyPlanSetReminderViewModelFactory(myPlanRevampUIModule, provider);
    }

    public static ViewModel provideInstance(MyPlanRevampUIModule myPlanRevampUIModule, Provider<MyPlanSetReminderViewModel> provider) {
        return proxyProvideMyPlanSetReminderViewModel(myPlanRevampUIModule, provider.get());
    }

    public static ViewModel proxyProvideMyPlanSetReminderViewModel(MyPlanRevampUIModule myPlanRevampUIModule, MyPlanSetReminderViewModel myPlanSetReminderViewModel) {
        return (ViewModel) Preconditions.checkNotNull(myPlanRevampUIModule.provideMyPlanSetReminderViewModel(myPlanSetReminderViewModel), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public ViewModel get() {
        return provideInstance(this.module, this.modelProvider);
    }
}
