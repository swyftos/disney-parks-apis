package com.go.disney.disneycruise.chat.data.remote.smack;

import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository;
import com.go.disney.disneycruise.chat.utils.ChatConnectionStatus;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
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

    @Override // javax.inject.Provider
    public ChatMarkerManager get() {
        return newInstance(this.chatMessageRepositoryProvider.get(), this.chatConnectionStatusProvider.get(), this.smackUtilsProvider.get(), this.chatMetricsAnalyticsProvider.get());
    }

    public static ChatMarkerManager_Factory create(Provider<ChatMessageRepository> chatMessageRepositoryProvider, Provider<ChatConnectionStatus> chatConnectionStatusProvider, Provider<SmackUtils> smackUtilsProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        return new ChatMarkerManager_Factory(chatMessageRepositoryProvider, chatConnectionStatusProvider, smackUtilsProvider, chatMetricsAnalyticsProvider);
    }

    public static ChatMarkerManager newInstance(ChatMessageRepository chatMessageRepository, ChatConnectionStatus chatConnectionStatus, SmackUtils smackUtils, ChatMetricsAnalytics chatMetricsAnalytics) {
        return new ChatMarkerManager(chatMessageRepository, chatConnectionStatus, smackUtils, chatMetricsAnalytics);
    }
}
