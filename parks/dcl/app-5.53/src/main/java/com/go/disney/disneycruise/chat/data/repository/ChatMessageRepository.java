package com.go.disney.disneycruise.chat.data.repository;

import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.chat.data.database.entities.ChatMessage;
import com.go.disney.disneycruise.chat.data.database.entities.PendingAckMessages;
import com.go.disney.disneycruise.chat.data.remote.megalodon.ChatClient;
import com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource;
import com.go.disney.disneycruise.chat.model.ChatItemMessage;
import com.go.disney.disneycruise.chat.model.MessageType;
import com.go.disney.disneycruise.chat.presentation.ui.vo.ChatUnreadMessage;
import com.go.disney.disneycruise.onboard.remote.MegalodonCallback;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.List;
import java.util.concurrent.Executors;
import javax.inject.Inject;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
public class ChatMessageRepository {
    private static final String DEBUG_TAG = "ChatMessageRepository";
    private final ChatClient chatClient;
    private final ChatMessageLocalDataSource chatMessageLocalDataSource;

    @Inject
    public ChatMessageRepository(ChatMessageLocalDataSource chatMessageLocalDataSource, ChatClient chatClient) {
        this.chatMessageLocalDataSource = chatMessageLocalDataSource;
        this.chatClient = chatClient;
    }

    public LiveData<List<ChatItemMessage>> getChatMessages(String chatId) {
        return this.chatMessageLocalDataSource.getChatMessages(chatId);
    }

    public void deleteMessage(String messageId, String threadId) {
        if (this.chatMessageLocalDataSource.getThreadMessagesCount(threadId) > 2) {
            this.chatMessageLocalDataSource.deleteMessage(messageId);
        } else {
            this.chatMessageLocalDataSource.deleteAllMessagesFromThread(threadId);
        }
    }

    public void storeMessage(final Message message, final String chatId, final String ackType, final MessageType event) throws Throwable {
        this.chatMessageLocalDataSource.storeMessage(message, chatId, ackType, event);
    }

    public void storeMessage(final Message message, final String chatId, final MessageType event) throws Throwable {
        this.chatMessageLocalDataSource.storeMessage(message, chatId, event);
    }

    public void storeMessage(final Message message, final String chatId, final String ackType, final MessageType event, final String pushSenderName) throws Throwable {
        this.chatMessageLocalDataSource.storeMessage(message, chatId, ackType, event, pushSenderName);
    }

    public void updateMessageServerTimestamp(final String messageId, final String serverReceivedTimestamp, final String serverDelayTimestamp) {
        this.chatMessageLocalDataSource.updateMessageServerTimestamp(messageId, serverReceivedTimestamp, serverDelayTimestamp);
    }

    public void updateSingleMessageState(String messageId, String messageState) {
        this.chatMessageLocalDataSource.updateMessageState(messageId, messageState);
    }

    public ChatMessage getChatMessageStored(String id) {
        return this.chatMessageLocalDataSource.getChatMessageStored(id);
    }

    public void updateMessagesState(final String chatId, final String messageState) {
        this.chatMessageLocalDataSource.updateDeliveredMessagesToRead(chatId, messageState);
    }

    public boolean isMessageStored(String id) {
        return this.chatMessageLocalDataSource.isMessageStored(id);
    }

    public boolean isSystemMessageStored() {
        return this.chatMessageLocalDataSource.isSystemMessageStored();
    }

    public void deleteAllMessagesFromChat(final String chatId) {
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$deleteAllMessagesFromChat$0(chatId);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$deleteAllMessagesFromChat$0(String str) {
        try {
            this.chatMessageLocalDataSource.deleteAllMessagesFromChat(str);
        } catch (Exception e) {
            LogInstrumentation.e(DEBUG_TAG, "deleteAllMessagesFromChat failed", e);
        }
    }

    public ChatMessage getLastMessage(final String chatId) {
        return this.chatMessageLocalDataSource.getLastMessage(chatId);
    }

    public ChatMessage getLastNonPushMessage(final String chatId) {
        return this.chatMessageLocalDataSource.getLastNonPushMessage(chatId);
    }

    public void updateGroupMessageStatus(final String contactId, final String messageId, final String messageState) {
        if (messageState.equals("Delivered")) {
            this.chatMessageLocalDataSource.updateGroupMessageReceivedList(contactId, messageId);
        } else {
            this.chatMessageLocalDataSource.updateGroupMessageReadList(contactId, messageId);
        }
    }

    public Boolean isGroupChatMessage(String messageId) {
        return this.chatMessageLocalDataSource.isGroupChatMessage(messageId);
    }

    public ChatMessage getMessageById(String messageId) {
        return this.chatMessageLocalDataSource.getMessageById(messageId);
    }

    public List<ChatUnreadMessage> getUnreadMessages(String loggedUserId) {
        return this.chatMessageLocalDataSource.getUnreadMessages(loggedUserId);
    }

    public ChatUnreadMessage getUnreadMessage(String messageId) {
        return this.chatMessageLocalDataSource.getUnreadMessage(messageId);
    }

    public LiveData<Integer> getUnreadMessagesCountLiveData(String loggedUserId) {
        return this.chatMessageLocalDataSource.getUnreadMessagesCountLiveData(loggedUserId);
    }

    public PendingAckMessages[] getNonLoggedUserMessages(final String chatId) {
        return this.chatMessageLocalDataSource.getNonLoggedUserMessages(chatId);
    }

    public PendingAckMessages[] getDisplayedMessagesNotNotified() {
        return this.chatMessageLocalDataSource.getDisplayedMessagesNotNotified();
    }

    public PendingAckMessages[] getReceivedMessagesNotNotified() {
        return this.chatMessageLocalDataSource.getReceivedMessagesNotNotified();
    }

    public void saveStatusMessage(final PendingAckMessages pendingAckMessages) {
        this.chatMessageLocalDataSource.saveStatusMessage(pendingAckMessages);
    }

    public void deleteStatusMessage(final PendingAckMessages pendingAckMessages) {
        this.chatMessageLocalDataSource.deleteStatusMessage(pendingAckMessages);
    }

    public void updatePendingMessageFromId(String messageId, String localPart) {
        this.chatMessageLocalDataSource.updatePendingMessageFromId(messageId, localPart);
    }

    public void updateSendingMessagesStatusToFailed() {
        this.chatMessageLocalDataSource.updateUserSendingMessagesStatusToFailed();
        this.chatMessageLocalDataSource.updateNonUserSendingMessagesStatusToFailed();
    }

    public List<ChatMessage> getSentMessagesWithoutReceivedAck(final String chatId) {
        return this.chatMessageLocalDataSource.getSentMessagesWithoutReceivedAck(chatId);
    }

    public void saveGroupInvitationMessage(final String stanzaId, final String groupId, final String localPart, final String reason) {
        ChatMessage chatMessageCreateGroupChatInvitationMessage = createGroupChatInvitationMessage(stanzaId, groupId, localPart, reason);
        if (this.chatMessageLocalDataSource.getMessageById(stanzaId) == null) {
            this.chatMessageLocalDataSource.saveGroupInvitationMessage(chatMessageCreateGroupChatInvitationMessage);
        }
    }

    private ChatMessage createGroupChatInvitationMessage(final String stanzaId, final String groupId, final String localPart, final String reason) {
        ChatMessage chatMessage = new ChatMessage();
        chatMessage.setId(stanzaId);
        chatMessage.setChatId(groupId);
        chatMessage.setThreadId(null);
        chatMessage.setFromId(localPart);
        chatMessage.setType(Message.Type.normal.name());
        chatMessage.setTimestamp(0L);
        chatMessage.setBody(reason);
        chatMessage.setEvent(MessageType.GROUP_CHAT_INVITATION.name());
        chatMessage.setAckType("Sending");
        return chatMessage;
    }

    public void saveNickNameChangeMessage(final ChatMessage changeMessage) {
        this.chatMessageLocalDataSource.saveNickNameChangeMessage(changeMessage);
    }

    public List<ChatMessage> getNicknameChangeMessagesWithFailedStatus() {
        return this.chatMessageLocalDataSource.getNicknameChangeMessagesWithFailedStatus();
    }

    public List<ChatMessage> getGroupChatInvitationsWithFailedStatus() {
        return this.chatMessageLocalDataSource.getGroupChatInvitationsWithFailedStatus();
    }

    public List<ChatMessage> getActionEventMessagesWithFailedStatus() {
        return this.chatMessageLocalDataSource.getActionEventMessagesWithFailedStatus();
    }

    public List<ChatMessage> getGroupChatInvitationMessagesWithoutReceivedAck(final String chatId) {
        return this.chatMessageLocalDataSource.getGroupChatInvitationMessagesWithoutReceivedAck(chatId);
    }

    public List<ChatMessage> getActionEventMessagesWithoutReceivedAck(final String chatId) {
        return this.chatMessageLocalDataSource.getActionEventMessagesWithoutReceivedAck(chatId);
    }

    public List<ChatMessage> getNicknameChangeMessagesWithoutReceivedAck(final String chatId) {
        return this.chatMessageLocalDataSource.getNicknameChangeMessagesWithoutReceivedAck(chatId);
    }

    public void deleteGroupInvitationMessage(String groupId, String localPartJid) {
        this.chatMessageLocalDataSource.deleteGroupInvitationMessage(groupId, localPartJid);
    }

    public void updateGroupChatInvitationToReceived(final String groupId, final String sender) {
        this.chatMessageLocalDataSource.updateGroupChatInvitationToReceived(groupId, sender);
    }

    public void trackPushNotification(final ChatUnreadMessage chatUnreadMessage, String status) {
        this.chatClient.updateMessagesStatus(chatUnreadMessage, status, new MegalodonCallback<Void>() { // from class: com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository.1
            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onResponseSuccess(Void aVoid, boolean fromCache) {
                LogInstrumentation.d(ChatMessageRepository.DEBUG_TAG, "trackPushNotification onResponseSuccess");
                if (chatUnreadMessage.isPushTracked()) {
                    return;
                }
                ChatMessageRepository.this.updateMessagePushTracked(chatUnreadMessage);
            }

            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onResponseError(int errorCode) {
                LogInstrumentation.d(ChatMessageRepository.DEBUG_TAG, "trackPushNotification onResponseError " + errorCode);
            }

            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onFailure(Exception e) {
                LogInstrumentation.d(ChatMessageRepository.DEBUG_TAG, "trackPushNotification onFailure " + e.getMessage());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateMessagePushTracked(final ChatUnreadMessage chatUnreadMessage) {
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$updateMessagePushTracked$1(chatUnreadMessage);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateMessagePushTracked$1(ChatUnreadMessage chatUnreadMessage) {
        try {
            this.chatMessageLocalDataSource.updateMessagePushTracked(chatUnreadMessage.getId(), true);
        } catch (Exception e) {
            LogInstrumentation.e(DEBUG_TAG, "updateMessagePushTracked failed", e);
        }
    }
}
