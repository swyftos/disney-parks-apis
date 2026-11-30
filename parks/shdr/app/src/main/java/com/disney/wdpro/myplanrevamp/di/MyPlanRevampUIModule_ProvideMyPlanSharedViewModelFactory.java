package com.disney.wdpro.myplanrevamp.di;

import android.content.Context;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanSharedViewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyPlanRevampUIModule_ProvideMyPlanSharedViewModelFactory implements Factory {
    private final Provider<Context> contextProvider;
    private final MyPlanRevampUIModule module;

    public MyPlanRevampUIModule_ProvideMyPlanSharedViewModelFactory(MyPlanRevampUIModule myPlanRevampUIModule, Provider<Context> provider) {
        this.module = myPlanRevampUIModule;
        this.contextProvider = provider;
    }

    public static MyPlanRevampUIModule_ProvideMyPlanSharedViewModelFactory create(MyPlanRevampUIModule myPlanRevampUIModule, Provider<Context> provider) {
        return new MyPlanRevampUIModule_ProvideMyPlanSharedViewModelFactory(myPlanRevampUIModule, provider);
    }

    public static MyPlanSharedViewModel provideInstance(MyPlanRevampUIModule myPlanRevampUIModule, Provider<Context> provider) {
        return proxyProvideMyPlanSharedViewModel(myPlanRevampUIModule, provider.get());
    }

    public static MyPlanSharedViewModel proxyProvideMyPlanSharedViewModel(MyPlanRevampUIModule myPlanRevampUIModule, Context context) {
        return (MyPlanSharedViewModel) Preconditions.checkNotNull(myPlanRevampUIModule.provideMyPlanSharedViewModel(context), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public MyPlanSharedViewModel get() {
        return provideInstance(this.module, this.contextProvider);
    }
}
