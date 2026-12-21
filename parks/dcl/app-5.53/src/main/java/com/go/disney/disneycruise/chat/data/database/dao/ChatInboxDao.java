package com.go.disney.disneycruise.chat.data.database.dao;

import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.chat.model.ChatInboxContact;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public interface ChatInboxDao {
    List<ChatInboxContact> getActiveMessageConversations(long loggedUserId, boolean guestPrimary);

    LiveData<List<ChatInboxContact>> getActiveMessageConversationsLiveData(long loggedUserId, boolean guestPrimary);

    List<ChatInboxContact> getInactiveMessageConversations(long loggedUserId, boolean guestPrimary);

    LiveData<List<ChatInboxContact>> getInactiveMessageConversationsLiveData(long loggedUserId, boolean guestPrimary);

    List<ChatInboxContact> getNotificationsChat(long loggedUserId, boolean guestPrimary);

    LiveData<List<ChatInboxContact>> getNotificationsChatLiveData(long loggedUserId, boolean guestPrimary);
}
