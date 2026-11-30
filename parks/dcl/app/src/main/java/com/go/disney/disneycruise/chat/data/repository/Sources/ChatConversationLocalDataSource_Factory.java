package com.go.disney.disneycruise.chat.data.repository.Sources;

import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.database.ChatDatabase;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ChatConversationLocalDataSource_Factory implements Factory<ChatConversationLocalDataSource> {
    private final Provider<ChatDatabase> chatDatabaseProvider;
    private final Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider;

    private ChatConversationLocalDataSource_Factory(Provider<ChatDatabase> chatDatabaseProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        this.chatDatabaseProvider = chatDatabaseProvider;
        this.chatMetricsAnalyticsProvider = chatMetricsAnalyticsProvider;
    }

    @Override // javax.inject.Provider
    public ChatConversationLocalDataSource get() {
        return newInstance(this.chatDatabaseProvider.get(), this.chatMetricsAnalyticsProvider.get());
    }

    public static ChatConversationLocalDataSource_Factory create(Provider<ChatDatabase> chatDatabaseProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        return new ChatConversationLocalDataSource_Factory(chatDatabaseProvider, chatMetricsAnalyticsProvider);
    }

    public static ChatConversationLocalDataSource newInstance(ChatDatabase chatDatabase, ChatMetricsAnalytics chatMetricsAnalytics) {
        return new ChatConversationLocalDataSource(chatDatabase, chatMetricsAnalytics);
    }
}
