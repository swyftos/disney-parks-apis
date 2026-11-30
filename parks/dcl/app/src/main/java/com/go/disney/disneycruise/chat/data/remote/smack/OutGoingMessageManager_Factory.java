package com.go.disney.disneycruise.chat.data.remote.smack;

import com.go.disney.disneycruise.chat.analytics.ChatAnalytics;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository;
import com.go.disney.disneycruise.chat.utils.ChatConnectionStatus;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class OutGoingMessageManager_Factory implements Factory<OutGoingMessageManager> {
    private final Provider<ChatAnalytics> chatAnalyticsProvider;
    private final Provider<ChatConnectionStatus> chatConnectionStatusProvider;
    private final Provider<ChatMessageRepository> chatMessageRepositoryProvider;
    private final Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider;
    private final Provider<SmackUtils> smackUtilsProvider;

    private OutGoingMessageManager_Factory(Provider<ChatMessageRepository> chatMessageRepositoryProvider, Provider<SmackUtils> smackUtilsProvider, Provider<ChatConnectionStatus> chatConnectionStatusProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider, Provider<ChatAnalytics> chatAnalyticsProvider) {
        this.chatMessageRepositoryProvider = chatMessageRepositoryProvider;
        this.smackUtilsProvider = smackUtilsProvider;
        this.chatConnectionStatusProvider = chatConnectionStatusProvider;
        this.chatMetricsAnalyticsProvider = chatMetricsAnalyticsProvider;
        this.chatAnalyticsProvider = chatAnalyticsProvider;
    }

    @Override // javax.inject.Provider
    public OutGoingMessageManager get() {
        return newInstance(this.chatMessageRepositoryProvider.get(), this.smackUtilsProvider.get(), this.chatConnectionStatusProvider.get(), this.chatMetricsAnalyticsProvider.get(), this.chatAnalyticsProvider.get());
    }

    public static OutGoingMessageManager_Factory create(Provider<ChatMessageRepository> chatMessageRepositoryProvider, Provider<SmackUtils> smackUtilsProvider, Provider<ChatConnectionStatus> chatConnectionStatusProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider, Provider<ChatAnalytics> chatAnalyticsProvider) {
        return new OutGoingMessageManager_Factory(chatMessageRepositoryProvider, smackUtilsProvider, chatConnectionStatusProvider, chatMetricsAnalyticsProvider, chatAnalyticsProvider);
    }

    public static OutGoingMessageManager newInstance(ChatMessageRepository chatMessageRepository, SmackUtils smackUtils, ChatConnectionStatus chatConnectionStatus, ChatMetricsAnalytics chatMetricsAnalytics, ChatAnalytics chatAnalytics) {
        return new OutGoingMessageManager(chatMessageRepository, smackUtils, chatConnectionStatus, chatMetricsAnalytics, chatAnalytics);
    }
}
