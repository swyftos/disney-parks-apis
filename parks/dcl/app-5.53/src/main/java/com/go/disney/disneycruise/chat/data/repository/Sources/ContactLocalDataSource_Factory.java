package com.go.disney.disneycruise.chat.data.repository.Sources;

import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.database.ChatDatabase;
import com.go.disney.disneycruise.chat.data.remote.UserDataValues;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ContactLocalDataSource_Factory implements Factory<ContactLocalDataSource> {
    private final Provider<ChatDatabase> chatDatabaseProvider;
    private final Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider;
    private final Provider<UserDataValues> userDataValuesProvider;

    private ContactLocalDataSource_Factory(Provider<ChatDatabase> chatDatabaseProvider, Provider<UserDataValues> userDataValuesProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        this.chatDatabaseProvider = chatDatabaseProvider;
        this.userDataValuesProvider = userDataValuesProvider;
        this.chatMetricsAnalyticsProvider = chatMetricsAnalyticsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ContactLocalDataSource m665get() {
        return newInstance((ChatDatabase) this.chatDatabaseProvider.get(), (UserDataValues) this.userDataValuesProvider.get(), (ChatMetricsAnalytics) this.chatMetricsAnalyticsProvider.get());
    }

    public static ContactLocalDataSource_Factory create(Provider<ChatDatabase> chatDatabaseProvider, Provider<UserDataValues> userDataValuesProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        return new ContactLocalDataSource_Factory(chatDatabaseProvider, userDataValuesProvider, chatMetricsAnalyticsProvider);
    }

    public static ContactLocalDataSource newInstance(ChatDatabase chatDatabase, UserDataValues userDataValues, ChatMetricsAnalytics chatMetricsAnalytics) {
        return new ContactLocalDataSource(chatDatabase, userDataValues, chatMetricsAnalytics);
    }
}
