package com.go.disney.disneycruise.chat.data.repository.Sources;

import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.database.ChatDatabase;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class WorkgroupQueueLocalDataSource_Factory implements Factory<WorkgroupQueueLocalDataSource> {
    private final Provider<ChatDatabase> chatDatabaseProvider;
    private final Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider;

    private WorkgroupQueueLocalDataSource_Factory(Provider<ChatDatabase> chatDatabaseProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        this.chatDatabaseProvider = chatDatabaseProvider;
        this.chatMetricsAnalyticsProvider = chatMetricsAnalyticsProvider;
    }

    @Override // javax.inject.Provider
    public WorkgroupQueueLocalDataSource get() {
        return newInstance(this.chatDatabaseProvider.get(), this.chatMetricsAnalyticsProvider.get());
    }

    public static WorkgroupQueueLocalDataSource_Factory create(Provider<ChatDatabase> chatDatabaseProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        return new WorkgroupQueueLocalDataSource_Factory(chatDatabaseProvider, chatMetricsAnalyticsProvider);
    }

    public static WorkgroupQueueLocalDataSource newInstance(ChatDatabase chatDatabase, ChatMetricsAnalytics chatMetricsAnalytics) {
        return new WorkgroupQueueLocalDataSource(chatDatabase, chatMetricsAnalytics);
    }
}
