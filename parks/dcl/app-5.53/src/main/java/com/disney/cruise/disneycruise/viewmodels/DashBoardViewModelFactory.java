package com.disney.cruise.disneycruise.viewmodels;

import androidx.lifecycle.ViewModelProvider;
import com.disney.cruise.disneycruise.analytics.DashboardAnalytics;
import com.disney.cruise.disneycruise.feature.dmuster.MusterDrillDashboardNewRelicHandler;
import com.disney.cruise.disneycruise.manager.DisneyUnchartedAdventureDataProvider;
import com.disney.cruise.disneycruise.manager.MagicBandPlusCardDataProvider;
import com.disney.cruise.disneycruise.manager.MusterDrillCardDataProvider;
import com.disney.cruise.disneycruise.manager.MusterDrillDataProvider;
import com.disney.cruise.disneycruise.onboard.authentication.repository.HomeRepository;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.eservices.analytics.EservicesMetricsAnalytics;
import com.go.disney.disneycruise.onboard.eservices.data.RoomServiceRepository;
import com.go.disney.disneycruise.onboard.feature.dashboard.data.DashboardRepository;
import com.go.disney.disneycruise.onboard.feature.dashboard.data.MusterDrillContentDataManager;
import com.go.disney.disneycruise.onboard.settings.MusterDrillSettings;
import com.go.disney.disneycruise.onboard.util.DateChangedLiveData;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class DashBoardViewModelFactory implements ViewModelProvider.Factory {
    private final DashboardAnalytics dashboardAnalytics;
    private final DashboardRepository dashboardRepository;
    private final DateChangedLiveData dateChangedLiveData;
    private final DisneyUnchartedAdventureDataProvider disneyUnchartedAdventureDataProvider;
    private final EservicesMetricsAnalytics eservicesMetricsAnalytics;
    private final GuestData guestData;
    private final HomeRepository homeRepository;
    private final MagicBandPlusCardDataProvider magicBandPlusCardDataProvider;
    private final MusterDrillCardDataProvider musterDrillCardDataProvider;
    private final MusterDrillContentDataManager musterDrillContentDataManager;
    private final MusterDrillDashboardNewRelicHandler musterDrillDashboardNewRelicHandler;
    private final MusterDrillDataProvider musterDrillDataProvider;
    private final MusterDrillSettings musterDrillSettings;
    private final RefreshSchedulerLiveData refreshSchedulerLiveData;
    private final RoomServiceRepository roomServiceRepository;

    public DashBoardViewModelFactory(RoomServiceRepository roomServiceRepository, DashboardRepository dashboardRepository, EservicesMetricsAnalytics eservicesMetricsAnalytics, DashboardAnalytics dashboardAnalytics, DateChangedLiveData dateChangedLiveData, RefreshSchedulerLiveData refreshSchedulerLiveData, MusterDrillContentDataManager musterDrillContentDataManager, MusterDrillDataProvider musterDrillDataProvider, MusterDrillCardDataProvider musterDrillCardDataProvider, MusterDrillSettings musterDrillSettings, MusterDrillDashboardNewRelicHandler musterDrillDashboardNewRelicHandler, GuestData guestData, HomeRepository homeRepository, DisneyUnchartedAdventureDataProvider disneyUnchartedAdventureDataProvider, MagicBandPlusCardDataProvider magicBandPlusCardDataProvider) {
        this.roomServiceRepository = roomServiceRepository;
        this.dashboardRepository = dashboardRepository;
        this.eservicesMetricsAnalytics = eservicesMetricsAnalytics;
        this.dashboardAnalytics = dashboardAnalytics;
        this.dateChangedLiveData = dateChangedLiveData;
        this.refreshSchedulerLiveData = refreshSchedulerLiveData;
        this.musterDrillContentDataManager = musterDrillContentDataManager;
        this.musterDrillDataProvider = musterDrillDataProvider;
        this.musterDrillCardDataProvider = musterDrillCardDataProvider;
        this.musterDrillSettings = musterDrillSettings;
        this.musterDrillDashboardNewRelicHandler = musterDrillDashboardNewRelicHandler;
        this.guestData = guestData;
        this.homeRepository = homeRepository;
        this.disneyUnchartedAdventureDataProvider = disneyUnchartedAdventureDataProvider;
        this.magicBandPlusCardDataProvider = magicBandPlusCardDataProvider;
    }

    public DashboardViewModel create(Class modelClass) {
        return new DashboardViewModel(this.roomServiceRepository, this.dashboardRepository, this.eservicesMetricsAnalytics, this.dashboardAnalytics, this.dateChangedLiveData, this.refreshSchedulerLiveData, this.musterDrillContentDataManager, this.musterDrillDataProvider, this.musterDrillCardDataProvider, this.musterDrillSettings, this.musterDrillDashboardNewRelicHandler, this.guestData, this.homeRepository, this.disneyUnchartedAdventureDataProvider, this.magicBandPlusCardDataProvider);
    }
}
