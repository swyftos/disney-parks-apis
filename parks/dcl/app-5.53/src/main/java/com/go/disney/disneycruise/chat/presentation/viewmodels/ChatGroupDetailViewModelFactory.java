package com.go.disney.disneycruise.chat.presentation.viewmodels;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.go.disney.disneycruise.chat.analytics.ChatGroupContactDetailsAnalytics;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.remote.smack.groupchat.GroupChatManager;
import com.go.disney.disneycruise.chat.data.repository.ChatConversationRepository;
import com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ChatGroupDetailViewModelFactory implements ViewModelProvider.Factory {
    private final Application application;
    private final ChatConversationRepository chatConversationRepository;
    private final ChatGroupContactDetailsAnalytics chatGroupContactDetailsAnalytics;
    private final ChatMetricsAnalytics chatMetricsAnalytics;
    private final ContactRepository contactRepository;
    private final GroupChatManager groupChatManager;
    private final ChatMessageRepository messageRepository;
    private final ShipConnectivityLiveData shipConnectivityLiveData;

    @Inject
    public ChatGroupDetailViewModelFactory(Application application, ContactRepository contactRepository, ChatMessageRepository messageRepository, ChatConversationRepository chatConversationRepository, GroupChatManager groupChatManager, ShipConnectivityLiveData shipConnectivityLiveData, ChatMetricsAnalytics chatMetricsAnalytics, ChatGroupContactDetailsAnalytics chatGroupContactDetailsAnalytics) {
        this.contactRepository = contactRepository;
        this.messageRepository = messageRepository;
        this.chatConversationRepository = chatConversationRepository;
        this.groupChatManager = groupChatManager;
        this.shipConnectivityLiveData = shipConnectivityLiveData;
        this.application = application;
        this.chatMetricsAnalytics = chatMetricsAnalytics;
        this.chatGroupContactDetailsAnalytics = chatGroupContactDetailsAnalytics;
    }

    public <T extends ViewModel> T create(Class<T> modelClass) {
        if (modelClass.isAssignableFrom(ChatGroupDetailViewModel.class)) {
            return new ChatGroupDetailViewModel(this.application, this.contactRepository, this.messageRepository, this.chatConversationRepository, this.groupChatManager, this.shipConnectivityLiveData, this.chatMetricsAnalytics, this.chatGroupContactDetailsAnalytics);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
