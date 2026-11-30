package com.disney.wdpro.myplanrevamp.viewmodels;

import android.content.Context;
import com.disney.wdpro.facility.dao.ScheduleDAO;
import com.disney.wdpro.facilityui.manager.FacilitySearchManager;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingHelper;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyPlanSearchViewModel_Factory implements Factory {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<Context> contextProvider;
    private final Provider<StickyEventBus> eventBusProvider;
    private final Provider<FacilitySearchManager> facilitySearchManagerProvider;
    private final Provider<FacilityUIManager> facilityUIManagerProvider;
    private final Provider<MyPlanTrackingHelper> myPlanTrackingHelperProvider;
    private final Provider<ScheduleDAO> scheduleDAOProvider;
    private final Provider<MyPlanSharedViewModel> sharedViewModelProvider;

    public MyPlanSearchViewModel_Factory(Provider<Context> provider, Provider<ACPUtils> provider2, Provider<FacilityUIManager> provider3, Provider<FacilitySearchManager> provider4, Provider<StickyEventBus> provider5, Provider<ScheduleDAO> provider6, Provider<MyPlanSharedViewModel> provider7, Provider<MyPlanTrackingHelper> provider8) {
        this.contextProvider = provider;
        this.acpUtilsProvider = provider2;
        this.facilityUIManagerProvider = provider3;
        this.facilitySearchManagerProvider = provider4;
        this.eventBusProvider = provider5;
        this.scheduleDAOProvider = provider6;
        this.sharedViewModelProvider = provider7;
        this.myPlanTrackingHelperProvider = provider8;
    }

    public static MyPlanSearchViewModel_Factory create(Provider<Context> provider, Provider<ACPUtils> provider2, Provider<FacilityUIManager> provider3, Provider<FacilitySearchManager> provider4, Provider<StickyEventBus> provider5, Provider<ScheduleDAO> provider6, Provider<MyPlanSharedViewModel> provider7, Provider<MyPlanTrackingHelper> provider8) {
        return new MyPlanSearchViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
    }

    public static MyPlanSearchViewModel newMyPlanSearchViewModel(Context context, ACPUtils aCPUtils, FacilityUIManager facilityUIManager, FacilitySearchManager facilitySearchManager, StickyEventBus stickyEventBus, ScheduleDAO scheduleDAO, MyPlanSharedViewModel myPlanSharedViewModel, MyPlanTrackingHelper myPlanTrackingHelper) {
        return new MyPlanSearchViewModel(context, aCPUtils, facilityUIManager, facilitySearchManager, stickyEventBus, scheduleDAO, myPlanSharedViewModel, myPlanTrackingHelper);
    }

    public static MyPlanSearchViewModel provideInstance(Provider<Context> provider, Provider<ACPUtils> provider2, Provider<FacilityUIManager> provider3, Provider<FacilitySearchManager> provider4, Provider<StickyEventBus> provider5, Provider<ScheduleDAO> provider6, Provider<MyPlanSharedViewModel> provider7, Provider<MyPlanTrackingHelper> provider8) {
        return new MyPlanSearchViewModel(provider.get(), provider2.get(), provider3.get(), provider4.get(), provider5.get(), provider6.get(), provider7.get(), provider8.get());
    }

    @Override // javax.inject.Provider
    public MyPlanSearchViewModel get() {
        return provideInstance(this.contextProvider, this.acpUtilsProvider, this.facilityUIManagerProvider, this.facilitySearchManagerProvider, this.eventBusProvider, this.scheduleDAOProvider, this.sharedViewModelProvider, this.myPlanTrackingHelperProvider);
    }
}
