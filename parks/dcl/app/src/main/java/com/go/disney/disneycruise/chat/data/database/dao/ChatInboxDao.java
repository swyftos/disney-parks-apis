package com.go.disney.disneycruise.chat.data.database.dao;

import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.chat.model.ChatInboxContact;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface ChatInboxDao {
    List<ChatInboxContact> getActiveMessageConversations(long loggedUserId, boolean guestPrimary);

    LiveData<List<ChatInboxContact>> getActiveMessageConversationsLiveData(long loggedUserId, boolean guestPrimary);

    List<ChatInboxContact> getInactiveMessageConversations(long loggedUserId, boolean guestPrimary);

    LiveData<List<ChatInboxContact>> getInactiveMessageConversationsLiveData(long loggedUserId, boolean guestPrimary);

    List<ChatInboxContact> getNotificationsChat(long loggedUserId, boolean guestPrimary);

    LiveData<List<ChatInboxContact>> getNotificationsChatLiveData(long loggedUserId, boolean guestPrimary);
}
