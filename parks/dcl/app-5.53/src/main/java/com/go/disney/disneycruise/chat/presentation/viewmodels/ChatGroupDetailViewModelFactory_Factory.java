package com.go.disney.disneycruise.chat.presentation.viewmodels;

import android.app.Application;
import com.go.disney.disneycruise.chat.analytics.ChatGroupContactDetailsAnalytics;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.remote.smack.groupchat.GroupChatManager;
import com.go.disney.disneycruise.chat.data.repository.ChatConversationRepository;
import com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ChatGroupDetailViewModelFactory_Factory implements Factory<ChatGroupDetailViewModelFactory> {
    private final Provider<Application> applicationProvider;
    private final Provider<ChatConversationRepository> chatConversationRepositoryProvider;
    private final Provider<ChatGroupContactDetailsAnalytics> chatGroupContactDetailsAnalyticsProvider;
    private final Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider;
    private final Provider<ContactRepository> contactRepositoryProvider;
    private final Provider<GroupChatManager> groupChatManagerProvider;
    private final Provider<ChatMessageRepository> messageRepositoryProvider;
    private final Provider<ShipConnectivityLiveData> shipConnectivityLiveDataProvider;

    private ChatGroupDetailViewModelFactory_Factory(Provider<Application> applicationProvider, Provider<ContactRepository> contactRepositoryProvider, Provider<ChatMessageRepository> messageRepositoryProvider, Provider<ChatConversationRepository> chatConversationRepositoryProvider, Provider<GroupChatManager> groupChatManagerProvider, Provider<ShipConnectivityLiveData> shipConnectivityLiveDataProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider, Provider<ChatGroupContactDetailsAnalytics> chatGroupContactDetailsAnalyticsProvider) {
        this.applicationProvider = applicationProvider;
        this.contactRepositoryProvider = contactRepositoryProvider;
        this.messageRepositoryProvider = messageRepositoryProvider;
        this.chatConversationRepositoryProvider = chatConversationRepositoryProvider;
        this.groupChatManagerProvider = groupChatManagerProvider;
        this.shipConnectivityLiveDataProvider = shipConnectivityLiveDataProvider;
        this.chatMetricsAnalyticsProvider = chatMetricsAnalyticsProvider;
        this.chatGroupContactDetailsAnalyticsProvider = chatGroupContactDetailsAnalyticsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ChatGroupDetailViewModelFactory m826get() {
        return newInstance((Application) this.applicationProvider.get(), (ContactRepository) this.contactRepositoryProvider.get(), (ChatMessageRepository) this.messageRepositoryProvider.get(), (ChatConversationRepository) this.chatConversationRepositoryProvider.get(), (GroupChatManager) this.groupChatManagerProvider.get(), (ShipConnectivityLiveData) this.shipConnectivityLiveDataProvider.get(), (ChatMetricsAnalytics) this.chatMetricsAnalyticsProvider.get(), (ChatGroupContactDetailsAnalytics) this.chatGroupContactDetailsAnalyticsProvider.get());
    }

    public static ChatGroupDetailViewModelFactory_Factory create(Provider<Application> applicationProvider, Provider<ContactRepository> contactRepositoryProvider, Provider<ChatMessageRepository> messageRepositoryProvider, Provider<ChatConversationRepository> chatConversationRepositoryProvider, Provider<GroupChatManager> groupChatManagerProvider, Provider<ShipConnectivityLiveData> shipConnectivityLiveDataProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider, Provider<ChatGroupContactDetailsAnalytics> chatGroupContactDetailsAnalyticsProvider) {
        return new ChatGroupDetailViewModelFactory_Factory(applicationProvider, contactRepositoryProvider, messageRepositoryProvider, chatConversationRepositoryProvider, groupChatManagerProvider, shipConnectivityLiveDataProvider, chatMetricsAnalyticsProvider, chatGroupContactDetailsAnalyticsProvider);
    }

    public static ChatGroupDetailViewModelFactory newInstance(Application application, ContactRepository contactRepository, ChatMessageRepository messageRepository, ChatConversationRepository chatConversationRepository, GroupChatManager groupChatManager, ShipConnectivityLiveData shipConnectivityLiveData, ChatMetricsAnalytics chatMetricsAnalytics, ChatGroupContactDetailsAnalytics chatGroupContactDetailsAnalytics) {
        return new ChatGroupDetailViewModelFactory(application, contactRepository, messageRepository, chatConversationRepository, groupChatManager, shipConnectivityLiveData, chatMetricsAnalytics, chatGroupContactDetailsAnalytics);
    }
}
