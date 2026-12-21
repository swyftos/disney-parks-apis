package com.go.disney.disneycruise.chat.data.remote.smack;

import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.remote.SmackManagersHandler;
import com.go.disney.disneycruise.chat.data.remote.UserDataValues;
import com.go.disney.disneycruise.chat.data.remote.smack.xepd002.MinorDeactivationManager;
import com.go.disney.disneycruise.chat.utils.ChatConnectionStatus;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ChatSyncManager_Factory implements Factory<ChatSyncManager> {
    private final Provider<ChatConnectionStatus> chatConnectionStatusProvider;
    private final Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider;
    private final Provider<ExecutorService> executorServiceProvider;
    private final Provider<MessageRetrySystem> messageRetrySystemProvider;
    private final Provider<MinorDeactivationManager> minorDeactivationManagerProvider;
    private final Provider<ReconnectionManager> reconnectionManagerProvider;
    private final Provider<ShipConnectivityLiveData> shipConnectivityLiveDataProvider;
    private final Provider<SmackManagersHandler> smackManagersHandlerProvider;
    private final Provider<UserDataValues> userDataValuesProvider;
    private final Provider<XMPPConnectionHelper> xmppConnectionHelperProvider;

    private ChatSyncManager_Factory(Provider<UserDataValues> userDataValuesProvider, Provider<XMPPConnectionHelper> xmppConnectionHelperProvider, Provider<ShipConnectivityLiveData> shipConnectivityLiveDataProvider, Provider<SmackManagersHandler> smackManagersHandlerProvider, Provider<ChatConnectionStatus> chatConnectionStatusProvider, Provider<MinorDeactivationManager> minorDeactivationManagerProvider, Provider<MessageRetrySystem> messageRetrySystemProvider, Provider<ReconnectionManager> reconnectionManagerProvider, Provider<ExecutorService> executorServiceProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        this.userDataValuesProvider = userDataValuesProvider;
        this.xmppConnectionHelperProvider = xmppConnectionHelperProvider;
        this.shipConnectivityLiveDataProvider = shipConnectivityLiveDataProvider;
        this.smackManagersHandlerProvider = smackManagersHandlerProvider;
        this.chatConnectionStatusProvider = chatConnectionStatusProvider;
        this.minorDeactivationManagerProvider = minorDeactivationManagerProvider;
        this.messageRetrySystemProvider = messageRetrySystemProvider;
        this.reconnectionManagerProvider = reconnectionManagerProvider;
        this.executorServiceProvider = executorServiceProvider;
        this.chatMetricsAnalyticsProvider = chatMetricsAnalyticsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ChatSyncManager m590get() {
        return newInstance((UserDataValues) this.userDataValuesProvider.get(), (XMPPConnectionHelper) this.xmppConnectionHelperProvider.get(), (ShipConnectivityLiveData) this.shipConnectivityLiveDataProvider.get(), (SmackManagersHandler) this.smackManagersHandlerProvider.get(), (ChatConnectionStatus) this.chatConnectionStatusProvider.get(), (MinorDeactivationManager) this.minorDeactivationManagerProvider.get(), (MessageRetrySystem) this.messageRetrySystemProvider.get(), (ReconnectionManager) this.reconnectionManagerProvider.get(), (ExecutorService) this.executorServiceProvider.get(), (ChatMetricsAnalytics) this.chatMetricsAnalyticsProvider.get());
    }

    public static ChatSyncManager_Factory create(Provider<UserDataValues> userDataValuesProvider, Provider<XMPPConnectionHelper> xmppConnectionHelperProvider, Provider<ShipConnectivityLiveData> shipConnectivityLiveDataProvider, Provider<SmackManagersHandler> smackManagersHandlerProvider, Provider<ChatConnectionStatus> chatConnectionStatusProvider, Provider<MinorDeactivationManager> minorDeactivationManagerProvider, Provider<MessageRetrySystem> messageRetrySystemProvider, Provider<ReconnectionManager> reconnectionManagerProvider, Provider<ExecutorService> executorServiceProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        return new ChatSyncManager_Factory(userDataValuesProvider, xmppConnectionHelperProvider, shipConnectivityLiveDataProvider, smackManagersHandlerProvider, chatConnectionStatusProvider, minorDeactivationManagerProvider, messageRetrySystemProvider, reconnectionManagerProvider, executorServiceProvider, chatMetricsAnalyticsProvider);
    }

    public static ChatSyncManager newInstance(UserDataValues userDataValues, XMPPConnectionHelper xmppConnectionHelper, ShipConnectivityLiveData shipConnectivityLiveData, SmackManagersHandler smackManagersHandler, ChatConnectionStatus chatConnectionStatus, MinorDeactivationManager minorDeactivationManager, MessageRetrySystem messageRetrySystem, ReconnectionManager reconnectionManager, ExecutorService executorService, ChatMetricsAnalytics chatMetricsAnalytics) {
        return new ChatSyncManager(userDataValues, xmppConnectionHelper, shipConnectivityLiveData, smackManagersHandler, chatConnectionStatus, minorDeactivationManager, messageRetrySystem, reconnectionManager, executorService, chatMetricsAnalytics);
    }
}
