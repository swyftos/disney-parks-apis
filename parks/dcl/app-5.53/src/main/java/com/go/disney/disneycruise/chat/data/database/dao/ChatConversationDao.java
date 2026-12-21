package com.go.disney.disneycruise.chat.data.database.dao;

import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.chat.data.database.entities.ChatConversation;
import com.go.disney.disneycruise.db.dao.BaseDao;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public interface ChatConversationDao extends BaseDao<ChatConversation> {
    ChatConversation getChatConversation(String chatId);

    List<String> getChatGroupsIdsWithoutWorkgroups();

    LiveData<ChatConversation> getConversationByChatId(String chatId);

    ChatConversation getConversationByWorkgroupId(String workgroupId);

    String getConversationMessagesFetchPoint(String chatId);

    LiveData<Boolean> getConversationStatusLiveData(String chatId);

    LiveData<Boolean> getConversationStatusLiveDataByWorkgroupId(String workgroupId);

    LiveData<String> getConversationTypeLiveData(String chatId);

    LiveData<Boolean> getUserGroupStatusByChatId(String chatId);

    List<String> getWorkgroupChatsIds();

    String getWorkgroupId(String chatId);

    Boolean isGroupCreated(String chatId);

    void makeChatConversationVisibleForInbox(String chatId);

    void updateContactConversationStatus(String chatId, String contactId, boolean state);

    void updateConversationFetchPointTime(String chatId, String serverTime);

    void updateConversationStatus(String chatId, boolean status);

    void updateGroupCreationState(boolean groupCreated, String chatId);

    void updateGuestConversationStatus(String chatId, boolean state);
}
