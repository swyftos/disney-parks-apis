package com.go.disney.disneycruise.chat.data.remote.smack;

import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository;
import com.go.disney.disneycruise.chat.utils.ChatConnectionStatus;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ChatMarkerManager_Factory implements Factory<ChatMarkerManager> {
    private final Provider<ChatConnectionStatus> chatConnectionStatusProvider;
    private final Provider<ChatMessageRepository> chatMessageRepositoryProvider;
    private final Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider;
    private final Provider<SmackUtils> smackUtilsProvider;

    private ChatMarkerManager_Factory(Provider<ChatMessageRepository> chatMessageRepositoryProvider, Provider<ChatConnectionStatus> chatConnectionStatusProvider, Provider<SmackUtils> smackUtilsProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        this.chatMessageRepositoryProvider = chatMessageRepositoryProvider;
        this.chatConnectionStatusProvider = chatConnectionStatusProvider;
        this.smackUtilsProvider = smackUtilsProvider;
        this.chatMetricsAnalyticsProvider = chatMetricsAnalyticsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ChatMarkerManager m586get() {
        return newInstance((ChatMessageRepository) this.chatMessageRepositoryProvider.get(), (ChatConnectionStatus) this.chatConnectionStatusProvider.get(), (SmackUtils) this.smackUtilsProvider.get(), (ChatMetricsAnalytics) this.chatMetricsAnalyticsProvider.get());
    }

    public static ChatMarkerManager_Factory create(Provider<ChatMessageRepository> chatMessageRepositoryProvider, Provider<ChatConnectionStatus> chatConnectionStatusProvider, Provider<SmackUtils> smackUtilsProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        return new ChatMarkerManager_Factory(chatMessageRepositoryProvider, chatConnectionStatusProvider, smackUtilsProvider, chatMetricsAnalyticsProvider);
    }

    public static ChatMarkerManager newInstance(ChatMessageRepository chatMessageRepository, ChatConnectionStatus chatConnectionStatus, SmackUtils smackUtils, ChatMetricsAnalytics chatMetricsAnalytics) {
        return new ChatMarkerManager(chatMessageRepository, chatConnectionStatus, smackUtils, chatMetricsAnalytics);
    }
}
