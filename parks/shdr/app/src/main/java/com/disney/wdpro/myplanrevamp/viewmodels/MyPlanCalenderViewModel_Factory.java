package com.disney.wdpro.myplanrevamp.viewmodels;

import android.content.Context;
import com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssemble;
import com.squareup.otto.StickyEventBus;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyPlanCalenderViewModel_Factory implements Factory {
    private final Provider<StickyEventBus> busProvider;
    private final Provider<Context> contextProvider;
    private final Provider<MyPlanViewAssemble> myPlanViewAssembleProvider;

    public MyPlanCalenderViewModel_Factory(Provider<Context> provider, Provider<MyPlanViewAssemble> provider2, Provider<StickyEventBus> provider3) {
        this.contextProvider = provider;
        this.myPlanViewAssembleProvider = provider2;
        this.busProvider = provider3;
    }

    public static MyPlanCalenderViewModel_Factory create(Provider<Context> provider, Provider<MyPlanViewAssemble> provider2, Provider<StickyEventBus> provider3) {
        return new MyPlanCalenderViewModel_Factory(provider, provider2, provider3);
    }

    public static MyPlanCalenderViewModel newMyPlanCalenderViewModel(Context context, MyPlanViewAssemble myPlanViewAssemble, StickyEventBus stickyEventBus) {
        return new MyPlanCalenderViewModel(context, myPlanViewAssemble, stickyEventBus);
    }

    public static MyPlanCalenderViewModel provideInstance(Provider<Context> provider, Provider<MyPlanViewAssemble> provider2, Provider<StickyEventBus> provider3) {
        return new MyPlanCalenderViewModel(provider.get(), provider2.get(), provider3.get());
    }

    @Override // javax.inject.Provider
    public MyPlanCalenderViewModel get() {
        return provideInstance(this.contextProvider, this.myPlanViewAssembleProvider, this.busProvider);
    }
}
