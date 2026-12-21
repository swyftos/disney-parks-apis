package com.go.disney.disneycruise.chat.data.remote.smack;

import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.remote.smack.xep0142.WorkgroupChatStateManager;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.chat.utils.ChatConnectionStatus;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ChatMessagesStateManager_Factory implements Factory<ChatMessagesStateManager> {
    private final Provider<ChatConnectionStatus> chatConnectionStatusProvider;
    private final Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider;
    private final Provider<ContactRepository> contactRepositoryProvider;
    private final Provider<ShipConnectivityLiveData> shipConnectivityLiveDataProvider;
    private final Provider<SmackUtils> smackUtilsProvider;
    private final Provider<WorkgroupChatStateManager> workgroupChatStateManagerProvider;

    private ChatMessagesStateManager_Factory(Provider<SmackUtils> smackUtilsProvider, Provider<ChatConnectionStatus> chatConnectionStatusProvider, Provider<ShipConnectivityLiveData> shipConnectivityLiveDataProvider, Provider<ContactRepository> contactRepositoryProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider, Provider<WorkgroupChatStateManager> workgroupChatStateManagerProvider) {
        this.smackUtilsProvider = smackUtilsProvider;
        this.chatConnectionStatusProvider = chatConnectionStatusProvider;
        this.shipConnectivityLiveDataProvider = shipConnectivityLiveDataProvider;
        this.contactRepositoryProvider = contactRepositoryProvider;
        this.chatMetricsAnalyticsProvider = chatMetricsAnalyticsProvider;
        this.workgroupChatStateManagerProvider = workgroupChatStateManagerProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ChatMessagesStateManager m589get() {
        return newInstance((SmackUtils) this.smackUtilsProvider.get(), (ChatConnectionStatus) this.chatConnectionStatusProvider.get(), (ShipConnectivityLiveData) this.shipConnectivityLiveDataProvider.get(), (ContactRepository) this.contactRepositoryProvider.get(), (ChatMetricsAnalytics) this.chatMetricsAnalyticsProvider.get(), (WorkgroupChatStateManager) this.workgroupChatStateManagerProvider.get());
    }

    public static ChatMessagesStateManager_Factory create(Provider<SmackUtils> smackUtilsProvider, Provider<ChatConnectionStatus> chatConnectionStatusProvider, Provider<ShipConnectivityLiveData> shipConnectivityLiveDataProvider, Provider<ContactRepository> contactRepositoryProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider, Provider<WorkgroupChatStateManager> workgroupChatStateManagerProvider) {
        return new ChatMessagesStateManager_Factory(smackUtilsProvider, chatConnectionStatusProvider, shipConnectivityLiveDataProvider, contactRepositoryProvider, chatMetricsAnalyticsProvider, workgroupChatStateManagerProvider);
    }

    public static ChatMessagesStateManager newInstance(SmackUtils smackUtils, ChatConnectionStatus chatConnectionStatus, ShipConnectivityLiveData shipConnectivityLiveData, ContactRepository contactRepository, ChatMetricsAnalytics chatMetricsAnalytics, WorkgroupChatStateManager workgroupChatStateManager) {
        return new ChatMessagesStateManager(smackUtils, chatConnectionStatus, shipConnectivityLiveData, contactRepository, chatMetricsAnalytics, workgroupChatStateManager);
    }
}
