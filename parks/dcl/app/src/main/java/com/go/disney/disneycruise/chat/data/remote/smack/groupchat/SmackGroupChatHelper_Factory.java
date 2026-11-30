package com.go.disney.disneycruise.chat.data.remote.smack.groupchat;

import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.remote.smack.SmackUtils;
import com.go.disney.disneycruise.chat.data.remote.smack.providers.SmackConfigValues;
import com.go.disney.disneycruise.chat.data.repository.ChatConversationRepository;
import com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository;
import com.go.disney.disneycruise.chat.data.repository.WorkgroupQueueRepository;
import com.go.disney.disneycruise.chat.utils.ChatConnectionStatus;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class SmackGroupChatHelper_Factory implements Factory<SmackGroupChatHelper> {
    private final Provider<ChatConnectionStatus> chatConnectionStatusProvider;
    private final Provider<ChatConversationRepository> chatConversationRepositoryProvider;
    private final Provider<ChatMessageRepository> chatMessageRepositoryProvider;
    private final Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider;
    private final Provider<SmackConfigValues> smackConfigValuesProvider;
    private final Provider<SmackUtils> smackUtilsProvider;
    private final Provider<WorkgroupQueueRepository> workgroupQueueRepositoryProvider;

    private SmackGroupChatHelper_Factory(Provider<SmackConfigValues> smackConfigValuesProvider, Provider<SmackUtils> smackUtilsProvider, Provider<ChatConnectionStatus> chatConnectionStatusProvider, Provider<ChatMessageRepository> chatMessageRepositoryProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider, Provider<ChatConversationRepository> chatConversationRepositoryProvider, Provider<WorkgroupQueueRepository> workgroupQueueRepositoryProvider) {
        this.smackConfigValuesProvider = smackConfigValuesProvider;
        this.smackUtilsProvider = smackUtilsProvider;
        this.chatConnectionStatusProvider = chatConnectionStatusProvider;
        this.chatMessageRepositoryProvider = chatMessageRepositoryProvider;
        this.chatMetricsAnalyticsProvider = chatMetricsAnalyticsProvider;
        this.chatConversationRepositoryProvider = chatConversationRepositoryProvider;
        this.workgroupQueueRepositoryProvider = workgroupQueueRepositoryProvider;
    }

    @Override // javax.inject.Provider
    public SmackGroupChatHelper get() {
        return newInstance(this.smackConfigValuesProvider.get(), this.smackUtilsProvider.get(), this.chatConnectionStatusProvider.get(), this.chatMessageRepositoryProvider.get(), this.chatMetricsAnalyticsProvider.get(), this.chatConversationRepositoryProvider.get(), this.workgroupQueueRepositoryProvider.get());
    }

    public static SmackGroupChatHelper_Factory create(Provider<SmackConfigValues> smackConfigValuesProvider, Provider<SmackUtils> smackUtilsProvider, Provider<ChatConnectionStatus> chatConnectionStatusProvider, Provider<ChatMessageRepository> chatMessageRepositoryProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider, Provider<ChatConversationRepository> chatConversationRepositoryProvider, Provider<WorkgroupQueueRepository> workgroupQueueRepositoryProvider) {
        return new SmackGroupChatHelper_Factory(smackConfigValuesProvider, smackUtilsProvider, chatConnectionStatusProvider, chatMessageRepositoryProvider, chatMetricsAnalyticsProvider, chatConversationRepositoryProvider, workgroupQueueRepositoryProvider);
    }

    public static SmackGroupChatHelper newInstance(SmackConfigValues smackConfigValues, SmackUtils smackUtils, ChatConnectionStatus chatConnectionStatus, ChatMessageRepository chatMessageRepository, ChatMetricsAnalytics chatMetricsAnalytics, ChatConversationRepository chatConversationRepository, WorkgroupQueueRepository workgroupQueueRepository) {
        return new SmackGroupChatHelper(smackConfigValues, smackUtils, chatConnectionStatus, chatMessageRepository, chatMetricsAnalytics, chatConversationRepository, workgroupQueueRepository);
    }
}
