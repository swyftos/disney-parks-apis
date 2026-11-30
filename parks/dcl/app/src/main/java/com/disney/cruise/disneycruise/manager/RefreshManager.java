package com.disney.cruise.disneycruise.manager;

import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.analytics.ContentMissingDataAnalytics;
import com.disney.cruise.disneycruise.analytics.MyPlansMissingDataAnalytics;
import com.disney.cruise.disneycruise.cache.ContentCache;
import com.disney.cruise.disneycruise.cache.MyPlansCacheInfo;
import com.disney.cruise.disneycruise.cache.VoyageData;
import com.disney.cruise.disneycruise.db.DCLDatabaseManager;
import com.disney.cruise.disneycruise.model.Content;
import com.disney.cruise.disneycruise.model.FavoriteLocal;
import com.disney.cruise.disneycruise.model.MyPlans;
import com.disney.cruise.disneycruise.notifications.RemindersManager;
import com.disney.cruise.disneycruise.restclient.DatabaseCallback;
import com.disney.cruise.disneycruise.restclient.MegalodonClient;
import com.disney.cruise.disneycruise.utils.FavoritesUtils;
import com.disney.wdpro.dlog.DLog;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.chat.data.database.ChatDatabase;
import com.go.disney.disneycruise.chat.data.managers.GetGuestsManager;
import com.go.disney.disneycruise.data.content.model.Voyage;
import com.go.disney.disneycruise.disneyunchartedadventure.data.PlayRemoteConfigManager;
import com.go.disney.disneycruise.home.HomeScreenContent;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsHelper;
import com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseContentDatabase;
import com.go.disney.disneycruise.onboard.content.data.mapper.DashboardMapper;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseContent;
import com.go.disney.disneycruise.onboard.content.utils.PortImageDownloader;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.data.content.model.MapType;
import com.go.disney.disneycruise.onboard.data.content.model.Port;
import com.go.disney.disneycruise.onboard.data.favorites.FavoritesPreferences;
import com.go.disney.disneycruise.onboard.data.muster.MusterDrillManager;
import com.go.disney.disneycruise.onboard.data.muster.OnMusterDrillListener;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.VirtualQueueFeatureSettings;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.repository.VirtualQueueRepository;
import com.go.disney.disneycruise.onboard.folio.data.FolioRepository;
import com.go.disney.disneycruise.onboard.model.MusterDrillStation;
import com.go.disney.disneycruise.onboard.model.VirtualGuestServicesInfo;
import com.go.disney.disneycruise.onboard.remote.DclApiCallback;
import com.go.disney.disneycruise.onboard.remote.MegalodonCallback;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.settings.OnVirtualGuestServicesListener;
import com.go.disney.disneycruise.onboard.settings.VirtualGuestServicesManager;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.go.disney.disneycruise.util.VersionUtil;
import com.go.disney.flutter.data.sharedpreferences.ContextualDashboardPreferences;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import okhttp3.Headers;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes3.dex */
public final class RefreshManager {
    private static RefreshManager instance;
    private final AppMetricsHelper appMetricsHelper;
    private final AssemblyServiceApiClient assemblyServiceApiClient;
    private Callback callback;
    private Content contentInfo;
    private final MutableLiveData<Boolean> contentRefreshLiveData;
    private final ContextualDashboardPreferences contextualDashboardPreferences;
    private final DashboardMapper dashboardMapper;
    private boolean executionInProgress;
    private int executionMode;
    private final FavoritesPreferences favoritesPreferences;
    private final FolioRepository folioRepository;
    private FutureCruiseContent futureCruiseContent;
    private final GuestData guestData;
    private HomeScreenContent homeScreenContentInfo;
    private boolean isMyPlansValidData;
    private long lastExecutionTime;
    private int lastSavedDate;
    private String latestContentETag;
    private long latestContentTime;
    private final MegalodonClient megalodonClient;
    private final MusterDrillManager musterDrillManager;
    private final MutableLiveData<Boolean> musterStationLiveData;
    private MyPlans myPlansInfo;
    private final OnBoardMetricsAnalyticsHelper onBoardMetricsAnalyticsHelper;
    private final HashMap<String, Boolean> pendingFavoritesMap;
    private final PlayRemoteConfigManager playRemoteConfigManager;
    private final VirtualGuestServicesManager virtualGuestServicesManager;
    private final VirtualQueueFeatureSettings virtualQueueFeatureSettings;
    private final VirtualQueueRepository virtualQueueRepository;
    private final MegalodonCallback<Content> contentMegalodonCallback = new MegalodonCallback<Content>() { // from class: com.disney.cruise.disneycruise.manager.RefreshManager.1
        @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
        public void onResponseSuccess(Content content, boolean fromCache) {
            if (!fromCache) {
                RefreshManager.this.favoritesPreferences.setLocalFavoritesChanged(false);
            }
            RefreshManager.this.contentInfo = content;
            RefreshManager.this.onBoardMetricsAnalyticsHelper.setContentETagDataAttrs(RefreshManager.this.megalodonClient.getContentETag());
            boolean zIsFutureCruiseLandingPageEnabled = RefreshManager.this.remoteConfig.isFutureCruiseLandingPageEnabled();
            String futureCruiseLandingPageMinVersion = RefreshManager.this.remoteConfig.getFutureCruiseLandingPageMinVersion();
            if (zIsFutureCruiseLandingPageEnabled && !TextUtils.isEmpty(futureCruiseLandingPageMinVersion) && VersionUtil.compareVersion("5.51.0", futureCruiseLandingPageMinVersion) <= 0) {
                RefreshManager.this.callFutureCruiseContentService();
            } else {
                RefreshManager.this.myPlansStoreContent();
            }
        }

        @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
        public void onResponseError(int errorCode) {
            RefreshManager.this.onBoardMetricsAnalyticsHelper.setContentETagDataAttrs("N/A");
            if (errorCode == 304) {
                onResponseSuccess(ContentCache.getInstance().loadData(), true);
            } else {
                RefreshManager.this.onExecutionFinished(false);
            }
        }

        @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
        public void onFailure(Exception e) {
            RefreshManager.this.onExecutionFinished(false);
        }
    };
    private final RemoteConfig remoteConfig = DclApplication.getInstance().getDclOnBoardCommonsComponent().provideRemoteConfig();

    public interface Callback {
        void onExecutionFailure();

        void onExecutionStarted();

        void onExecutionSuccessful();
    }

    private RefreshManager() {
        MegalodonClient megalodonClient = MegalodonClient.getInstance();
        this.megalodonClient = megalodonClient;
        this.onBoardMetricsAnalyticsHelper = DclApplication.getInstance().getDclOnBoardCommonsComponent().provideOnBoardMetricsAnalyticsHelper();
        this.executionInProgress = false;
        this.contentRefreshLiveData = new MutableLiveData<>();
        this.musterStationLiveData = new MutableLiveData<>();
        this.guestData = DclApplication.getInstance().getDclOnBoardCommonsComponent().provideGuestData();
        this.dashboardMapper = DclApplication.getInstance().getDclOnBoardContentComponent().provideDashBoardMapper();
        this.virtualGuestServicesManager = DclApplication.getInstance().getDclOnBoardCommonsComponent().provideVirtualGuestServicesManager();
        this.latestContentETag = megalodonClient.getContentETag();
        this.assemblyServiceApiClient = DclApplication.getInstance().getDclOnBoardCommonsComponent().provideAssemblyServiceApiClient();
        this.pendingFavoritesMap = new HashMap<>();
        this.virtualQueueRepository = DclApplication.getInstance().getDclOnBoardVirtualQueueComponent().provideVirtualQueueRepository();
        this.virtualQueueFeatureSettings = DclApplication.getInstance().getDclOnBoardVirtualQueueComponent().provideVirtualQueueFeatureSettings();
        this.musterDrillManager = DclApplication.getInstance().getDclOnBoardCommonsComponent().provideMusterDrillManager();
        this.playRemoteConfigManager = DclApplication.getInstance().getDclOnBoardCommonsComponent().playRemoteConfigInterface();
        this.appMetricsHelper = DclApplication.getInstance().getDclCommonsComponent().provideAppMetricsHelper();
        this.isMyPlansValidData = false;
        MyPlansCacheInfo.getInstance().saveData(Boolean.valueOf(this.isMyPlansValidData));
        this.folioRepository = DclApplication.getInstance().getDclOnBoardFolioComponent().provideFolioRepository();
        this.favoritesPreferences = DclApplication.getInstance().getDclOnBoardCommonsComponent().provideFavoritesPreferences();
        this.contextualDashboardPreferences = DclApplication.getInstance().provideFlutterComponent().providesContextualDashboardPreference();
        this.lastSavedDate = ZonedDateTime.now().getDayOfMonth();
        this.lastExecutionTime = 0L;
    }

    public static RefreshManager getInstance() {
        if (instance == null) {
            instance = new RefreshManager();
        }
        return instance;
    }

    public RefreshManager force() {
        this.lastExecutionTime = 0L;
        return this;
    }

    public void execute(int executionMode, Callback callback) {
        DLog.d("DEBUG_RM execute() called, mode=" + executionMode, new Object[0]);
        this.megalodonClient.clearCacheIfNeeded();
        if (executionMode == 0 || executionMode == 2) {
            force();
        }
        if (!isRefreshTime()) {
            DLog.d("DEBUG_RM execute() -> NOT refresh time, returning early", new Object[0]);
            return;
        }
        if (this.executionInProgress) {
            DLog.d("DEBUG_RM execute() -> executionInProgress=true, returning early", new Object[0]);
            this.contextualDashboardPreferences.setIsPendingV2(false);
            callback.onExecutionStarted();
            return;
        }
        this.lastSavedDate = ZonedDateTime.now().getDayOfMonth();
        this.contextualDashboardPreferences.setIsPendingV2(true);
        callback.onExecutionStarted();
        this.executionInProgress = true;
        this.executionMode = executionMode;
        this.callback = callback;
        callConfigService();
    }

    private boolean isRefreshTime() {
        return System.currentTimeMillis() < this.lastExecutionTime || System.currentTimeMillis() - this.lastExecutionTime > this.remoteConfig.getVoyageContentRefreshIntervalTime() || hasDateChanged();
    }

    private boolean hasDateChanged() {
        return this.lastSavedDate != ZonedDateTime.now().getDayOfMonth();
    }

    public void clearTime() {
        this.lastExecutionTime = 0L;
    }

    public boolean getExecutionInProgress() {
        return this.executionInProgress;
    }

    public HashMap<String, Boolean> getPendingFavoritesMap() {
        return this.pendingFavoritesMap;
    }

    public void clearPendingFavorites() {
        this.pendingFavoritesMap.clear();
    }

    public void addToPendingFavorites(String scheduleTimeId, boolean isFavorite) {
        this.pendingFavoritesMap.put(scheduleTimeId, Boolean.valueOf(isFavorite));
    }

    public void addToPendingFavoritesWithExecutionInProgressValidation(String scheduleTimeId, boolean isFavorite) {
        if (getExecutionInProgress()) {
            addToPendingFavorites(scheduleTimeId, isFavorite);
        }
    }

    private void callConfigService() {
        DLog.d("DEBUG_RM callConfigService()", new Object[0]);
        GtmConfig gtmConfig = GtmConfig.getInstance();
        this.remoteConfig.fetch(new RemoteConfig.OnFetchListener() { // from class: com.disney.cruise.disneycruise.manager.RefreshManager.2
            @Override // com.go.disney.disneycruise.onboard.remote.RemoteConfig.OnFetchListener
            public void onSuccess() {
                DLog.d("DEBUG_RM callConfigService -> onSuccess", new Object[0]);
                RefreshManager.this.callMusterDrillService();
                RefreshManager.this.callContentService();
                RefreshManager.this.playRemoteConfigManager.fetchPlayRemoteConfig();
            }

            @Override // com.go.disney.disneycruise.onboard.remote.RemoteConfig.OnFetchListener
            public void onFailure() {
                DLog.d("DEBUG_RM callConfigService -> onFailure, mode=" + RefreshManager.this.executionMode, new Object[0]);
                if (RefreshManager.this.executionMode == 0) {
                    RefreshManager.this.onExecutionFinished(false);
                } else {
                    RefreshManager.this.callContentService();
                    RefreshManager.this.playRemoteConfigManager.fetchPlayRemoteConfig();
                }
            }
        }, DclApplication.getInstance().getApplicationContext(), gtmConfig);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callMusterDrillService() {
        this.musterDrillManager.fetchMusterDrillStation(new OnMusterDrillListener<MusterDrillStation>() { // from class: com.disney.cruise.disneycruise.manager.RefreshManager.3
            @Override // com.go.disney.disneycruise.onboard.data.muster.OnMusterDrillListener
            public void onUnauthorized() {
            }

            @Override // com.go.disney.disneycruise.onboard.data.muster.OnMusterDrillListener
            public void onSuccess(MusterDrillStation musterDrillStation, Headers headers) {
                DLog.d("callMusterDrillServiceSuccess", new Object[0]);
                RefreshManager.this.trackMusterStationAction(musterDrillStation);
                RefreshManager.this.storeMusterDrillContent(musterDrillStation);
            }

            @Override // com.go.disney.disneycruise.onboard.data.muster.OnMusterDrillListener
            public void onNoContent() {
                RefreshManager.this.storeMusterDrillContent(null);
            }

            @Override // com.go.disney.disneycruise.onboard.data.muster.OnMusterDrillListener
            public void onFailed(String errorCode, String url) {
                RefreshManager.this.musterStationLiveData.setValue(Boolean.TRUE);
            }

            @Override // com.go.disney.disneycruise.onboard.data.muster.OnMusterDrillListener
            public void onInternalServerError() {
                RefreshManager.this.musterStationLiveData.setValue(Boolean.TRUE);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void trackMusterStationAction(MusterDrillStation musterDrillStation) {
        if (musterDrillStation != null && musterDrillStation.getMusterStation() != null) {
            if (musterDrillStation.getMusterStation().getStationCode() == null) {
                sendTrackNewRelicServicesDeskMissingData(OnBoardMetricsAnalyticsConstants.MUSTER_STATION_CODE);
                return;
            } else {
                if (musterDrillStation.getMusterStation().getStationCode().isEmpty()) {
                    sendTrackNewRelicServicesDeskMissingData(OnBoardMetricsAnalyticsConstants.VALUE_MUSTER_STATION_CODE);
                    return;
                }
                return;
            }
        }
        sendTrackNewRelicServicesDeskMissingData(OnBoardMetricsAnalyticsConstants.MUSTER_STATION);
    }

    private void sendTrackNewRelicServicesDeskMissingData(String errorInfo) {
        HashMap map = new HashMap();
        map.put("errorInfo", errorInfo);
        this.appMetricsHelper.recordCustomEvent("AccountActivity", "missing.required.parameters", map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void storeMusterDrillContent(MusterDrillStation musterDrillStation) {
        new MusterDrillContentDatabaseHandler(musterDrillStation).executeTransaction(new DatabaseCallback<Boolean>() { // from class: com.disney.cruise.disneycruise.manager.RefreshManager.4
            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onSuccess(Boolean data) {
                RefreshManager.this.musterStationLiveData.setValue(Boolean.TRUE);
            }

            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onFailure(Exception e) {
                DLog.e("failed storing muster drill content", new Object[0]);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callContentService() {
        DLog.d("DEBUG_RM callContentService(), isAuthenticated=" + this.guestData.isAuthenticated(), new Object[0]);
        if (!this.guestData.isAuthenticated()) {
            this.megalodonClient.getContent(this.contentMegalodonCallback);
        } else {
            new FavoriteWithoutSyncHandler(DCLDatabaseManager.getInstance().getFrontDB().favoriteDao()).execute(new DatabaseCallback<List<FavoriteLocal>>() { // from class: com.disney.cruise.disneycruise.manager.RefreshManager.5
                @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
                public void onFailure(Exception e) {
                }

                @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
                public void onSuccess(List<FavoriteLocal> data) {
                    RefreshManager.this.megalodonClient.putContent(RefreshManager.this.contentMegalodonCallback, FavoritesUtils.INSTANCE.mapperListToFavorite(data), RefreshManager.this.favoritesPreferences.localFavoritesChanged());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callFutureCruiseContentService() {
        this.megalodonClient.getFutureCruiseContent(new MegalodonCallback<FutureCruiseContent>() { // from class: com.disney.cruise.disneycruise.manager.RefreshManager.6
            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onResponseSuccess(FutureCruiseContent content, boolean fromCache) {
                RefreshManager.this.futureCruiseContent = content;
                RefreshManager.this.myPlansStoreContent();
            }

            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onResponseError(int errorCode) {
                RefreshManager.this.onExecutionFinished(false);
            }

            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onFailure(Exception e) {
                RefreshManager.this.onExecutionFinished(false);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void myPlansStoreContent() {
        if (this.guestData.isAuthenticated()) {
            callMyPlansService();
        } else {
            storeContent();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Boolean isOnboardBookableFeatureEnabled() {
        boolean zIsOnboardBookableToggleEnabled = this.remoteConfig.isOnboardBookableToggleEnabled();
        String onboardBookableMinVersion = this.remoteConfig.getOnboardBookableMinVersion();
        return Boolean.valueOf(zIsOnboardBookableToggleEnabled && !TextUtils.isEmpty(onboardBookableMinVersion) && VersionUtil.compareVersion("5.51.0", onboardBookableMinVersion) <= 0);
    }

    private void callMyPlansService() {
        this.megalodonClient.getMyPlans(new MegalodonCallback<MyPlans>() { // from class: com.disney.cruise.disneycruise.manager.RefreshManager.7
            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onResponseSuccess(MyPlans myPlans, boolean fromCache) {
                RefreshManager.this.isMyPlansValidData = true;
                RefreshManager.this.myPlansInfo = myPlans;
                RefreshManager.this.callVirtualGuestServiceContacts();
                RefreshManager.this.getGuestsData();
                if (RefreshManager.this.isOnboardBookableFeatureEnabled().booleanValue() || RefreshManager.this.virtualQueueFeatureSettings.isVirtualQueueEnabled()) {
                    RefreshManager.this.callHomeScreenContentService();
                } else {
                    RefreshManager.this.storeContent();
                }
            }

            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onResponseError(int errorCode) {
                MyPlansCacheInfo.getInstance().saveData(Boolean.FALSE);
                RefreshManager.this.onExecutionFinished(false);
            }

            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onFailure(Exception e) {
                MyPlansCacheInfo.getInstance().saveData(Boolean.FALSE);
                RefreshManager.this.onExecutionFinished(false);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getGuestsData() {
        DclApplication.getInstance().getChatComponent().provideGetGuestManager().execute(new GetGuestsManager.Callback() { // from class: com.disney.cruise.disneycruise.manager.RefreshManager.8
            @Override // com.go.disney.disneycruise.chat.data.managers.GetGuestsManager.Callback
            public void onExecutionFailure() {
            }

            @Override // com.go.disney.disneycruise.chat.data.managers.GetGuestsManager.Callback
            public void onExecutionSuccessful() {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callHomeScreenContentService() {
        this.assemblyServiceApiClient.fetchHomeScreenContentInfo(new DclApiCallback<HomeScreenContent>() { // from class: com.disney.cruise.disneycruise.manager.RefreshManager.9
            @Override // com.go.disney.disneycruise.onboard.remote.DclApiCallback
            public void onResponseSuccess(HomeScreenContent homeScreenContent, boolean fromCache) {
                RefreshManager.this.homeScreenContentInfo = homeScreenContent;
                RefreshManager.this.storeVirtualQueueContent();
                RefreshManager.this.storeContent();
                RefreshManager.this.storeRecentPurchasesContent();
            }

            @Override // com.go.disney.disneycruise.onboard.remote.DclApiCallback
            public void onResponseError(int errorCode, ResponseBody responseBody) {
                RefreshManager.this.storeContent();
            }

            @Override // com.go.disney.disneycruise.onboard.remote.DclApiCallback
            public void onFailure(Throwable e) {
                RefreshManager.this.storeContent();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void storeRecentPurchasesContent() {
        FolioRepository folioRepository;
        HomeScreenContent homeScreenContent = this.homeScreenContentInfo;
        if (homeScreenContent == null || (folioRepository = this.folioRepository) == null) {
            return;
        }
        folioRepository.saveRecentTransactions(homeScreenContent.getRecentTransactions());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void storeVirtualQueueContent() {
        if (this.homeScreenContentInfo == null || this.virtualQueueRepository == null) {
            return;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        if (this.homeScreenContentInfo.getVirtualQueues() != null) {
            Iterator<HomeScreenContent.VirtualQueue> it = this.homeScreenContentInfo.getVirtualQueues().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getQueueName());
            }
        }
        this.virtualQueueRepository.setVirtualQueues(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callVirtualGuestServiceContacts() {
        final ChatDatabase chatDatabaseProvideChatDatabase = DclApplication.getInstance().getChatComponent().provideChatDatabase();
        this.virtualGuestServicesManager.getDeskContacts(new OnVirtualGuestServicesListener() { // from class: com.disney.cruise.disneycruise.manager.RefreshManager.10
            @Override // com.go.disney.disneycruise.onboard.settings.OnVirtualGuestServicesListener
            public void onSuccess(VirtualGuestServicesInfo virtualGuestServicesInfo) {
                RefreshManager.this.storeVirtualGuestServiceContacts(virtualGuestServicesInfo, chatDatabaseProvideChatDatabase);
            }

            @Override // com.go.disney.disneycruise.onboard.settings.OnVirtualGuestServicesListener
            public void onFailed() {
                DLog.e("failed call virtual guest services contacts", new Object[0]);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void storeVirtualGuestServiceContacts(VirtualGuestServicesInfo guestServicesInfo, ChatDatabase chatDatabase) {
        new VirtualGuestServicesDatabaseHandler(guestServicesInfo, chatDatabase, VirtualGuestServicesDatabaseHandler.OPERATION.STORE).executeTransaction(new DatabaseCallback<Boolean>() { // from class: com.disney.cruise.disneycruise.manager.RefreshManager.11
            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onSuccess(Boolean success) {
                DLog.d("success storing virtual guest services contacts", new Object[0]);
            }

            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onFailure(Exception e) {
                DLog.e("failed storing virtual guest services contacts", e);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void storeContent() {
        DLog.d("DEBUG_RM storeContent()", new Object[0]);
        ContentMissingDataAnalytics contentMissingDataAnalytics = new ContentMissingDataAnalytics(this.onBoardMetricsAnalyticsHelper);
        contentMissingDataAnalytics.trackContent(this.contentInfo);
        contentMissingDataAnalytics.trackMissingDays(this.contentInfo);
        new ContentDatabaseHandler(this.contentInfo, this.onBoardMetricsAnalyticsHelper).executeTransaction(new DatabaseCallback<Boolean>() { // from class: com.disney.cruise.disneycruise.manager.RefreshManager.12
            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onSuccess(Boolean storedSuccessfully) {
                DLog.d("DEBUG_RM storeContent -> onSuccess", new Object[0]);
                RefreshManager.this.storeContentNewDatabase();
                RefreshManager.this.storeImageLocally();
            }

            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onFailure(Exception e) {
                DLog.e("DEBUG_RM storeContent -> onFailure: " + e.getMessage(), new Object[0]);
                e.printStackTrace();
                RefreshManager.this.onExecutionFinished(false);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void storeContentNewDatabase() {
        DLog.d("DEBUG_RM storeContentNewDatabase()", new Object[0]);
        new ContentNewDatabaseHandler(this.contentInfo, DclApplication.getInstance().getDclOnBoardContentComponent().provideContentDatabase()).executeTransaction(new DatabaseCallback<Boolean>() { // from class: com.disney.cruise.disneycruise.manager.RefreshManager.13
            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onSuccess(Boolean storedSuccessfully) {
                RefreshManager.this.storeFutureCruiseDatabase();
            }

            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onFailure(Exception e) {
                RefreshManager.this.onExecutionFinished(false);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void storeFutureCruiseDatabase() {
        if (this.futureCruiseContent != null) {
            FutureCruiseContentDatabase futureCruiseContentDatabaseProvideFutureCruiseContentDatabase = DclApplication.getInstance().getDclOnBoardContentComponent().provideFutureCruiseContentDatabase();
            if (this.futureCruiseContent.getDashboard() != null) {
                FutureCruiseContent futureCruiseContent = this.futureCruiseContent;
                futureCruiseContent.setDashboardTemplate(this.dashboardMapper.stringToDashboard(futureCruiseContent.getDashboard().toString()));
            }
            new FutureCruiseDatabaseHandler(this.futureCruiseContent, futureCruiseContentDatabaseProvideFutureCruiseContentDatabase).executeTransaction(new DatabaseCallback<Boolean>() { // from class: com.disney.cruise.disneycruise.manager.RefreshManager.14
                @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
                public void onSuccess(Boolean storedSuccessfully) {
                    if (GuestData.getInstance().isAuthenticated()) {
                        RefreshManager.this.storeMyPlans();
                    } else {
                        RefreshManager.this.onExecutionFinished(true);
                    }
                }

                @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
                public void onFailure(Exception e) {
                    RefreshManager.this.onExecutionFinished(false);
                }
            });
            return;
        }
        if (GuestData.getInstance().isAuthenticated()) {
            storeMyPlans();
        } else {
            onExecutionFinished(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void storeMyPlans() {
        new MyPlansMissingDataAnalytics(this.onBoardMetricsAnalyticsHelper).trackMyPlans(this.myPlansInfo, this.contentInfo.getVoyage().getEndDate());
        new MyPlansDatabaseHandler(this.myPlansInfo).executeTransaction(new DatabaseCallback<Boolean>() { // from class: com.disney.cruise.disneycruise.manager.RefreshManager.15
            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onSuccess(Boolean success) {
                RefreshManager.this.storeHomeScreenContent();
            }

            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onFailure(Exception e) {
                RefreshManager.this.onExecutionFinished(false);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void storeHomeScreenContent() {
        HomeScreenContent homeScreenContent = this.homeScreenContentInfo;
        if (homeScreenContent != null) {
            new HomeScreenContentDatabaseHandler(homeScreenContent).executeTransaction(new DatabaseCallback<Boolean>() { // from class: com.disney.cruise.disneycruise.manager.RefreshManager.16
                @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
                public void onSuccess(Boolean success) {
                    RefreshManager.this.onExecutionFinished(success.booleanValue());
                }

                @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
                public void onFailure(Exception e) {
                    RefreshManager.this.onExecutionFinished(false);
                }
            });
        } else {
            onExecutionFinished(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void storeImageLocally() {
        List<Port> ports = this.contentInfo.getPorts();
        if (ports == null || ports.size() <= 0) {
            return;
        }
        for (Port port : ports) {
            if (port.getMapType() != null && port.getMapType().equals(MapType.PortShoppingMap.getValue()) && !port.getMapImageUrl().isEmpty()) {
                new PortImageDownloader(DclApplication.getInstance().getApplicationContext()).startDownloadPortImageFromUrl(port.getImages().getMap().getUrl(), port.getId());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onExecutionFinished(boolean successful) {
        DLog.d("DEBUG_RM onExecutionFinished(" + successful + ")", new Object[0]);
        this.executionInProgress = false;
        if (successful) {
            this.latestContentETag = this.megalodonClient.getContentETag();
            this.latestContentTime = this.megalodonClient.getContentTime();
            this.lastExecutionTime = System.currentTimeMillis();
            if (this.isMyPlansValidData) {
                MyPlansCacheInfo.getInstance().saveData(Boolean.valueOf(this.isMyPlansValidData));
            }
            DCLDatabaseManager.getInstance().switchDB();
            RemindersManager.getInstance().scheduleTodayReminders();
            VoyageData.getInstance().refreshVoyageDay();
            this.callback.onExecutionSuccessful();
            Voyage voyage = this.contentInfo.getVoyage();
            if (voyage != null) {
                this.onBoardMetricsAnalyticsHelper.setVoyageShipDataAttrs(voyage, this.contentInfo.getShip());
            }
            RetrofitHelper retrofitHelperProvideRetrofitHelper = DclApplication.getInstance().getDclCommonsComponent().provideRetrofitHelper();
            if (retrofitHelperProvideRetrofitHelper.isIfNoneMatchSuppressed()) {
                VoyageShipData voyageShipDataProvideVoyageShipData = DclApplication.getInstance().getDclOnBoardCommonsComponent().provideVoyageShipData();
                if (OnBoardDateUtils.isValid(voyageShipDataProvideVoyageShipData.getEmbarkationDate(), voyageShipDataProvideVoyageShipData.getDebarkationDate())) {
                    retrofitHelperProvideRetrofitHelper.disableIfNoneMatchStrippingInterceptor();
                }
            }
        } else {
            this.lastExecutionTime = 0L;
            this.callback.onExecutionFailure();
        }
        this.contentRefreshLiveData.setValue(Boolean.valueOf(successful));
    }

    public MutableLiveData<Boolean> getContentRefreshLiveData() {
        return this.contentRefreshLiveData;
    }

    public MutableLiveData<Boolean> getMusterStationLiveData() {
        return this.musterStationLiveData;
    }

    public String getLastUpdatedETag() {
        return TextUtils.isEmpty(this.latestContentETag) ? "Unavailable" : this.latestContentETag;
    }

    public long getLatestContentTime() {
        return this.latestContentTime;
    }
}
