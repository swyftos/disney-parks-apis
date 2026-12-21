package com.go.disney.disneycruise.chat.data.remote.smack;

import com.go.disney.disneycruise.chat.analytics.ChatAnalytics;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository;
import com.go.disney.disneycruise.chat.utils.ChatConnectionStatus;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OutGoingMessageManager m596get() {
        return newInstance((ChatMessageRepository) this.chatMessageRepositoryProvider.get(), (SmackUtils) this.smackUtilsProvider.get(), (ChatConnectionStatus) this.chatConnectionStatusProvider.get(), (ChatMetricsAnalytics) this.chatMetricsAnalyticsProvider.get(), (ChatAnalytics) this.chatAnalyticsProvider.get());
    }

    public static OutGoingMessageManager_Factory create(Provider<ChatMessageRepository> chatMessageRepositoryProvider, Provider<SmackUtils> smackUtilsProvider, Provider<ChatConnectionStatus> chatConnectionStatusProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider, Provider<ChatAnalytics> chatAnalyticsProvider) {
        return new OutGoingMessageManager_Factory(chatMessageRepositoryProvider, smackUtilsProvider, chatConnectionStatusProvider, chatMetricsAnalyticsProvider, chatAnalyticsProvider);
    }

    public static OutGoingMessageManager newInstance(ChatMessageRepository chatMessageRepository, SmackUtils smackUtils, ChatConnectionStatus chatConnectionStatus, ChatMetricsAnalytics chatMetricsAnalytics, ChatAnalytics chatAnalytics) {
        return new OutGoingMessageManager(chatMessageRepository, smackUtils, chatConnectionStatus, chatMetricsAnalytics, chatAnalytics);
    }
}
