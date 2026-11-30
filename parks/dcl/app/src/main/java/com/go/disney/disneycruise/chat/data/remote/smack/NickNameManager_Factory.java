package com.go.disney.disneycruise.chat.data.remote.smack;

import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class NickNameManager_Factory implements Factory<NickNameManager> {
    private final Provider<ChatMarkerManager> chatMarkerManagerProvider;
    private final Provider<ChatMessageRepository> chatMessageRepositoryProvider;
    private final Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider;
    private final Provider<ContactRepository> contactRepositoryProvider;
    private final Provider<SmackUtils> smackUtilsProvider;

    private NickNameManager_Factory(Provider<ContactRepository> contactRepositoryProvider, Provider<SmackUtils> smackUtilsProvider, Provider<ChatMessageRepository> chatMessageRepositoryProvider, Provider<ChatMarkerManager> chatMarkerManagerProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        this.contactRepositoryProvider = contactRepositoryProvider;
        this.smackUtilsProvider = smackUtilsProvider;
        this.chatMessageRepositoryProvider = chatMessageRepositoryProvider;
        this.chatMarkerManagerProvider = chatMarkerManagerProvider;
        this.chatMetricsAnalyticsProvider = chatMetricsAnalyticsProvider;
    }

    @Override // javax.inject.Provider
    public NickNameManager get() {
        return newInstance(this.contactRepositoryProvider.get(), this.smackUtilsProvider.get(), this.chatMessageRepositoryProvider.get(), this.chatMarkerManagerProvider.get(), this.chatMetricsAnalyticsProvider.get());
    }

    public static NickNameManager_Factory create(Provider<ContactRepository> contactRepositoryProvider, Provider<SmackUtils> smackUtilsProvider, Provider<ChatMessageRepository> chatMessageRepositoryProvider, Provider<ChatMarkerManager> chatMarkerManagerProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        return new NickNameManager_Factory(contactRepositoryProvider, smackUtilsProvider, chatMessageRepositoryProvider, chatMarkerManagerProvider, chatMetricsAnalyticsProvider);
    }

    public static NickNameManager newInstance(ContactRepository contactRepository, SmackUtils smackUtils, ChatMessageRepository chatMessageRepository, ChatMarkerManager chatMarkerManager, ChatMetricsAnalytics chatMetricsAnalytics) {
        return new NickNameManager(contactRepository, smackUtils, chatMessageRepository, chatMarkerManager, chatMetricsAnalytics);
    }
}
