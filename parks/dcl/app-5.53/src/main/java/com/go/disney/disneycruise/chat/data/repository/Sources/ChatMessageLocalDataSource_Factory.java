package com.go.disney.disneycruise.chat.data.repository.Sources;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.database.ChatDatabase;
import com.go.disney.disneycruise.chat.data.remote.smack.SmackUtils;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ChatMessageLocalDataSource m652get() {
        return newInstance((GuestData) this.guestDataProvider.get(), (ChatDatabase) this.chatDatabaseProvider.get(), (SmackUtils) this.smackUtilsProvider.get(), (ChatMetricsAnalytics) this.chatMetricsAnalyticsProvider.get());
    }

    public static ChatMessageLocalDataSource_Factory create(Provider<GuestData> guestDataProvider, Provider<ChatDatabase> chatDatabaseProvider, Provider<SmackUtils> smackUtilsProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        return new ChatMessageLocalDataSource_Factory(guestDataProvider, chatDatabaseProvider, smackUtilsProvider, chatMetricsAnalyticsProvider);
    }

    public static ChatMessageLocalDataSource newInstance(GuestData guestData, ChatDatabase chatDatabase, SmackUtils smackUtils, ChatMetricsAnalytics chatMetricsAnalytics) {
        return new ChatMessageLocalDataSource(guestData, chatDatabase, smackUtils, chatMetricsAnalytics);
    }
}
