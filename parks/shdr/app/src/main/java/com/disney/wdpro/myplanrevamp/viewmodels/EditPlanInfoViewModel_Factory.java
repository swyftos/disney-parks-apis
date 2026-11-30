package com.disney.wdpro.myplanrevamp.viewmodels;

import android.content.Context;
import com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssemble;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class EditPlanInfoViewModel_Factory implements Factory {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<Context> contextProvider;
    private final Provider<StickyEventBus> eventBusProvider;
    private final Provider<MyPlanViewAssemble> myPlanViewAssembleProvider;
    private final Provider<MyPlanSharedViewModel> sharedViewModelProvider;

    public EditPlanInfoViewModel_Factory(Provider<Context> provider, Provider<ACPUtils> provider2, Provider<StickyEventBus> provider3, Provider<MyPlanViewAssemble> provider4, Provider<MyPlanSharedViewModel> provider5) {
        this.contextProvider = provider;
        this.acpUtilsProvider = provider2;
        this.eventBusProvider = provider3;
        this.myPlanViewAssembleProvider = provider4;
        this.sharedViewModelProvider = provider5;
    }

    public static EditPlanInfoViewModel_Factory create(Provider<Context> provider, Provider<ACPUtils> provider2, Provider<StickyEventBus> provider3, Provider<MyPlanViewAssemble> provider4, Provider<MyPlanSharedViewModel> provider5) {
        return new EditPlanInfoViewModel_Factory(provider, provider2, provider3, provider4, provider5);
    }

    public static EditPlanInfoViewModel newEditPlanInfoViewModel(Context context, ACPUtils aCPUtils, StickyEventBus stickyEventBus, MyPlanViewAssemble myPlanViewAssemble, MyPlanSharedViewModel myPlanSharedViewModel) {
        return new EditPlanInfoViewModel(context, aCPUtils, stickyEventBus, myPlanViewAssemble, myPlanSharedViewModel);
    }

    public static EditPlanInfoViewModel provideInstance(Provider<Context> provider, Provider<ACPUtils> provider2, Provider<StickyEventBus> provider3, Provider<MyPlanViewAssemble> provider4, Provider<MyPlanSharedViewModel> provider5) {
        return new EditPlanInfoViewModel(provider.get(), provider2.get(), provider3.get(), provider4.get(), provider5.get());
    }

    @Override // javax.inject.Provider
    public EditPlanInfoViewModel get() {
        return provideInstance(this.contextProvider, this.acpUtilsProvider, this.eventBusProvider, this.myPlanViewAssembleProvider, this.sharedViewModelProvider);
    }
}
