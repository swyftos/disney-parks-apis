package com.disney.cruise.disneycruise.viewmodels;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import com.disney.cruise.disneycruise.analytics.DashboardAnalytics;
import com.disney.cruise.disneycruise.db.DCLDatabase;
import com.disney.cruise.disneycruise.db.DCLDatabaseManager;
import com.disney.cruise.disneycruise.db.entities.MusterDrill;
import com.disney.cruise.disneycruise.feature.dmuster.MusterDrillDashboardNewRelicHandler;
import com.disney.cruise.disneycruise.manager.DisneyUnchartedAdventureDataProvider;
import com.disney.cruise.disneycruise.manager.MagicBandPlusCardDataProvider;
import com.disney.cruise.disneycruise.manager.MusterDrillCardDataProvider;
import com.disney.cruise.disneycruise.manager.MusterDrillDataProvider;
import com.disney.cruise.disneycruise.manager.RefreshManager;
import com.disney.cruise.disneycruise.model.Plan;
import com.disney.cruise.disneycruise.onboard.authentication.repository.HomeRepository;
import com.disney.cruise.disneycruise.restclient.DatabaseCallback;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.disney.wdpro.dlog.DLog;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.common.adapter.BiteSizeRoundedCardRM;
import com.go.disney.disneycruise.common.adapter.RoundedCardWithCTARM;
import com.go.disney.disneycruise.common.model.sdui.templates.Template38;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.vo.SpotlightItem;
import com.go.disney.disneycruise.onboard.eservices.analytics.EservicesMetricsAnalytics;
import com.go.disney.disneycruise.onboard.eservices.data.RoomServiceRepository;
import com.go.disney.disneycruise.onboard.feature.dashboard.data.DashboardRepository;
import com.go.disney.disneycruise.onboard.feature.dashboard.data.MusterDrillContentDataManager;
import com.go.disney.disneycruise.onboard.feature.dashboard.ui.vo.CruiseInfoSectionCtaLabels;
import com.go.disney.disneycruise.onboard.settings.MusterDrillSettings;
import com.go.disney.disneycruise.onboard.util.DateChangedLiveData;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.sdui.model.GenericSectionsMapper;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;
import com.go.disney.disneycruise.util.VersionUtil;
import com.google.common.base.Strings;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class DashboardViewModel extends ViewModel {
    private DashboardRepository cruiseInfoRepository;
    private MediatorLiveData<CruiseInfoSectionCtaLabels> cruiseInfoSectionCtaLabelsLiveData;
    private DashboardAnalytics dashboardAnalytics;
    private DisneyUnchartedAdventureDataProvider disneyUnchartedAdventureDataProvider;
    private EservicesMetricsAnalytics eservicesMetricsAnalytics;
    private GuestData guestData;
    private HomeRepository homeRepository;
    private boolean isMyPlansViewActionTracked;
    private MagicBandPlusCardDataProvider magicBandPlusCardDataProvider;
    private MusterDrillCardDataProvider musterDrillCardDataProvider;
    private MusterDrillContentDataManager musterDrillContentDataManager;
    private MusterDrillDashboardNewRelicHandler musterDrillDashboardNewRelicHandler;
    private MusterDrillDataProvider musterDrillDataProvider;
    private MusterDrillSettings musterDrillSettings;
    private List<SpotlightItem> oldSpotlightItems;
    private RoomServiceRepository roomServiceRepository;
    private MediatorLiveData<List<SpotlightItem>> spotlightItemList;
    private LiveData<List<SpotlightItem>> spotlightItemListRepoResult;
    private MediatorLiveData<RecyclerViewType> musterDrillCardLiveData = new MediatorLiveData<>();
    private MediatorLiveData<RoundedCardWithCTARM> disneyUnchartedAdventureCardLiveData = new MediatorLiveData<>();
    private MediatorLiveData<BiteSizeRoundedCardRM> magicBandCardLiveData = new MediatorLiveData<>();

    public DashboardViewModel(RoomServiceRepository roomServiceRepository, DashboardRepository dashboardRepository, EservicesMetricsAnalytics eservicesMetricsAnalytics, DashboardAnalytics dashboardAnalytics, DateChangedLiveData dateChangedLiveData, RefreshSchedulerLiveData refreshSchedulerLiveData, MusterDrillContentDataManager musterDrillContentDataManager, MusterDrillDataProvider musterDrillDataProvider, MusterDrillCardDataProvider musterDrillCardDataProvider, MusterDrillSettings musterDrillSettings, MusterDrillDashboardNewRelicHandler musterDrillDashboardNewRelicHandler, GuestData guestData, HomeRepository homeRepository, DisneyUnchartedAdventureDataProvider disneyUnchartedAdventureDataProvider, MagicBandPlusCardDataProvider magicBandPlusCardDataProvider) {
        this.eservicesMetricsAnalytics = eservicesMetricsAnalytics;
        this.dashboardAnalytics = dashboardAnalytics;
        this.roomServiceRepository = roomServiceRepository;
        this.cruiseInfoRepository = dashboardRepository;
        this.musterDrillContentDataManager = musterDrillContentDataManager;
        this.musterDrillDataProvider = musterDrillDataProvider;
        this.musterDrillCardDataProvider = musterDrillCardDataProvider;
        this.musterDrillSettings = musterDrillSettings;
        this.musterDrillDashboardNewRelicHandler = musterDrillDashboardNewRelicHandler;
        this.guestData = guestData;
        this.homeRepository = homeRepository;
        this.disneyUnchartedAdventureDataProvider = disneyUnchartedAdventureDataProvider;
        this.magicBandPlusCardDataProvider = magicBandPlusCardDataProvider;
        MediatorLiveData<List<SpotlightItem>> mediatorLiveData = new MediatorLiveData<>();
        this.spotlightItemList = mediatorLiveData;
        mediatorLiveData.addSource(refreshSchedulerLiveData, new Observer() { // from class: com.disney.cruise.disneycruise.viewmodels.DashboardViewModel$$ExternalSyntheticLambda0
            public final void onChanged(Object obj) {
                this.f$0.lambda$new$0((Boolean) obj);
            }
        });
        this.spotlightItemList.addSource(dateChangedLiveData, new Observer() { // from class: com.disney.cruise.disneycruise.viewmodels.DashboardViewModel$$ExternalSyntheticLambda2
            public final void onChanged(Object obj) {
                this.f$0.lambda$new$1((Boolean) obj);
            }
        });
        this.spotlightItemList.addSource(RefreshManager.getInstance().getContentRefreshLiveData(), new Observer() { // from class: com.disney.cruise.disneycruise.viewmodels.DashboardViewModel$$ExternalSyntheticLambda3
            public final void onChanged(Object obj) {
                this.f$0.lambda$new$2((Boolean) obj);
            }
        });
        MediatorLiveData<CruiseInfoSectionCtaLabels> mediatorLiveData2 = new MediatorLiveData<>();
        this.cruiseInfoSectionCtaLabelsLiveData = mediatorLiveData2;
        mediatorLiveData2.addSource(refreshSchedulerLiveData, new Observer() { // from class: com.disney.cruise.disneycruise.viewmodels.DashboardViewModel$$ExternalSyntheticLambda4
            public final void onChanged(Object obj) {
                this.f$0.lambda$new$3((Boolean) obj);
            }
        });
        this.cruiseInfoSectionCtaLabelsLiveData.addSource(RefreshManager.getInstance().getContentRefreshLiveData(), new Observer() { // from class: com.disney.cruise.disneycruise.viewmodels.DashboardViewModel$$ExternalSyntheticLambda5
            public final void onChanged(Object obj) {
                this.f$0.lambda$new$4((Boolean) obj);
            }
        });
        this.musterDrillCardLiveData.addSource(RefreshManager.getInstance().getMusterStationLiveData(), new Observer() { // from class: com.disney.cruise.disneycruise.viewmodels.DashboardViewModel$$ExternalSyntheticLambda6
            public final void onChanged(Object obj) {
                this.f$0.lambda$new$5((Boolean) obj);
            }
        });
        this.musterDrillCardLiveData.addSource(RefreshManager.getInstance().getContentRefreshLiveData(), new Observer() { // from class: com.disney.cruise.disneycruise.viewmodels.DashboardViewModel$$ExternalSyntheticLambda7
            public final void onChanged(Object obj) {
                this.f$0.lambda$new$6((Boolean) obj);
            }
        });
        this.musterDrillCardLiveData.addSource(homeRepository.getRefreshMusterDrillCard(), new Observer() { // from class: com.disney.cruise.disneycruise.viewmodels.DashboardViewModel$$ExternalSyntheticLambda8
            public final void onChanged(Object obj) {
                this.f$0.lambda$new$7((Boolean) obj);
            }
        });
        this.magicBandCardLiveData.addSource(homeRepository.getRefreshMagicBandCard(), new Observer() { // from class: com.disney.cruise.disneycruise.viewmodels.DashboardViewModel$$ExternalSyntheticLambda9
            public final void onChanged(Object obj) {
                this.f$0.lambda$new$8((Boolean) obj);
            }
        });
        this.disneyUnchartedAdventureCardLiveData.addSource(RefreshManager.getInstance().getContentRefreshLiveData(), new Observer() { // from class: com.disney.cruise.disneycruise.viewmodels.DashboardViewModel$$ExternalSyntheticLambda10
            public final void onChanged(Object obj) {
                this.f$0.lambda$new$9((Boolean) obj);
            }
        });
        this.disneyUnchartedAdventureCardLiveData.addSource(homeRepository.getRefreshDUACard(), new Observer() { // from class: com.disney.cruise.disneycruise.viewmodels.DashboardViewModel$$ExternalSyntheticLambda1
            public final void onChanged(Object obj) {
                this.f$0.lambda$new$10((Boolean) obj);
            }
        });
        refreshCruiseInfoSectionCtaLabels();
        refreshDisneyUnchartedAdventureCard();
        refreshMagicBandPlusCard();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(Boolean bool) {
        refreshSpotlight(OnBoardDateUtils.formatCurrentLocalDate(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(Boolean bool) {
        if (bool.booleanValue()) {
            refreshSpotlight(OnBoardDateUtils.formatCurrentLocalDate(), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$2(Boolean bool) {
        refreshSpotlight(OnBoardDateUtils.formatCurrentLocalDate(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$3(Boolean bool) {
        refreshCruiseInfoSectionCtaLabels();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$4(Boolean bool) {
        refreshCruiseInfoSectionCtaLabels();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$5(Boolean bool) {
        refreshMusterDrillCard();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$6(Boolean bool) {
        refreshMusterDrillCard();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$7(Boolean bool) {
        refreshMusterDrillCard();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$8(Boolean bool) {
        refreshMagicBandPlusCard();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$9(Boolean bool) {
        refreshDisneyUnchartedAdventureCard();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$10(Boolean bool) {
        refreshDisneyUnchartedAdventureCard();
    }

    public void refreshDisneyUnchartedAdventureCard() {
        this.disneyUnchartedAdventureDataProvider.executeTransaction(new DatabaseCallback<String>() { // from class: com.disney.cruise.disneycruise.viewmodels.DashboardViewModel.1
            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onSuccess(String data) {
                Template38 pageFromJson;
                RoundedCardWithCTARM roundedCardWithCTARM = null;
                if (!Strings.isNullOrEmpty(data) && (pageFromJson = GenericSectionsMapper.getPageFromJson(data)) != null) {
                    for (RoundedCardWithCTARM roundedCardWithCTARM2 : GenericSectionsMapper.mapTemplatesListIntoRmsList(pageFromJson.getSections())) {
                        if (roundedCardWithCTARM2 instanceof RoundedCardWithCTARM) {
                            roundedCardWithCTARM = roundedCardWithCTARM2;
                        }
                    }
                }
                DashboardViewModel.this.disneyUnchartedAdventureCardLiveData.setValue(roundedCardWithCTARM);
            }

            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onFailure(Exception e) {
                DashboardViewModel.this.disneyUnchartedAdventureCardLiveData.setValue((Object) null);
            }
        });
    }

    public void refreshMagicBandPlusCard() {
        this.magicBandPlusCardDataProvider.executeTransaction(new DatabaseCallback<String>() { // from class: com.disney.cruise.disneycruise.viewmodels.DashboardViewModel.2
            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onSuccess(String data) {
                Template38 pageFromJson;
                BiteSizeRoundedCardRM biteSizeRoundedCardRM = null;
                if (!Strings.isNullOrEmpty(data) && (pageFromJson = GenericSectionsMapper.getPageFromJson(data)) != null) {
                    for (BiteSizeRoundedCardRM biteSizeRoundedCardRM2 : GenericSectionsMapper.mapTemplatesListIntoRmsList(pageFromJson.getSections())) {
                        if (biteSizeRoundedCardRM2 instanceof BiteSizeRoundedCardRM) {
                            biteSizeRoundedCardRM = biteSizeRoundedCardRM2;
                        }
                    }
                }
                DashboardViewModel.this.magicBandCardLiveData.setValue(biteSizeRoundedCardRM);
            }

            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onFailure(Exception e) {
                DashboardViewModel.this.magicBandCardLiveData.setValue((Object) null);
            }
        });
    }

    public LiveData<BiteSizeRoundedCardRM> getMagicBandCard() {
        return this.magicBandCardLiveData;
    }

    public LiveData<RoundedCardWithCTARM> getDisneyUnchartedAdventureCard() {
        return this.disneyUnchartedAdventureCardLiveData;
    }

    public void refreshMusterDrillCard() {
        if (this.guestData.isAdult()) {
            if (this.musterDrillSettings.isMusterDrillLandingEnabled()) {
                this.musterDrillCardDataProvider.executeTransaction(new DatabaseCallback<String>() { // from class: com.disney.cruise.disneycruise.viewmodels.DashboardViewModel.3
                    @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
                    public void onSuccess(String data) {
                        RecyclerViewType recyclerViewTypeCreateMusterDrillRecyclerViewType = DashboardViewModel.this.createMusterDrillRecyclerViewType(data);
                        DashboardViewModel.this.musterDrillDashboardNewRelicHandler.trackMusterDrill(recyclerViewTypeCreateMusterDrillRecyclerViewType);
                        DashboardViewModel.this.musterDrillCardLiveData.setValue(recyclerViewTypeCreateMusterDrillRecyclerViewType);
                    }

                    @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
                    public void onFailure(Exception e) {
                        DLog.d("failed getting muster drill card content", new Object[0]);
                        DashboardViewModel.this.musterDrillCardLiveData.setValue((Object) null);
                    }
                });
            } else if (this.musterDrillSettings.isMusterDrillStationEnabled()) {
                this.musterDrillDataProvider.executeTransaction(new DatabaseCallback<MusterDrill>() { // from class: com.disney.cruise.disneycruise.viewmodels.DashboardViewModel.4
                    @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
                    public void onSuccess(MusterDrill data) {
                        DashboardViewModel.this.musterDrillCardLiveData.setValue(DashboardViewModel.this.buildMusterDrillContent(data));
                    }

                    @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
                    public void onFailure(Exception e) {
                        DLog.d("failed getting muster drill content", new Object[0]);
                        DashboardViewModel.this.musterDrillCardLiveData.setValue((Object) null);
                    }
                });
            }
        }
    }

    public RecyclerViewType buildMusterDrillContent(MusterDrill data) {
        if (data == null) {
            return null;
        }
        String stationCode = data.getStationCode();
        if (Strings.isNullOrEmpty(stationCode)) {
            return null;
        }
        return this.musterDrillContentDataManager.buildMusterDrillContent(stationCode);
    }

    public RecyclerViewType createMusterDrillRecyclerViewType(String data) {
        Template38 pageFromJson;
        if (Strings.isNullOrEmpty(data) || (pageFromJson = GenericSectionsMapper.getPageFromJson(data)) == null) {
            return null;
        }
        List listMapTemplatesListIntoRmsList = GenericSectionsMapper.mapTemplatesListIntoRmsList(pageFromJson.getSections());
        if (listMapTemplatesListIntoRmsList.isEmpty()) {
            return null;
        }
        return (RecyclerViewType) listMapTemplatesListIntoRmsList.get(0);
    }

    public LiveData<RecyclerViewType> getMusterDrillCard() {
        return this.musterDrillCardLiveData;
    }

    public boolean shouldShowMobileOrderingSection() {
        return this.roomServiceRepository.isCoveCafeServiceEnabled() && !TextUtils.isEmpty(this.roomServiceRepository.getCoveCafeMinVersion()) && VersionUtil.compareVersion("5.53.0", this.roomServiceRepository.getCoveCafeMinVersion()) <= 0 && this.roomServiceRepository.isAdult();
    }

    private void refreshSpotlight(String currentDate, final boolean forceRefresh) {
        DCLDatabase frontDB = DCLDatabaseManager.getInstance().getFrontDB();
        this.spotlightItemList.removeSource(this.spotlightItemListRepoResult);
        LiveData<List<SpotlightItem>> observableSpotlightItems = frontDB.voyageDaySpotlightDao().getObservableSpotlightItems(currentDate);
        this.spotlightItemListRepoResult = observableSpotlightItems;
        this.spotlightItemList.addSource(observableSpotlightItems, new Observer() { // from class: com.disney.cruise.disneycruise.viewmodels.DashboardViewModel$$ExternalSyntheticLambda11
            public final void onChanged(Object obj) {
                this.f$0.lambda$refreshSpotlight$11(forceRefresh, (List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setSpotlightItems, reason: merged with bridge method [inline-methods] */
    public void lambda$refreshSpotlight$11(List<SpotlightItem> spotlightItems, boolean forceRefresh) {
        if (!CollectionsUtils.equals(spotlightItems, this.oldSpotlightItems) || forceRefresh) {
            this.spotlightItemList.setValue(spotlightItems);
        }
        this.oldSpotlightItems = spotlightItems;
    }

    public MediatorLiveData<List<SpotlightItem>> getObservableSpotlightItemList() {
        return this.spotlightItemList;
    }

    private void refreshCruiseInfoSectionCtaLabels() {
        this.cruiseInfoSectionCtaLabelsLiveData.setValue(this.cruiseInfoRepository.getCruiseInfoSectionCtaLabels());
    }

    public LiveData<CruiseInfoSectionCtaLabels> getCruiseInfoSectionCtaLabelsLiveData() {
        return this.cruiseInfoSectionCtaLabelsLiveData;
    }

    public void trackCoveCafeCardTapEvents(String event) {
        this.eservicesMetricsAnalytics.trackCustomEnvent(event);
    }

    public void trackDashboardTapShipTimeAction() {
        this.dashboardAnalytics.trackDashboardTapShipTimeAction();
    }

    public void trackDashboardTapChatAction() {
        this.dashboardAnalytics.trackDashboardTapChatAction();
    }

    public void trackDashboardTapViewAllPurchasesAction() {
        this.dashboardAnalytics.trackDashboardTapViewAllPurchasesAction();
    }

    public void trackDashboardTapViewReceiptAction(String transactionTitleText) {
        this.dashboardAnalytics.trackDashboardTapViewReceiptAction(transactionTitleText);
    }

    public void trackDashboardViewPurchaseAvailableAction() {
        this.dashboardAnalytics.trackDashboardViewPurchaseAvailableAction();
    }

    public void trackDashboardTapViewAllMyPlans() {
        this.dashboardAnalytics.trackDashboardTapViewAllMyPlans();
    }

    public void trackDashboardTapSpotlightCardAction(SpotlightItem spotlightItem, int position) {
        this.dashboardAnalytics.trackDashboardTapSpotlightCardAction(spotlightItem, position);
    }

    public void trackDashboardViewSpotlightCardAction(SpotlightItem spotlightItem, int position) {
        this.dashboardAnalytics.trackDashboardViewSpotlightCardAction(spotlightItem, position);
    }

    public void trackDashboardTapMyItinerary() {
        this.dashboardAnalytics.trackDashboardTapMyItinerary();
    }

    public void trackDashboardTapDebarkationInformation() {
        this.dashboardAnalytics.trackDashboardTapDebarkationInformation();
    }

    public void trackDashboardTapFutureCruiseSection() {
        this.dashboardAnalytics.trackDashboardTapFutureCruiseSection();
    }

    public void trackDashboardTapPlanningDeskLearnMore() {
        this.dashboardAnalytics.trackDashboardTapPlanningDeskLearnMore();
    }

    public void trackDashboardTapPlanningDeskRemoveMeFromQueue(int vacationPlanningQueuePosition) {
        this.dashboardAnalytics.trackDashboardTapPlanningDeskRemoveMeFromQueue(vacationPlanningQueuePosition);
    }

    public void trackDashboardTapViewMenu(Plan plan) {
        this.dashboardAnalytics.trackViewMenuCTAActionTap(plan);
    }

    public void trackDashboardTapUnfavorite(Plan plan) {
        this.dashboardAnalytics.trackDashboardTapUnfavorite(plan);
    }

    public void trackDashboardViewSubtitleSection() {
        if (this.isMyPlansViewActionTracked) {
            return;
        }
        this.dashboardAnalytics.trackDashboardViewMyPlansSection();
        this.isMyPlansViewActionTracked = true;
    }

    public void trackDashboardAuthenticatedState() {
        this.dashboardAnalytics.trackDashboardAuthenticatedState();
    }

    public void trackCardTapAction(String value, Map<String, String> data) {
        if (data == null) {
            data = Collections.EMPTY_MAP;
        }
        this.dashboardAnalytics.trackCardTapAction(value, data);
    }

    public void disneyUnchartedAdventureCardViewState() {
        this.dashboardAnalytics.trackDisneyUnchartedAdventureCardViewState();
    }

    public void onResume() {
        this.homeRepository.verifyRefreshMusterDrillCard();
    }
}
