package com.disney.wdpro.myplanrevamp.viewmodels;

import android.content.Context;
import com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssemble;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class HistoryPlanDetailViewModel_Factory implements Factory {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<Context> contextProvider;
    private final Provider<StickyEventBus> eventBusProvider;
    private final Provider<MyPlanViewAssemble> myPlanViewAssembleProvider;

    public HistoryPlanDetailViewModel_Factory(Provider<Context> provider, Provider<ACPUtils> provider2, Provider<StickyEventBus> provider3, Provider<MyPlanViewAssemble> provider4) {
        this.contextProvider = provider;
        this.acpUtilsProvider = provider2;
        this.eventBusProvider = provider3;
        this.myPlanViewAssembleProvider = provider4;
    }

    public static HistoryPlanDetailViewModel_Factory create(Provider<Context> provider, Provider<ACPUtils> provider2, Provider<StickyEventBus> provider3, Provider<MyPlanViewAssemble> provider4) {
        return new HistoryPlanDetailViewModel_Factory(provider, provider2, provider3, provider4);
    }

    public static HistoryPlanDetailViewModel newHistoryPlanDetailViewModel(Context context, ACPUtils aCPUtils, StickyEventBus stickyEventBus, MyPlanViewAssemble myPlanViewAssemble) {
        return new HistoryPlanDetailViewModel(context, aCPUtils, stickyEventBus, myPlanViewAssemble);
    }

    public static HistoryPlanDetailViewModel provideInstance(Provider<Context> provider, Provider<ACPUtils> provider2, Provider<StickyEventBus> provider3, Provider<MyPlanViewAssemble> provider4) {
        return new HistoryPlanDetailViewModel(provider.get(), provider2.get(), provider3.get(), provider4.get());
    }

    @Override // javax.inject.Provider
    public HistoryPlanDetailViewModel get() {
        return provideInstance(this.contextProvider, this.acpUtilsProvider, this.eventBusProvider, this.myPlanViewAssembleProvider);
    }
}
