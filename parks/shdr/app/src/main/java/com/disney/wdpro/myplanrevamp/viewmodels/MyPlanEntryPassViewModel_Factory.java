package com.disney.wdpro.myplanrevamp.viewmodels;

import com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssemble;
import com.squareup.otto.StickyEventBus;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyPlanEntryPassViewModel_Factory implements Factory {
    private final Provider<StickyEventBus> busProvider;
    private final Provider<MyPlanViewAssemble> myPlanViewAssembleProvider;

    public MyPlanEntryPassViewModel_Factory(Provider<MyPlanViewAssemble> provider, Provider<StickyEventBus> provider2) {
        this.myPlanViewAssembleProvider = provider;
        this.busProvider = provider2;
    }

    public static MyPlanEntryPassViewModel_Factory create(Provider<MyPlanViewAssemble> provider, Provider<StickyEventBus> provider2) {
        return new MyPlanEntryPassViewModel_Factory(provider, provider2);
    }

    public static MyPlanEntryPassViewModel newMyPlanEntryPassViewModel(MyPlanViewAssemble myPlanViewAssemble, StickyEventBus stickyEventBus) {
        return new MyPlanEntryPassViewModel(myPlanViewAssemble, stickyEventBus);
    }

    public static MyPlanEntryPassViewModel provideInstance(Provider<MyPlanViewAssemble> provider, Provider<StickyEventBus> provider2) {
        return new MyPlanEntryPassViewModel(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public MyPlanEntryPassViewModel get() {
        return provideInstance(this.myPlanViewAssembleProvider, this.busProvider);
    }
}
