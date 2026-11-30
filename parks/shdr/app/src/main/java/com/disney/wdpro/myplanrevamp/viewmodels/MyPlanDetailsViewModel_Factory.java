package com.disney.wdpro.myplanrevamp.viewmodels;

import android.content.Context;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssemble;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingHelper;
import com.squareup.otto.StickyEventBus;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyPlanDetailsViewModel_Factory implements Factory {
    private final Provider<Context> contextProvider;
    private final Provider<StickyEventBus> eventBusProvider;
    private final Provider<FacilityDAO> facilityDAOProvider;
    private final Provider<FacilityUIManager> facilityUIManagerProvider;
    private final Provider<MyPlanTrackingHelper> myPlanTrackingHelperProvider;
    private final Provider<MyPlanViewAssemble> myPlanViewAssembleProvider;
    private final Provider<MyPlanSharedViewModel> sharedViewModelProvider;

    public MyPlanDetailsViewModel_Factory(Provider<Context> provider, Provider<StickyEventBus> provider2, Provider<FacilityDAO> provider3, Provider<FacilityUIManager> provider4, Provider<MyPlanViewAssemble> provider5, Provider<MyPlanSharedViewModel> provider6, Provider<MyPlanTrackingHelper> provider7) {
        this.contextProvider = provider;
        this.eventBusProvider = provider2;
        this.facilityDAOProvider = provider3;
        this.facilityUIManagerProvider = provider4;
        this.myPlanViewAssembleProvider = provider5;
        this.sharedViewModelProvider = provider6;
        this.myPlanTrackingHelperProvider = provider7;
    }

    public static MyPlanDetailsViewModel_Factory create(Provider<Context> provider, Provider<StickyEventBus> provider2, Provider<FacilityDAO> provider3, Provider<FacilityUIManager> provider4, Provider<MyPlanViewAssemble> provider5, Provider<MyPlanSharedViewModel> provider6, Provider<MyPlanTrackingHelper> provider7) {
        return new MyPlanDetailsViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static MyPlanDetailsViewModel newMyPlanDetailsViewModel(Context context, StickyEventBus stickyEventBus, FacilityDAO facilityDAO, FacilityUIManager facilityUIManager, MyPlanViewAssemble myPlanViewAssemble, MyPlanSharedViewModel myPlanSharedViewModel, MyPlanTrackingHelper myPlanTrackingHelper) {
        return new MyPlanDetailsViewModel(context, stickyEventBus, facilityDAO, facilityUIManager, myPlanViewAssemble, myPlanSharedViewModel, myPlanTrackingHelper);
    }

    public static MyPlanDetailsViewModel provideInstance(Provider<Context> provider, Provider<StickyEventBus> provider2, Provider<FacilityDAO> provider3, Provider<FacilityUIManager> provider4, Provider<MyPlanViewAssemble> provider5, Provider<MyPlanSharedViewModel> provider6, Provider<MyPlanTrackingHelper> provider7) {
        return new MyPlanDetailsViewModel(provider.get(), provider2.get(), provider3.get(), provider4.get(), provider5.get(), provider6.get(), provider7.get());
    }

    @Override // javax.inject.Provider
    public MyPlanDetailsViewModel get() {
        return provideInstance(this.contextProvider, this.eventBusProvider, this.facilityDAOProvider, this.facilityUIManagerProvider, this.myPlanViewAssembleProvider, this.sharedViewModelProvider, this.myPlanTrackingHelperProvider);
    }
}
