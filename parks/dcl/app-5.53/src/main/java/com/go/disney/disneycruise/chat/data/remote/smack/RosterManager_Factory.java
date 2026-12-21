package com.go.disney.disneycruise.chat.data.remote.smack;

import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.chat.utils.ChatConnectionStatus;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class RosterManager_Factory implements Factory<RosterManager> {
    private final Provider<ChatConnectionStatus> chatConnectionStatusProvider;
    private final Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider;
    private final Provider<ContactRepository> contactRepositoryProvider;
    private final Provider<MessageRetrySystem> messageRetrySystemProvider;
    private final Provider<SmackUtils> smackUtilsProvider;

    private RosterManager_Factory(Provider<ContactRepository> contactRepositoryProvider, Provider<SmackUtils> smackUtilsProvider, Provider<ChatConnectionStatus> chatConnectionStatusProvider, Provider<MessageRetrySystem> messageRetrySystemProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        this.contactRepositoryProvider = contactRepositoryProvider;
        this.smackUtilsProvider = smackUtilsProvider;
        this.chatConnectionStatusProvider = chatConnectionStatusProvider;
        this.messageRetrySystemProvider = messageRetrySystemProvider;
        this.chatMetricsAnalyticsProvider = chatMetricsAnalyticsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RosterManager m598get() {
        return newInstance((ContactRepository) this.contactRepositoryProvider.get(), (SmackUtils) this.smackUtilsProvider.get(), (ChatConnectionStatus) this.chatConnectionStatusProvider.get(), (MessageRetrySystem) this.messageRetrySystemProvider.get(), (ChatMetricsAnalytics) this.chatMetricsAnalyticsProvider.get());
    }

    public static RosterManager_Factory create(Provider<ContactRepository> contactRepositoryProvider, Provider<SmackUtils> smackUtilsProvider, Provider<ChatConnectionStatus> chatConnectionStatusProvider, Provider<MessageRetrySystem> messageRetrySystemProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        return new RosterManager_Factory(contactRepositoryProvider, smackUtilsProvider, chatConnectionStatusProvider, messageRetrySystemProvider, chatMetricsAnalyticsProvider);
    }

    public static RosterManager newInstance(ContactRepository contactRepository, SmackUtils smackUtils, ChatConnectionStatus chatConnectionStatus, MessageRetrySystem messageRetrySystem, ChatMetricsAnalytics chatMetricsAnalytics) {
        return new RosterManager(contactRepository, smackUtils, chatConnectionStatus, messageRetrySystem, chatMetricsAnalytics);
    }
}
