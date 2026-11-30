package com.disney.wdpro.myplanrevamp.viewmodels;

import android.content.Context;
import com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssemble;
import com.squareup.otto.StickyEventBus;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class TemplateDetailViewModel_Factory implements Factory {
    private final Provider<Context> contextProvider;
    private final Provider<StickyEventBus> eventBusProvider;
    private final Provider<MyPlanViewAssemble> myPlanViewAssembleProvider;

    public TemplateDetailViewModel_Factory(Provider<Context> provider, Provider<StickyEventBus> provider2, Provider<MyPlanViewAssemble> provider3) {
        this.contextProvider = provider;
        this.eventBusProvider = provider2;
        this.myPlanViewAssembleProvider = provider3;
    }

    public static TemplateDetailViewModel_Factory create(Provider<Context> provider, Provider<StickyEventBus> provider2, Provider<MyPlanViewAssemble> provider3) {
        return new TemplateDetailViewModel_Factory(provider, provider2, provider3);
    }

    public static TemplateDetailViewModel newTemplateDetailViewModel(Context context, StickyEventBus stickyEventBus, MyPlanViewAssemble myPlanViewAssemble) {
        return new TemplateDetailViewModel(context, stickyEventBus, myPlanViewAssemble);
    }

    public static TemplateDetailViewModel provideInstance(Provider<Context> provider, Provider<StickyEventBus> provider2, Provider<MyPlanViewAssemble> provider3) {
        return new TemplateDetailViewModel(provider.get(), provider2.get(), provider3.get());
    }

    @Override // javax.inject.Provider
    public TemplateDetailViewModel get() {
        return provideInstance(this.contextProvider, this.eventBusProvider, this.myPlanViewAssembleProvider);
    }
}
