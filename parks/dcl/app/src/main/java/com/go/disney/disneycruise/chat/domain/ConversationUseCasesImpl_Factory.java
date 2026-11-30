package com.go.disney.disneycruise.chat.domain;

import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.remote.smack.SmackUtils;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ConversationUseCasesImpl_Factory implements Factory<ConversationUseCasesImpl> {
    private final Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider;
    private final Provider<ContactRepository> contactRepositoryProvider;
    private final Provider<SmackUtils> smackUtilsProvider;

    private ConversationUseCasesImpl_Factory(Provider<ContactRepository> contactRepositoryProvider, Provider<SmackUtils> smackUtilsProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        this.contactRepositoryProvider = contactRepositoryProvider;
        this.smackUtilsProvider = smackUtilsProvider;
        this.chatMetricsAnalyticsProvider = chatMetricsAnalyticsProvider;
    }

    @Override // javax.inject.Provider
    public ConversationUseCasesImpl get() {
        return newInstance(this.contactRepositoryProvider.get(), this.smackUtilsProvider.get(), this.chatMetricsAnalyticsProvider.get());
    }

    public static ConversationUseCasesImpl_Factory create(Provider<ContactRepository> contactRepositoryProvider, Provider<SmackUtils> smackUtilsProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        return new ConversationUseCasesImpl_Factory(contactRepositoryProvider, smackUtilsProvider, chatMetricsAnalyticsProvider);
    }

    public static ConversationUseCasesImpl newInstance(ContactRepository contactRepository, SmackUtils smackUtils, ChatMetricsAnalytics chatMetricsAnalytics) {
        return new ConversationUseCasesImpl(contactRepository, smackUtils, chatMetricsAnalytics);
    }
}
