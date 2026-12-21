package com.go.disney.disneycruise.chat.data.database.dao;

import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.chat.data.database.entities.ChatMessage;
import com.go.disney.disneycruise.chat.model.ChatItemMessage;
import com.go.disney.disneycruise.chat.presentation.ui.vo.ChatUnreadMessage;
import com.go.disney.disneycruise.db.dao.BaseDao;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public interface ChatMessageDao extends BaseDao<ChatMessage> {
    void deleteAllMessagesFromChat(String chatId);

    void deleteAllMessagesFromThreadId(String threadId);

    void deleteGroupInvitationMessage(String groupId, String localPartJid);

    void deleteMessage(String messageId);

    List<ChatMessage> getActionEventMessagesWithoutReceivedAck(String chatId);

    ChatMessage getChatMessage(String id);

    LiveData<List<ChatItemMessage>> getChatMessages(long loggedUserId, String chatId);

    List<ChatMessage> getGroupChatActionEventMessagesWithFailedStatus();

    List<ChatMessage> getGroupChatInvitationMessagesWithFailedStatus();

    List<ChatMessage> getGroupChatInvitationMessagesWithoutReceivedAck(String chatId);

    ChatMessage getLastMessage(String chatId);

    ChatMessage getLastNonPushMessage(String chatId);

    List<ChatMessage> getNicknameChangeMessagesWithFailedStatus();

    List<ChatMessage> getNicknameChangeMessagesWithoutReceivedAck(String chatId);

    ChatMessage getPreviousMessage(String chatId, int order);

    List<ChatMessage> getSentMessagesWithoutReceivedAck(long loggedUserId, String chatId);

    ChatMessage getSystemMessage(String systemType);

    int getThreadMessagesCount(String threadId);

    ChatUnreadMessage getUnreadMessage(String messageId);

    List<ChatUnreadMessage> getUnreadMessages(String loggedUserId);

    LiveData<Integer> getUnreadMessagesCountLiveData(String loggedUserId);

    ChatMessage getbyId(String msgId);

    void insert(ChatMessage... entityToInsert);

    Boolean isGroupChatMessage(String messageId);

    void updateDeliveredMessagesToRead(String chatId, String messageState, long loggedUserId);

    void updateGroupChatInvitationToReceived(String groupId, String sender);

    void updateGroupMessageReadList(String contactId, String messageId);

    void updateGroupMessageReceivedList(String contactId, String messageId);

    void updateMessagePushTracked(String messageId, boolean pushTracked);

    void updateMessageState(String messageId, String messageState);

    void updateNonUserSendingMessagesStatusToFailed();

    void updatePushMessage(String messageId, String localPart, String messageState, long timestamp, String serverReceivedTimestamp, String serverDelayTimestamp, Boolean isLastMessageOwner);

    void updateServerTimestamp(String messageId, String serverReceivedTimestamp, String serverDelayTimestamp);

    void updateUserSendingMessagesStatusToFailed(long loggedUserId);
}
