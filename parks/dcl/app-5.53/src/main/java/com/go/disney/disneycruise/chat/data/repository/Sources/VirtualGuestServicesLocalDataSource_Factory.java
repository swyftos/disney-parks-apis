package com.go.disney.disneycruise.chat.data.repository.Sources;

import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.database.ChatDatabase;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class VirtualGuestServicesLocalDataSource_Factory implements Factory<VirtualGuestServicesLocalDataSource> {
    private final Provider<ChatDatabase> chatDatabaseProvider;
    private final Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider;

    private VirtualGuestServicesLocalDataSource_Factory(Provider<ChatDatabase> chatDatabaseProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        this.chatDatabaseProvider = chatDatabaseProvider;
        this.chatMetricsAnalyticsProvider = chatMetricsAnalyticsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VirtualGuestServicesLocalDataSource m668get() {
        return newInstance((ChatDatabase) this.chatDatabaseProvider.get(), (ChatMetricsAnalytics) this.chatMetricsAnalyticsProvider.get());
    }

    public static VirtualGuestServicesLocalDataSource_Factory create(Provider<ChatDatabase> chatDatabaseProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        return new VirtualGuestServicesLocalDataSource_Factory(chatDatabaseProvider, chatMetricsAnalyticsProvider);
    }

    public static VirtualGuestServicesLocalDataSource newInstance(ChatDatabase chatDatabase, ChatMetricsAnalytics chatMetricsAnalytics) {
        return new VirtualGuestServicesLocalDataSource(chatDatabase, chatMetricsAnalytics);
    }
}
