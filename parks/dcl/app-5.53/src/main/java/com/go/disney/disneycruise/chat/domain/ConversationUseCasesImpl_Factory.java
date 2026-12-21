package com.go.disney.disneycruise.chat.domain;

import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.remote.smack.SmackUtils;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ConversationUseCasesImpl_Factory implements Factory<ConversationUseCasesImpl> {
    private final Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider;
    private final Provider<ContactRepository> contactRepositoryProvider;
    private final Provider<SmackUtils> smackUtilsProvider;

    private ConversationUseCasesImpl_Factory(Provider<ContactRepository> contactRepositoryProvider, Provider<SmackUtils> smackUtilsProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        this.contactRepositoryProvider = contactRepositoryProvider;
        this.smackUtilsProvider = smackUtilsProvider;
        this.chatMetricsAnalyticsProvider = chatMetricsAnalyticsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ConversationUseCasesImpl m715get() {
        return newInstance((ContactRepository) this.contactRepositoryProvider.get(), (SmackUtils) this.smackUtilsProvider.get(), (ChatMetricsAnalytics) this.chatMetricsAnalyticsProvider.get());
    }

    public static ConversationUseCasesImpl_Factory create(Provider<ContactRepository> contactRepositoryProvider, Provider<SmackUtils> smackUtilsProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        return new ConversationUseCasesImpl_Factory(contactRepositoryProvider, smackUtilsProvider, chatMetricsAnalyticsProvider);
    }

    public static ConversationUseCasesImpl newInstance(ContactRepository contactRepository, SmackUtils smackUtils, ChatMetricsAnalytics chatMetricsAnalytics) {
        return new ConversationUseCasesImpl(contactRepository, smackUtils, chatMetricsAnalytics);
    }
}
