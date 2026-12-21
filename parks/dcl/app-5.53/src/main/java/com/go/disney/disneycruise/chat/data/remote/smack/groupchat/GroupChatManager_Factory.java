package com.go.disney.disneycruise.chat.data.remote.smack.groupchat;

import android.content.res.Resources;
import com.go.disney.disneycruise.chat.analytics.ChatAnalytics;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.remote.smack.IncomingMessageManager;
import com.go.disney.disneycruise.chat.data.remote.smack.MessageRetrySystem;
import com.go.disney.disneycruise.chat.data.remote.smack.SmackUtils;
import com.go.disney.disneycruise.chat.data.repository.ChatConversationRepository;
import com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.chat.data.repository.DeskSelectionRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class GroupChatManager_Factory implements Factory<GroupChatManager> {
    private final Provider<ChatAnalytics> chatAnalyticsProvider;
    private final Provider<ChatConversationRepository> chatConversationRepositoryProvider;
    private final Provider<ChatMessageRepository> chatMessageRepositoryProvider;
    private final Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider;
    private final Provider<ContactRepository> contactRepositoryProvider;
    private final Provider<DeskSelectionRepository> deskSelectionRepositoryProvider;
    private final Provider<IncomingMessageManager> incomingMessageManagerProvider;
    private final Provider<MessageRetrySystem> messageRetrySystemProvider;
    private final Provider<Resources> resourcesProvider;
    private final Provider<SmackGroupChatHelper> smackGroupChatHelperProvider;
    private final Provider<SmackUtils> smackUtilsProvider;

    private GroupChatManager_Factory(Provider<SmackGroupChatHelper> smackGroupChatHelperProvider, Provider<IncomingMessageManager> incomingMessageManagerProvider, Provider<ChatMessageRepository> chatMessageRepositoryProvider, Provider<ContactRepository> contactRepositoryProvider, Provider<Resources> resourcesProvider, Provider<SmackUtils> smackUtilsProvider, Provider<ChatConversationRepository> chatConversationRepositoryProvider, Provider<DeskSelectionRepository> deskSelectionRepositoryProvider, Provider<MessageRetrySystem> messageRetrySystemProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider, Provider<ChatAnalytics> chatAnalyticsProvider) {
        this.smackGroupChatHelperProvider = smackGroupChatHelperProvider;
        this.incomingMessageManagerProvider = incomingMessageManagerProvider;
        this.chatMessageRepositoryProvider = chatMessageRepositoryProvider;
        this.contactRepositoryProvider = contactRepositoryProvider;
        this.resourcesProvider = resourcesProvider;
        this.smackUtilsProvider = smackUtilsProvider;
        this.chatConversationRepositoryProvider = chatConversationRepositoryProvider;
        this.deskSelectionRepositoryProvider = deskSelectionRepositoryProvider;
        this.messageRetrySystemProvider = messageRetrySystemProvider;
        this.chatMetricsAnalyticsProvider = chatMetricsAnalyticsProvider;
        this.chatAnalyticsProvider = chatAnalyticsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GroupChatManager m603get() {
        return newInstance((SmackGroupChatHelper) this.smackGroupChatHelperProvider.get(), (IncomingMessageManager) this.incomingMessageManagerProvider.get(), (ChatMessageRepository) this.chatMessageRepositoryProvider.get(), (ContactRepository) this.contactRepositoryProvider.get(), (Resources) this.resourcesProvider.get(), (SmackUtils) this.smackUtilsProvider.get(), (ChatConversationRepository) this.chatConversationRepositoryProvider.get(), (DeskSelectionRepository) this.deskSelectionRepositoryProvider.get(), (MessageRetrySystem) this.messageRetrySystemProvider.get(), (ChatMetricsAnalytics) this.chatMetricsAnalyticsProvider.get(), (ChatAnalytics) this.chatAnalyticsProvider.get());
    }

    public static GroupChatManager_Factory create(Provider<SmackGroupChatHelper> smackGroupChatHelperProvider, Provider<IncomingMessageManager> incomingMessageManagerProvider, Provider<ChatMessageRepository> chatMessageRepositoryProvider, Provider<ContactRepository> contactRepositoryProvider, Provider<Resources> resourcesProvider, Provider<SmackUtils> smackUtilsProvider, Provider<ChatConversationRepository> chatConversationRepositoryProvider, Provider<DeskSelectionRepository> deskSelectionRepositoryProvider, Provider<MessageRetrySystem> messageRetrySystemProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider, Provider<ChatAnalytics> chatAnalyticsProvider) {
        return new GroupChatManager_Factory(smackGroupChatHelperProvider, incomingMessageManagerProvider, chatMessageRepositoryProvider, contactRepositoryProvider, resourcesProvider, smackUtilsProvider, chatConversationRepositoryProvider, deskSelectionRepositoryProvider, messageRetrySystemProvider, chatMetricsAnalyticsProvider, chatAnalyticsProvider);
    }

    public static GroupChatManager newInstance(SmackGroupChatHelper smackGroupChatHelper, IncomingMessageManager incomingMessageManager, ChatMessageRepository chatMessageRepository, ContactRepository contactRepository, Resources resources, SmackUtils smackUtils, ChatConversationRepository chatConversationRepository, DeskSelectionRepository deskSelectionRepository, MessageRetrySystem messageRetrySystem, ChatMetricsAnalytics chatMetricsAnalytics, ChatAnalytics chatAnalytics) {
        return new GroupChatManager(smackGroupChatHelper, incomingMessageManager, chatMessageRepository, contactRepository, resources, smackUtils, chatConversationRepository, deskSelectionRepository, messageRetrySystem, chatMetricsAnalytics, chatAnalytics);
    }
}
