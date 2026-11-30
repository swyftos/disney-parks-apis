package com.disney.wdpro.myplanrevamp.viewmodels;

import android.content.Context;
import com.disney.wdpro.facility.dao.ScheduleDAO;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.manager.FavoriteManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssemble;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingHelper;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class AddMyPlanListViewModel_Factory implements Factory {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<Context> contextProvider;
    private final Provider<StickyEventBus> eventBusProvider;
    private final Provider<FacilityUIManager> facilityUIManagerProvider;
    private final Provider<FavoriteManager> favoriteManagerProvider;
    private final Provider<MyPlanTrackingHelper> myPlanTrackingHelperProvider;
    private final Provider<MyPlanViewAssemble> myPlanViewAssembleProvider;
    private final Provider<ScheduleDAO> scheduleDAOProvider;
    private final Provider<MyPlanSharedViewModel> sharedViewModelProvider;

    public AddMyPlanListViewModel_Factory(Provider<Context> provider, Provider<MyPlanViewAssemble> provider2, Provider<StickyEventBus> provider3, Provider<FacilityUIManager> provider4, Provider<FavoriteManager> provider5, Provider<AuthenticationManager> provider6, Provider<ACPUtils> provider7, Provider<ScheduleDAO> provider8, Provider<MyPlanSharedViewModel> provider9, Provider<MyPlanTrackingHelper> provider10) {
        this.contextProvider = provider;
        this.myPlanViewAssembleProvider = provider2;
        this.eventBusProvider = provider3;
        this.facilityUIManagerProvider = provider4;
        this.favoriteManagerProvider = provider5;
        this.authenticationManagerProvider = provider6;
        this.acpUtilsProvider = provider7;
        this.scheduleDAOProvider = provider8;
        this.sharedViewModelProvider = provider9;
        this.myPlanTrackingHelperProvider = provider10;
    }

    public static AddMyPlanListViewModel_Factory create(Provider<Context> provider, Provider<MyPlanViewAssemble> provider2, Provider<StickyEventBus> provider3, Provider<FacilityUIManager> provider4, Provider<FavoriteManager> provider5, Provider<AuthenticationManager> provider6, Provider<ACPUtils> provider7, Provider<ScheduleDAO> provider8, Provider<MyPlanSharedViewModel> provider9, Provider<MyPlanTrackingHelper> provider10) {
        return new AddMyPlanListViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10);
    }

    public static AddMyPlanListViewModel newAddMyPlanListViewModel(Context context, MyPlanViewAssemble myPlanViewAssemble, StickyEventBus stickyEventBus, FacilityUIManager facilityUIManager, FavoriteManager favoriteManager, AuthenticationManager authenticationManager, ACPUtils aCPUtils, ScheduleDAO scheduleDAO, MyPlanSharedViewModel myPlanSharedViewModel, MyPlanTrackingHelper myPlanTrackingHelper) {
        return new AddMyPlanListViewModel(context, myPlanViewAssemble, stickyEventBus, facilityUIManager, favoriteManager, authenticationManager, aCPUtils, scheduleDAO, myPlanSharedViewModel, myPlanTrackingHelper);
    }

    public static AddMyPlanListViewModel provideInstance(Provider<Context> provider, Provider<MyPlanViewAssemble> provider2, Provider<StickyEventBus> provider3, Provider<FacilityUIManager> provider4, Provider<FavoriteManager> provider5, Provider<AuthenticationManager> provider6, Provider<ACPUtils> provider7, Provider<ScheduleDAO> provider8, Provider<MyPlanSharedViewModel> provider9, Provider<MyPlanTrackingHelper> provider10) {
        return new AddMyPlanListViewModel(provider.get(), provider2.get(), provider3.get(), provider4.get(), provider5.get(), provider6.get(), provider7.get(), provider8.get(), provider9.get(), provider10.get());
    }

    @Override // javax.inject.Provider
    public AddMyPlanListViewModel get() {
        return provideInstance(this.contextProvider, this.myPlanViewAssembleProvider, this.eventBusProvider, this.facilityUIManagerProvider, this.favoriteManagerProvider, this.authenticationManagerProvider, this.acpUtilsProvider, this.scheduleDAOProvider, this.sharedViewModelProvider, this.myPlanTrackingHelperProvider);
    }
}
