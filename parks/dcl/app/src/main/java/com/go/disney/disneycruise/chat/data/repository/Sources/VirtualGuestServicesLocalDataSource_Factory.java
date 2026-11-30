package com.go.disney.disneycruise.chat.data.repository.Sources;

import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.database.ChatDatabase;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class VirtualGuestServicesLocalDataSource_Factory implements Factory<VirtualGuestServicesLocalDataSource> {
    private final Provider<ChatDatabase> chatDatabaseProvider;
    private final Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider;

    private VirtualGuestServicesLocalDataSource_Factory(Provider<ChatDatabase> chatDatabaseProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        this.chatDatabaseProvider = chatDatabaseProvider;
        this.chatMetricsAnalyticsProvider = chatMetricsAnalyticsProvider;
    }

    @Override // javax.inject.Provider
    public VirtualGuestServicesLocalDataSource get() {
        return newInstance(this.chatDatabaseProvider.get(), this.chatMetricsAnalyticsProvider.get());
    }

    public static VirtualGuestServicesLocalDataSource_Factory create(Provider<ChatDatabase> chatDatabaseProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        return new VirtualGuestServicesLocalDataSource_Factory(chatDatabaseProvider, chatMetricsAnalyticsProvider);
    }

    public static VirtualGuestServicesLocalDataSource newInstance(ChatDatabase chatDatabase, ChatMetricsAnalytics chatMetricsAnalytics) {
        return new VirtualGuestServicesLocalDataSource(chatDatabase, chatMetricsAnalytics);
    }
}
