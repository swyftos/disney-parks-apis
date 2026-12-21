package com.go.disney.disneycruise.chat.presentation.viewmodels;

import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.remote.UserDataValues;
import com.go.disney.disneycruise.chat.data.remote.smack.ChatMarkerManager;
import com.go.disney.disneycruise.chat.data.remote.smack.ChatMessagesStateManager;
import com.go.disney.disneycruise.chat.data.remote.smack.OutGoingMessageManager;
import com.go.disney.disneycruise.chat.data.remote.smack.RosterManager;
import com.go.disney.disneycruise.chat.data.remote.smack.groupchat.GroupChatManager;
import com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.chat.domain.ConversationUseCasesImpl;
import com.go.disney.disneycruise.chat.presentation.ui.notifications.ChatNotificationsManager;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ChatViewModelFactory_Factory implements Factory<ChatViewModelFactory> {
    private final Provider<ChatMarkerManager> chatMarkerManagerProvider;
    private final Provider<ChatMessageRepository> chatMessageRepositoryProvider;
    private final Provider<ChatMessagesStateManager> chatMessagesStateManagerProvider;
    private final Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider;
    private final Provider<ChatNotificationsManager> chatNotificationsManagerProvider;
    private final Provider<ContactRepository> contactRepositoryProvider;
    private final Provider<ConversationUseCasesImpl> conversationUseCasesProvider;
    private final Provider<GroupChatManager> groupChatManagerProvider;
    private final Provider<OutGoingMessageManager> outGoingMessageManagerProvider;
    private final Provider<RemoteConfig> remoteConfigProvider;
    private final Provider<RosterManager> rosterManagerProvider;
    private final Provider<UserDataValues> userDataValuesProvider;

    private ChatViewModelFactory_Factory(Provider<ChatMessageRepository> chatMessageRepositoryProvider, Provider<ContactRepository> contactRepositoryProvider, Provider<OutGoingMessageManager> outGoingMessageManagerProvider, Provider<GroupChatManager> groupChatManagerProvider, Provider<RosterManager> rosterManagerProvider, Provider<ChatMarkerManager> chatMarkerManagerProvider, Provider<RemoteConfig> remoteConfigProvider, Provider<ChatMessagesStateManager> chatMessagesStateManagerProvider, Provider<ChatNotificationsManager> chatNotificationsManagerProvider, Provider<ConversationUseCasesImpl> conversationUseCasesProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider, Provider<UserDataValues> userDataValuesProvider) {
        this.chatMessageRepositoryProvider = chatMessageRepositoryProvider;
        this.contactRepositoryProvider = contactRepositoryProvider;
        this.outGoingMessageManagerProvider = outGoingMessageManagerProvider;
        this.groupChatManagerProvider = groupChatManagerProvider;
        this.rosterManagerProvider = rosterManagerProvider;
        this.chatMarkerManagerProvider = chatMarkerManagerProvider;
        this.remoteConfigProvider = remoteConfigProvider;
        this.chatMessagesStateManagerProvider = chatMessagesStateManagerProvider;
        this.chatNotificationsManagerProvider = chatNotificationsManagerProvider;
        this.conversationUseCasesProvider = conversationUseCasesProvider;
        this.chatMetricsAnalyticsProvider = chatMetricsAnalyticsProvider;
        this.userDataValuesProvider = userDataValuesProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ChatViewModelFactory m837get() {
        return newInstance((ChatMessageRepository) this.chatMessageRepositoryProvider.get(), (ContactRepository) this.contactRepositoryProvider.get(), (OutGoingMessageManager) this.outGoingMessageManagerProvider.get(), (GroupChatManager) this.groupChatManagerProvider.get(), (RosterManager) this.rosterManagerProvider.get(), (ChatMarkerManager) this.chatMarkerManagerProvider.get(), (RemoteConfig) this.remoteConfigProvider.get(), (ChatMessagesStateManager) this.chatMessagesStateManagerProvider.get(), (ChatNotificationsManager) this.chatNotificationsManagerProvider.get(), (ConversationUseCasesImpl) this.conversationUseCasesProvider.get(), (ChatMetricsAnalytics) this.chatMetricsAnalyticsProvider.get(), (UserDataValues) this.userDataValuesProvider.get());
    }

    public static ChatViewModelFactory_Factory create(Provider<ChatMessageRepository> chatMessageRepositoryProvider, Provider<ContactRepository> contactRepositoryProvider, Provider<OutGoingMessageManager> outGoingMessageManagerProvider, Provider<GroupChatManager> groupChatManagerProvider, Provider<RosterManager> rosterManagerProvider, Provider<ChatMarkerManager> chatMarkerManagerProvider, Provider<RemoteConfig> remoteConfigProvider, Provider<ChatMessagesStateManager> chatMessagesStateManagerProvider, Provider<ChatNotificationsManager> chatNotificationsManagerProvider, Provider<ConversationUseCasesImpl> conversationUseCasesProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider, Provider<UserDataValues> userDataValuesProvider) {
        return new ChatViewModelFactory_Factory(chatMessageRepositoryProvider, contactRepositoryProvider, outGoingMessageManagerProvider, groupChatManagerProvider, rosterManagerProvider, chatMarkerManagerProvider, remoteConfigProvider, chatMessagesStateManagerProvider, chatNotificationsManagerProvider, conversationUseCasesProvider, chatMetricsAnalyticsProvider, userDataValuesProvider);
    }

    public static ChatViewModelFactory newInstance(ChatMessageRepository chatMessageRepository, ContactRepository contactRepository, OutGoingMessageManager outGoingMessageManager, GroupChatManager groupChatManager, RosterManager rosterManager, ChatMarkerManager chatMarkerManager, RemoteConfig remoteConfig, ChatMessagesStateManager chatMessagesStateManager, ChatNotificationsManager chatNotificationsManager, ConversationUseCasesImpl conversationUseCases, ChatMetricsAnalytics chatMetricsAnalytics, UserDataValues userDataValues) {
        return new ChatViewModelFactory(chatMessageRepository, contactRepository, outGoingMessageManager, groupChatManager, rosterManager, chatMarkerManager, remoteConfig, chatMessagesStateManager, chatNotificationsManager, conversationUseCases, chatMetricsAnalytics, userDataValues);
    }
}
