package com.disney.wdpro.myplanrevamp.viewmodels;

import android.content.Context;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssemble;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingHelper;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyPlanMapListViewModel_Factory implements Factory {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<Context> contextProvider;
    private final Provider<StickyEventBus> eventBusProvider;
    private final Provider<FacilityUIManager> facilityUIManagerProvider;
    private final Provider<MyPlanSharedViewModel> myPlanSharedViewModelProvider;
    private final Provider<MyPlanTrackingHelper> myPlanTrackingHelperProvider;
    private final Provider<MyPlanViewAssemble> myPlanViewAssembleProvider;

    public MyPlanMapListViewModel_Factory(Provider<Context> provider, Provider<StickyEventBus> provider2, Provider<FacilityUIManager> provider3, Provider<MyPlanViewAssemble> provider4, Provider<MyPlanSharedViewModel> provider5, Provider<ACPUtils> provider6, Provider<MyPlanTrackingHelper> provider7) {
        this.contextProvider = provider;
        this.eventBusProvider = provider2;
        this.facilityUIManagerProvider = provider3;
        this.myPlanViewAssembleProvider = provider4;
        this.myPlanSharedViewModelProvider = provider5;
        this.acpUtilsProvider = provider6;
        this.myPlanTrackingHelperProvider = provider7;
    }

    public static MyPlanMapListViewModel_Factory create(Provider<Context> provider, Provider<StickyEventBus> provider2, Provider<FacilityUIManager> provider3, Provider<MyPlanViewAssemble> provider4, Provider<MyPlanSharedViewModel> provider5, Provider<ACPUtils> provider6, Provider<MyPlanTrackingHelper> provider7) {
        return new MyPlanMapListViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static MyPlanMapListViewModel newMyPlanMapListViewModel(Context context, StickyEventBus stickyEventBus, FacilityUIManager facilityUIManager, MyPlanViewAssemble myPlanViewAssemble, MyPlanSharedViewModel myPlanSharedViewModel, ACPUtils aCPUtils, MyPlanTrackingHelper myPlanTrackingHelper) {
        return new MyPlanMapListViewModel(context, stickyEventBus, facilityUIManager, myPlanViewAssemble, myPlanSharedViewModel, aCPUtils, myPlanTrackingHelper);
    }

    public static MyPlanMapListViewModel provideInstance(Provider<Context> provider, Provider<StickyEventBus> provider2, Provider<FacilityUIManager> provider3, Provider<MyPlanViewAssemble> provider4, Provider<MyPlanSharedViewModel> provider5, Provider<ACPUtils> provider6, Provider<MyPlanTrackingHelper> provider7) {
        return new MyPlanMapListViewModel(provider.get(), provider2.get(), provider3.get(), provider4.get(), provider5.get(), provider6.get(), provider7.get());
    }

    @Override // javax.inject.Provider
    public MyPlanMapListViewModel get() {
        return provideInstance(this.contextProvider, this.eventBusProvider, this.facilityUIManagerProvider, this.myPlanViewAssembleProvider, this.myPlanSharedViewModelProvider, this.acpUtilsProvider, this.myPlanTrackingHelperProvider);
    }
}
