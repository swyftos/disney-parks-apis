package com.go.disney.disneycruise.chat.data.repository;

import androidx.lifecycle.LiveData;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.go.disney.disneycruise.chat.data.repository.Sources.ChatInboxLocalDataSource;
import com.go.disney.disneycruise.chat.model.ChatInboxContact;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ChatInboxRepository {
    private final ChatInboxLocalDataSource chatInboxLocalDataSource;

    @Inject
    public ChatInboxRepository(ChatInboxLocalDataSource chatInboxLocalDataSource) {
        this.chatInboxLocalDataSource = chatInboxLocalDataSource;
    }

    public LiveData<String> getGuestChatNumber() {
        return this.chatInboxLocalDataSource.getGuestChatNumber();
    }

    public LiveData<List<ChatInboxContact>> getMessageChatInboxContactLiveData() {
        return this.chatInboxLocalDataSource.getMessageChatInboxContactLiveData();
    }

    public LiveData<List<ChatInboxContact>> getNotificationChatInboxContactLiveData() {
        return this.chatInboxLocalDataSource.getNotificationChatInboxContactLiveData();
    }

    public List<ChatInboxContact> getMessageChatInboxContacts() {
        ArrayList arrayList = new ArrayList();
        List<ChatInboxContact> activeMessageConversations = this.chatInboxLocalDataSource.getActiveMessageConversations();
        List<ChatInboxContact> inactiveMessageConversations = this.chatInboxLocalDataSource.getInactiveMessageConversations();
        if (!CollectionsUtils.isNullOrEmpty(activeMessageConversations)) {
            arrayList.addAll(activeMessageConversations);
        }
        if (!CollectionsUtils.isNullOrEmpty(inactiveMessageConversations)) {
            arrayList.addAll(inactiveMessageConversations);
        }
        return arrayList;
    }

    public List<ChatInboxContact> getNotificationChatInboxContacts() {
        return this.chatInboxLocalDataSource.getNotifications();
    }
}
