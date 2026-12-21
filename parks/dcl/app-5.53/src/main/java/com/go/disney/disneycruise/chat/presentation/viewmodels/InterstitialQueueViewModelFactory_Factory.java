package com.go.disney.disneycruise.chat.presentation.viewmodels;

import com.go.disney.disneycruise.chat.analytics.ChatAnalytics;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.remote.smack.xep0142.WorkgroupManager;
import com.go.disney.disneycruise.chat.data.repository.DeskSelectionRepository;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class InterstitialQueueViewModelFactory_Factory implements Factory<InterstitialQueueViewModelFactory> {
    private final Provider<ChatAnalytics> chatAnalyticsProvider;
    private final Provider<ChatMetricsAnalytics> chatNewRelicAnalyticsProvider;
    private final Provider<DeskSelectionRepository> deskSelectionRepositoryProvider;
    private final Provider<ShipConnectivityLiveData> shipConnectivityLiveDataProvider;
    private final Provider<WorkgroupManager> workgroupManagerProvider;

    private InterstitialQueueViewModelFactory_Factory(Provider<WorkgroupManager> workgroupManagerProvider, Provider<ShipConnectivityLiveData> shipConnectivityLiveDataProvider, Provider<DeskSelectionRepository> deskSelectionRepositoryProvider, Provider<ChatAnalytics> chatAnalyticsProvider, Provider<ChatMetricsAnalytics> chatNewRelicAnalyticsProvider) {
        this.workgroupManagerProvider = workgroupManagerProvider;
        this.shipConnectivityLiveDataProvider = shipConnectivityLiveDataProvider;
        this.deskSelectionRepositoryProvider = deskSelectionRepositoryProvider;
        this.chatAnalyticsProvider = chatAnalyticsProvider;
        this.chatNewRelicAnalyticsProvider = chatNewRelicAnalyticsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public InterstitialQueueViewModelFactory m841get() {
        return newInstance((WorkgroupManager) this.workgroupManagerProvider.get(), (ShipConnectivityLiveData) this.shipConnectivityLiveDataProvider.get(), (DeskSelectionRepository) this.deskSelectionRepositoryProvider.get(), (ChatAnalytics) this.chatAnalyticsProvider.get(), (ChatMetricsAnalytics) this.chatNewRelicAnalyticsProvider.get());
    }

    public static InterstitialQueueViewModelFactory_Factory create(Provider<WorkgroupManager> workgroupManagerProvider, Provider<ShipConnectivityLiveData> shipConnectivityLiveDataProvider, Provider<DeskSelectionRepository> deskSelectionRepositoryProvider, Provider<ChatAnalytics> chatAnalyticsProvider, Provider<ChatMetricsAnalytics> chatNewRelicAnalyticsProvider) {
        return new InterstitialQueueViewModelFactory_Factory(workgroupManagerProvider, shipConnectivityLiveDataProvider, deskSelectionRepositoryProvider, chatAnalyticsProvider, chatNewRelicAnalyticsProvider);
    }

    public static InterstitialQueueViewModelFactory newInstance(WorkgroupManager workgroupManager, ShipConnectivityLiveData shipConnectivityLiveData, DeskSelectionRepository deskSelectionRepository, ChatAnalytics chatAnalytics, ChatMetricsAnalytics chatNewRelicAnalytics) {
        return new InterstitialQueueViewModelFactory(workgroupManager, shipConnectivityLiveData, deskSelectionRepository, chatAnalytics, chatNewRelicAnalytics);
    }
}
