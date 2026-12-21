package com.disney.cruise.disneycruise.viewmodels;

import android.app.Application;
import androidx.lifecycle.ViewModelProvider;
import com.disney.cruise.disneycruise.analytics.FinderAnalytics;
import com.disney.cruise.disneycruise.feature.futurecruise.VacationPlanningDeskRepository;
import com.disney.cruise.disneycruise.manager.FinderDetailsActivityOverviewDataProvider;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.content.domain.DashboardUseCasesImpl;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class VacationPlanningDeskViewModelFactory implements ViewModelProvider.Factory {
    private final Application application;
    private final DashboardUseCasesImpl dashboardUseCases;
    private final FinderAnalytics finderAnalytics;
    private final GuestData guestData;
    private final FinderDetailsActivityOverviewDataProvider provider;
    private final RefreshSchedulerLiveData refreshSchedulerLiveData;
    private final RemoteConfig remoteConfig;
    private final VacationPlanningDeskRepository repository;
    private final ShipConnectivityLiveData shipConnectivityLiveData;

    public VacationPlanningDeskViewModelFactory(Application application, FinderAnalytics finderAnalytics, DashboardUseCasesImpl dashboardUseCases, VacationPlanningDeskRepository repository, FinderDetailsActivityOverviewDataProvider provider, GuestData guestData, ShipConnectivityLiveData shipConnectivityLiveData, RefreshSchedulerLiveData refreshSchedulerLiveData, RemoteConfig remoteConfig) {
        this.application = application;
        this.finderAnalytics = finderAnalytics;
        this.dashboardUseCases = dashboardUseCases;
        this.repository = repository;
        this.provider = provider;
        this.guestData = guestData;
        this.shipConnectivityLiveData = shipConnectivityLiveData;
        this.refreshSchedulerLiveData = refreshSchedulerLiveData;
        this.remoteConfig = remoteConfig;
    }

    public VacationPlanningDeskViewModel create(Class modelClass) {
        return new VacationPlanningDeskViewModel(this.application, this.finderAnalytics, this.dashboardUseCases, this.repository, this.provider, this.guestData, this.shipConnectivityLiveData, this.refreshSchedulerLiveData, this.remoteConfig);
    }
}
