package com.go.disney.disneycruise.chat.data.repository;

import android.text.TextUtils;
import com.go.disney.disneycruise.chat.data.database.entities.ChatConversation;
import com.go.disney.disneycruise.chat.data.repository.Sources.ChatConversationLocalDataSource;
import com.go.disney.disneycruise.util.DateUtils;
import java.util.Date;
import javax.inject.Inject;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ChatConversationRepository {
    private final ChatConversationLocalDataSource chatConversationLocalDataSource;

    @Inject
    public ChatConversationRepository(ChatConversationLocalDataSource chatConversationLocalDataSource) {
        this.chatConversationLocalDataSource = chatConversationLocalDataSource;
    }

    public static ChatConversation createChatConversation(final String contactId, final String chatId, Message.Type conversationType, boolean visibleForInbox) {
        ChatConversation chatConversation = new ChatConversation();
        chatConversation.setContactId(contactId);
        chatConversation.setChatId(chatId);
        chatConversation.setContactActive(true);
        chatConversation.setConversationType(conversationType.name());
        chatConversation.setUserActive(true);
        chatConversation.setGroupCreated(Boolean.FALSE);
        chatConversation.setVisibleForInbox(visibleForInbox);
        return chatConversation;
    }

    public void updateMessagesFetchPoint(final String conversationId, final String serverTime) {
        this.chatConversationLocalDataSource.updateMessagesFetchPoint(conversationId, serverTime);
    }

    public String getConversationMessagesFetchPoint(final String chatId) {
        String conversationMessagesFetchPoint = this.chatConversationLocalDataSource.getConversationMessagesFetchPoint(chatId);
        return TextUtils.isEmpty(conversationMessagesFetchPoint) ? DateUtils.formatLocalDateTimeTz(new Date(0L)) : conversationMessagesFetchPoint;
    }

    public void saveWorkgroupChatConversation(final String workgroupId, final String groupId, boolean visibleForInbox) {
        this.chatConversationLocalDataSource.saveWorkgroupChatConversation(createWorkgroupChatConversation(workgroupId, groupId, visibleForInbox));
    }

    private ChatConversation createWorkgroupChatConversation(final String workgroupId, final String groupId, boolean visibleForInbox) {
        ChatConversation chatConversationCreateChatConversation = createChatConversation(groupId, groupId, Message.Type.groupchat, visibleForInbox);
        chatConversationCreateChatConversation.setWorkgroupId(workgroupId);
        return chatConversationCreateChatConversation;
    }

    public void saveStateChatConversation(String groupId, String workgroupId, boolean status, boolean visibleForInbox) {
        this.chatConversationLocalDataSource.saveStatusChatConversation(createStatusWorkgroupChatConversation(status, groupId, workgroupId, visibleForInbox));
    }

    private ChatConversation createStatusWorkgroupChatConversation(boolean status, final String groupId, String workgroupId, boolean visibleForInbox) {
        ChatConversation chatConversationCreateChatConversation = createChatConversation(groupId, groupId, Message.Type.groupchat, visibleForInbox);
        if (chatConversationCreateChatConversation.getStatus() != status) {
            chatConversationCreateChatConversation.setStatus(status);
        }
        chatConversationCreateChatConversation.setWorkgroupId(workgroupId);
        return chatConversationCreateChatConversation;
    }
}
