package com.go.disney.disneycruise.chat.presentation.viewmodels;

import androidx.lifecycle.ViewModelProvider;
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
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ChatViewModelFactory implements ViewModelProvider.Factory {
    private final ChatMarkerManager chatMarkerManager;
    private final ChatMessageRepository chatMessageRepository;
    private final ChatMessagesStateManager chatMessagesStateManager;
    private final ChatMetricsAnalytics chatMetricsAnalytics;
    private final ChatNotificationsManager chatNotificationsManager;
    private final ContactRepository contactRepository;
    private final ConversationUseCasesImpl conversationUseCases;
    private final GroupChatManager groupChatManager;
    private final OutGoingMessageManager outGoingMessageManager;
    private final RemoteConfig remoteConfig;
    private final RosterManager rosterManager;
    private final UserDataValues userDataValues;

    @Inject
    public ChatViewModelFactory(ChatMessageRepository chatMessageRepository, ContactRepository contactRepository, OutGoingMessageManager outGoingMessageManager, GroupChatManager groupChatManager, RosterManager rosterManager, ChatMarkerManager chatMarkerManager, RemoteConfig remoteConfig, ChatMessagesStateManager chatMessagesStateManager, ChatNotificationsManager chatNotificationsManager, ConversationUseCasesImpl conversationUseCases, ChatMetricsAnalytics chatMetricsAnalytics, UserDataValues userDataValues) {
        this.chatMessageRepository = chatMessageRepository;
        this.contactRepository = contactRepository;
        this.outGoingMessageManager = outGoingMessageManager;
        this.groupChatManager = groupChatManager;
        this.rosterManager = rosterManager;
        this.chatMarkerManager = chatMarkerManager;
        this.remoteConfig = remoteConfig;
        this.chatMessagesStateManager = chatMessagesStateManager;
        this.chatNotificationsManager = chatNotificationsManager;
        this.conversationUseCases = conversationUseCases;
        this.chatMetricsAnalytics = chatMetricsAnalytics;
        this.userDataValues = userDataValues;
    }

    public ChatViewModel create(Class modelClass) {
        if (ChatViewModel.class.isAssignableFrom(modelClass)) {
            return new ChatViewModel(this.chatMessageRepository, this.contactRepository, this.outGoingMessageManager, this.groupChatManager, this.rosterManager, this.chatMarkerManager, this.remoteConfig, this.chatMessagesStateManager, this.chatNotificationsManager, this.conversationUseCases, this.chatMetricsAnalytics, this.userDataValues);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
