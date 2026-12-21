package com.go.disney.disneycruise.chat.data.repository.Sources;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.database.ChatDatabase;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ChatInboxLocalDataSource_Factory implements Factory<ChatInboxLocalDataSource> {
    private final Provider<ChatDatabase> chatDatabaseProvider;
    private final Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider;
    private final Provider<GuestData> guestDataProvider;

    private ChatInboxLocalDataSource_Factory(Provider<GuestData> guestDataProvider, Provider<ChatDatabase> chatDatabaseProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        this.guestDataProvider = guestDataProvider;
        this.chatDatabaseProvider = chatDatabaseProvider;
        this.chatMetricsAnalyticsProvider = chatMetricsAnalyticsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ChatInboxLocalDataSource m636get() {
        return newInstance((GuestData) this.guestDataProvider.get(), (ChatDatabase) this.chatDatabaseProvider.get(), (ChatMetricsAnalytics) this.chatMetricsAnalyticsProvider.get());
    }

    public static ChatInboxLocalDataSource_Factory create(Provider<GuestData> guestDataProvider, Provider<ChatDatabase> chatDatabaseProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        return new ChatInboxLocalDataSource_Factory(guestDataProvider, chatDatabaseProvider, chatMetricsAnalyticsProvider);
    }

    public static ChatInboxLocalDataSource newInstance(GuestData guestData, ChatDatabase chatDatabase, ChatMetricsAnalytics chatMetricsAnalytics) {
        return new ChatInboxLocalDataSource(guestData, chatDatabase, chatMetricsAnalytics);
    }
}
