package com.go.disney.disneycruise.chat.data.repository.Sources;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.database.ChatDatabase;
import com.go.disney.disneycruise.chat.data.remote.smack.SmackUtils;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ChatMessageLocalDataSource_Factory implements Factory<ChatMessageLocalDataSource> {
    private final Provider<ChatDatabase> chatDatabaseProvider;
    private final Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider;
    private final Provider<GuestData> guestDataProvider;
    private final Provider<SmackUtils> smackUtilsProvider;

    private ChatMessageLocalDataSource_Factory(Provider<GuestData> guestDataProvider, Provider<ChatDatabase> chatDatabaseProvider, Provider<SmackUtils> smackUtilsProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        this.guestDataProvider = guestDataProvider;
        this.chatDatabaseProvider = chatDatabaseProvider;
        this.smackUtilsProvider = smackUtilsProvider;
        this.chatMetricsAnalyticsProvider = chatMetricsAnalyticsProvider;
    }

    @Override // javax.inject.Provider
    public ChatMessageLocalDataSource get() {
        return newInstance(this.guestDataProvider.get(), this.chatDatabaseProvider.get(), this.smackUtilsProvider.get(), this.chatMetricsAnalyticsProvider.get());
    }

    public static ChatMessageLocalDataSource_Factory create(Provider<GuestData> guestDataProvider, Provider<ChatDatabase> chatDatabaseProvider, Provider<SmackUtils> smackUtilsProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        return new ChatMessageLocalDataSource_Factory(guestDataProvider, chatDatabaseProvider, smackUtilsProvider, chatMetricsAnalyticsProvider);
    }

    public static ChatMessageLocalDataSource newInstance(GuestData guestData, ChatDatabase chatDatabase, SmackUtils smackUtils, ChatMetricsAnalytics chatMetricsAnalytics) {
        return new ChatMessageLocalDataSource(guestData, chatDatabase, smackUtils, chatMetricsAnalytics);
    }
}
