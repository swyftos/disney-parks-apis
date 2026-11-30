package com.disney.wdpro.myplanrevamp.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssemble;
import com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssembleImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyPlanRevampUIModule_ProvideMyPlanViewAssembleFactory implements Factory {
    private final MyPlanRevampUIModule module;
    private final Provider<MyPlanViewAssembleImpl> myPlanViewAssembleImplProvider;
    private final Provider<ProxyFactory> proxyFactoryProvider;

    public MyPlanRevampUIModule_ProvideMyPlanViewAssembleFactory(MyPlanRevampUIModule myPlanRevampUIModule, Provider<ProxyFactory> provider, Provider<MyPlanViewAssembleImpl> provider2) {
        this.module = myPlanRevampUIModule;
        this.proxyFactoryProvider = provider;
        this.myPlanViewAssembleImplProvider = provider2;
    }

    public static MyPlanRevampUIModule_ProvideMyPlanViewAssembleFactory create(MyPlanRevampUIModule myPlanRevampUIModule, Provider<ProxyFactory> provider, Provider<MyPlanViewAssembleImpl> provider2) {
        return new MyPlanRevampUIModule_ProvideMyPlanViewAssembleFactory(myPlanRevampUIModule, provider, provider2);
    }

    public static MyPlanViewAssemble provideInstance(MyPlanRevampUIModule myPlanRevampUIModule, Provider<ProxyFactory> provider, Provider<MyPlanViewAssembleImpl> provider2) {
        return proxyProvideMyPlanViewAssemble(myPlanRevampUIModule, provider.get(), provider2.get());
    }

    public static MyPlanViewAssemble proxyProvideMyPlanViewAssemble(MyPlanRevampUIModule myPlanRevampUIModule, ProxyFactory proxyFactory, MyPlanViewAssembleImpl myPlanViewAssembleImpl) {
        return (MyPlanViewAssemble) Preconditions.checkNotNull(myPlanRevampUIModule.provideMyPlanViewAssemble(proxyFactory, myPlanViewAssembleImpl), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public MyPlanViewAssemble get() {
        return provideInstance(this.module, this.proxyFactoryProvider, this.myPlanViewAssembleImplProvider);
    }
}
