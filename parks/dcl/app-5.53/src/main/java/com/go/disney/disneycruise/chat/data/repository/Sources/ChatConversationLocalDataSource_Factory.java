package com.go.disney.disneycruise.chat.data.repository.Sources;

import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.database.ChatDatabase;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ChatConversationLocalDataSource_Factory implements Factory<ChatConversationLocalDataSource> {
    private final Provider<ChatDatabase> chatDatabaseProvider;
    private final Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider;

    private ChatConversationLocalDataSource_Factory(Provider<ChatDatabase> chatDatabaseProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        this.chatDatabaseProvider = chatDatabaseProvider;
        this.chatMetricsAnalyticsProvider = chatMetricsAnalyticsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ChatConversationLocalDataSource m633get() {
        return newInstance((ChatDatabase) this.chatDatabaseProvider.get(), (ChatMetricsAnalytics) this.chatMetricsAnalyticsProvider.get());
    }

    public static ChatConversationLocalDataSource_Factory create(Provider<ChatDatabase> chatDatabaseProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        return new ChatConversationLocalDataSource_Factory(chatDatabaseProvider, chatMetricsAnalyticsProvider);
    }

    public static ChatConversationLocalDataSource newInstance(ChatDatabase chatDatabase, ChatMetricsAnalytics chatMetricsAnalytics) {
        return new ChatConversationLocalDataSource(chatDatabase, chatMetricsAnalytics);
    }
}
