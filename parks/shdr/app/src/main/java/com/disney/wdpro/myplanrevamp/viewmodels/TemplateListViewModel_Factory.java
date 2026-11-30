package com.disney.wdpro.myplanrevamp.viewmodels;

import android.content.Context;
import com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssemble;
import com.squareup.otto.StickyEventBus;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class TemplateListViewModel_Factory implements Factory {
    private final Provider<Context> contextProvider;
    private final Provider<StickyEventBus> eventBusProvider;
    private final Provider<MyPlanViewAssemble> myPlanViewAssembleProvider;

    public TemplateListViewModel_Factory(Provider<Context> provider, Provider<StickyEventBus> provider2, Provider<MyPlanViewAssemble> provider3) {
        this.contextProvider = provider;
        this.eventBusProvider = provider2;
        this.myPlanViewAssembleProvider = provider3;
    }

    public static TemplateListViewModel_Factory create(Provider<Context> provider, Provider<StickyEventBus> provider2, Provider<MyPlanViewAssemble> provider3) {
        return new TemplateListViewModel_Factory(provider, provider2, provider3);
    }

    public static TemplateListViewModel newTemplateListViewModel(Context context, StickyEventBus stickyEventBus, MyPlanViewAssemble myPlanViewAssemble) {
        return new TemplateListViewModel(context, stickyEventBus, myPlanViewAssemble);
    }

    public static TemplateListViewModel provideInstance(Provider<Context> provider, Provider<StickyEventBus> provider2, Provider<MyPlanViewAssemble> provider3) {
        return new TemplateListViewModel(provider.get(), provider2.get(), provider3.get());
    }

    @Override // javax.inject.Provider
    public TemplateListViewModel get() {
        return provideInstance(this.contextProvider, this.eventBusProvider, this.myPlanViewAssembleProvider);
    }
}
