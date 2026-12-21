package com.go.disney.disneycruise.chat.data.remote.smack;

import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NickNameManager m595get() {
        return newInstance((ContactRepository) this.contactRepositoryProvider.get(), (SmackUtils) this.smackUtilsProvider.get(), (ChatMessageRepository) this.chatMessageRepositoryProvider.get(), (ChatMarkerManager) this.chatMarkerManagerProvider.get(), (ChatMetricsAnalytics) this.chatMetricsAnalyticsProvider.get());
    }

    public static NickNameManager_Factory create(Provider<ContactRepository> contactRepositoryProvider, Provider<SmackUtils> smackUtilsProvider, Provider<ChatMessageRepository> chatMessageRepositoryProvider, Provider<ChatMarkerManager> chatMarkerManagerProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        return new NickNameManager_Factory(contactRepositoryProvider, smackUtilsProvider, chatMessageRepositoryProvider, chatMarkerManagerProvider, chatMetricsAnalyticsProvider);
    }

    public static NickNameManager newInstance(ContactRepository contactRepository, SmackUtils smackUtils, ChatMessageRepository chatMessageRepository, ChatMarkerManager chatMarkerManager, ChatMetricsAnalytics chatMetricsAnalytics) {
        return new NickNameManager(contactRepository, smackUtils, chatMessageRepository, chatMarkerManager, chatMetricsAnalytics);
    }
}
