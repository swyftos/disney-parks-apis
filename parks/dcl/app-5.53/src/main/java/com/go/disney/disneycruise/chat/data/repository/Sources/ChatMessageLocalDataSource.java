package com.go.disney.disneycruise.chat.data.repository.Sources;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.database.ChatDatabase;
import com.go.disney.disneycruise.chat.data.database.entities.ChatMessage;
import com.go.disney.disneycruise.chat.data.database.entities.PendingAckMessages;
import com.go.disney.disneycruise.chat.data.remote.smack.SmackUtils;
import com.go.disney.disneycruise.chat.data.remote.smack.chat_markers.ChatMarkersState;
import com.go.disney.disneycruise.chat.data.remote.smack.xepd001.DelayTimestampExtension;
import com.go.disney.disneycruise.chat.data.remote.smack.xepd001.ServerReceivedTimestampExtension;
import com.go.disney.disneycruise.chat.data.remote.smack.xepd001.ServerSentTimestampExtension;
import com.go.disney.disneycruise.chat.model.ChatItemMessage;
import com.go.disney.disneycruise.chat.model.MessageType;
import com.go.disney.disneycruise.chat.presentation.ui.vo.ChatUnreadMessage;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.util.DateUtils;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import org.jivesoftware.smack.packet.Message;
import org.jivesoftware.smack.util.StringUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ChatMessageLocalDataSource {
    private static final String TAG = "ChatMessageLocalDataSource";
    private static final long TIME_THREAD = TimeUnit.MINUTES.toMillis(3);
    private final ChatDatabase chatDatabase;
    private final DatabaseExceptionHandler dbHandler;
    private final GuestData guestData;
    private SmackUtils smackUtils;

    @Inject
    public ChatMessageLocalDataSource(GuestData guestData, ChatDatabase chatDatabase, SmackUtils smackUtils, ChatMetricsAnalytics chatMetricsAnalytics) {
        this.guestData = guestData;
        this.chatDatabase = chatDatabase;
        this.smackUtils = smackUtils;
        this.dbHandler = new DatabaseExceptionHandler(TAG, chatMetricsAnalytics);
    }

    public LiveData<List<ChatItemMessage>> getChatMessages(String chatId) {
        return this.chatDatabase.messageDao().getChatMessages(this.guestData.getChatNumber(), chatId);
    }

    public void storeMessage(final Message message, final String chatId, MessageType event) throws Throwable {
        storeMessage(message, chatId, null, event);
    }

    public void storeMessage(final Message message, final String chatId, final String ackType, final MessageType event) throws Throwable {
        storeMessage(message, chatId, ackType, event, null);
    }

    public synchronized void storeMessage(final Message message, final String chatId, final String ackType, final MessageType event, final String pushSenderName) throws Throwable {
        try {
            try {
                this.dbHandler.runSafely("storeMessage", new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource$$ExternalSyntheticLambda10
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$storeMessage$2(message, chatId, ackType, event, pushSenderName);
                    }
                });
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$storeMessage$2(final Message message, final String str, final String str2, final MessageType messageType, final String str3) {
        this.chatDatabase.runInTransaction(new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource$$ExternalSyntheticLambda22
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$storeMessage$1(message, str, str2, messageType, str3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$storeMessage$1(Message message, String str, String str2, MessageType messageType, String str3) {
        ChatMessage messageById = getMessageById(message.getStanzaId());
        if (messageById == null) {
            insertNewMessage(message, str, str2, messageType, str3);
        } else if (messageById.isPushMessage()) {
            updatePushMessage(message, str, str2, messageById.getOrder());
        }
    }

    private void insertNewMessage(final Message message, final String chatId, final String ackType, final MessageType event, final String pushSenderName) {
        manageThreadId(message, chatId, pushSenderName);
        ChatMessage chatMessageCreateChatMessage = createChatMessage(message, chatId, ackType, event);
        chatMessageCreateChatMessage.setPushMessage(!TextUtils.isEmpty(pushSenderName));
        chatMessageCreateChatMessage.setServerReceivedTimestamp(this.smackUtils.getServerReceivedTimestampUTC(message));
        chatMessageCreateChatMessage.setServerDelayTimestamp(this.smackUtils.getServerDelayTimestampUTC(message));
        if (!TextUtils.isEmpty(pushSenderName)) {
            chatMessageCreateChatMessage.setPushSenderName(pushSenderName);
        }
        setGroupChatLastMessageOwner(message, chatId, chatMessageCreateChatMessage);
        this.chatDatabase.messageDao().insert(chatMessageCreateChatMessage);
    }

    private void setGroupChatLastMessageOwner(final Message message, final String chatId, final ChatMessage chatMessage) {
        if (Message.Type.groupchat.name().equals(message.getType().name())) {
            ChatMessage lastMessage = this.chatDatabase.messageDao().getLastMessage(chatId);
            if (lastMessage == null || !MessageType.MESSAGE.name().equals(lastMessage.getEvent())) {
                chatMessage.setLastMessageOwner(Boolean.FALSE);
            } else {
                chatMessage.setLastMessageOwner(Boolean.valueOf(lastMessage.getFromId() != null && lastMessage.getFromId().equals(chatMessage.getFromId())));
            }
        }
    }

    private void manageThreadId(final Message message, final String chatId, final String pushSender) {
        ChatMessage lastMessage = getLastMessage(chatId);
        String threadId = getThreadId(lastMessage);
        if (lastMessage == null || !threadId.equals(lastMessage.getThreadId())) {
            Message message2 = new Message(message);
            message2.setStanzaId(StringUtils.randomString(10));
            message2.setThread(threadId);
            message2.setBody((String) null);
            ServerReceivedTimestampExtension.copyServerReceivedTimestamp(message, message2);
            DelayTimestampExtension.INSTANCE.copyDelayTimestamp(message, message2);
            ServerSentTimestampExtension.copyServerSentTimestamp(message, message2);
            ChatMessage chatMessageCreateChatMessage = createChatMessage(message2, chatId, null, MessageType.TIME_EVENT);
            chatMessageCreateChatMessage.setPushMessage(!TextUtils.isEmpty(pushSender));
            this.chatDatabase.messageDao().insert(chatMessageCreateChatMessage);
        }
        message.setThread(threadId);
    }

    private String getThreadId(final ChatMessage lastMessage) {
        if (lastMessage == null || !OnBoardDateUtils.isToday(new Date(lastMessage.getTimestamp())) || Math.abs(DateUtils.getDateDiff(new Date(lastMessage.getTimestamp()), new Date(OnBoardDateUtils.getCurrentDate().getTime()), TimeUnit.MILLISECONDS)) >= TIME_THREAD) {
            return StringUtils.randomString(10);
        }
        return lastMessage.getThreadId();
    }

    public void updatePushMessage(Message message, String chatId, String ackType, int order) {
        String str;
        boolean zEquals;
        String senderFromGroupMessage = Message.Type.groupchat.equals(message.getType()) ? this.smackUtils.getSenderFromGroupMessage(message) : chatId;
        ChatMessage previousMessage = this.chatDatabase.messageDao().getPreviousMessage(chatId, order);
        long localMessageTimestamp = this.smackUtils.getLocalMessageTimestamp(message);
        String serverReceivedTimestampUTC = this.smackUtils.getServerReceivedTimestampUTC(message);
        String serverDelayTimestampUTC = this.smackUtils.getServerDelayTimestampUTC(message);
        if (previousMessage != null && MessageType.MESSAGE.name().equals(previousMessage.getEvent()) && previousMessage.getFromId() != null) {
            zEquals = previousMessage.getFromId().equals(senderFromGroupMessage);
            str = ackType;
        } else {
            if (previousMessage == null || !MessageType.TIME_EVENT.name().equals(previousMessage.getEvent())) {
                str = ackType;
            } else {
                str = ackType;
                this.chatDatabase.messageDao().updatePushMessage(previousMessage.getId(), senderFromGroupMessage, str, localMessageTimestamp, serverReceivedTimestampUTC, serverDelayTimestampUTC, null);
            }
            zEquals = false;
        }
        this.chatDatabase.messageDao().updatePushMessage(message.getStanzaId(), senderFromGroupMessage, str, localMessageTimestamp, serverReceivedTimestampUTC, serverDelayTimestampUTC, Boolean.valueOf(zEquals));
    }

    public void updateMessageServerTimestamp(final String messageId, final String serverReceivedTimestamp, final String serverDelayTimestamp) {
        this.dbHandler.runSafely("updateMessageServerTimestamp", new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$updateMessageServerTimestamp$3(messageId, serverReceivedTimestamp, serverDelayTimestamp);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateMessageServerTimestamp$3(String str, String str2, String str3) {
        this.chatDatabase.messageDao().updateServerTimestamp(str, str2, str3);
    }

    public ChatMessage getMessageById(final String messageId) {
        return (ChatMessage) this.dbHandler.querySafely("getMessageById", new Callable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource$$ExternalSyntheticLambda12
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.lambda$getMessageById$4(messageId);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ChatMessage lambda$getMessageById$4(String str) throws Exception {
        return this.chatDatabase.messageDao().getbyId(str);
    }

    public void updateMessageState(final String messageId, final String messageState) {
        this.dbHandler.runSafely("updateMessageState", new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource$$ExternalSyntheticLambda17
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$updateMessageState$5(messageId, messageState);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateMessageState$5(String str, String str2) {
        this.chatDatabase.messageDao().updateMessageState(str, str2);
    }

    public void updateDeliveredMessagesToRead(final String chatId, final String messageState) {
        this.dbHandler.runSafely("updateDeliveredMessagesToRead", new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource$$ExternalSyntheticLambda34
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$updateDeliveredMessagesToRead$6(chatId, messageState);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateDeliveredMessagesToRead$6(String str, String str2) {
        this.chatDatabase.messageDao().updateDeliveredMessagesToRead(str, str2, this.guestData.getChatNumber());
    }

    public ChatMessage getChatMessageStored(final String id) {
        return (ChatMessage) this.dbHandler.querySafely("getChatMessageStored", new Callable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource$$ExternalSyntheticLambda28
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.lambda$getChatMessageStored$7(id);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ChatMessage lambda$getChatMessageStored$7(String str) throws Exception {
        return this.chatDatabase.messageDao().getChatMessage(str);
    }

    public boolean isMessageStored(final String id) {
        Boolean bool = (Boolean) this.dbHandler.querySafely("isMessageStored", new Callable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.lambda$isMessageStored$8(id);
            }
        });
        return bool != null && bool.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$isMessageStored$8(String str) throws Exception {
        return Boolean.valueOf(this.chatDatabase.messageDao().getChatMessage(str) != null);
    }

    public boolean isSystemMessageStored() {
        final String strName = Message.Type.headline.name();
        Boolean bool = (Boolean) this.dbHandler.querySafely("isSystemMessageStored", new Callable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource$$ExternalSyntheticLambda21
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.lambda$isSystemMessageStored$9(strName);
            }
        });
        return bool != null && bool.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$isSystemMessageStored$9(String str) throws Exception {
        return Boolean.valueOf(this.chatDatabase.messageDao().getSystemMessage(str) != null);
    }

    private ChatMessage createChatMessage(final Message message, final String chatId, final String ackType, final MessageType event) {
        ChatMessage chatMessage = new ChatMessage();
        chatMessage.setId(message.getStanzaId());
        chatMessage.setEvent(event.name());
        chatMessage.setChatId(chatId);
        chatMessage.setThreadId(message.getThread());
        if (Message.Type.chat.equals(message.getType()) || Message.Type.headline.equals(message.getType()) || Message.Type.normal.equals(message.getType())) {
            chatMessage.setFromId(this.smackUtils.getLocalPart(message));
        } else if (Message.Type.groupchat.equals(message.getType())) {
            chatMessage.setFromId(this.smackUtils.getSenderFromGroupMessage(message));
        } else {
            chatMessage.setFromId("");
        }
        chatMessage.setTimestamp(this.smackUtils.getLocalMessageTimestamp(message));
        chatMessage.setBody(message.getBody());
        chatMessage.setType(message.getType().toString());
        if (!TextUtils.isEmpty(ackType)) {
            chatMessage.setAckType(ackType);
        }
        return chatMessage;
    }

    public void deleteAllMessagesFromChat(final String chatId) {
        this.dbHandler.runSafely("deleteAllMessagesFromChat", new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource$$ExternalSyntheticLambda33
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$deleteAllMessagesFromChat$10(chatId);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$deleteAllMessagesFromChat$10(String str) {
        this.chatDatabase.messageDao().deleteAllMessagesFromChat(str);
    }

    public void deleteAllMessagesFromThread(final String threadId) {
        this.dbHandler.runSafely("deleteAllMessagesFromThread", new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource$$ExternalSyntheticLambda37
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$deleteAllMessagesFromThread$11(threadId);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$deleteAllMessagesFromThread$11(String str) {
        this.chatDatabase.messageDao().deleteAllMessagesFromThreadId(str);
    }

    public ChatMessage getLastMessage(final String chatId) {
        return (ChatMessage) this.dbHandler.querySafely("getLastMessage", new Callable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource$$ExternalSyntheticLambda16
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.lambda$getLastMessage$12(chatId);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ChatMessage lambda$getLastMessage$12(String str) throws Exception {
        return this.chatDatabase.messageDao().getLastMessage(str);
    }

    public ChatMessage getLastNonPushMessage(final String chatId) {
        return (ChatMessage) this.dbHandler.querySafely("getLastNonPushMessage", new Callable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource$$ExternalSyntheticLambda11
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.lambda$getLastNonPushMessage$13(chatId);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ChatMessage lambda$getLastNonPushMessage$13(String str) throws Exception {
        return this.chatDatabase.messageDao().getLastNonPushMessage(str);
    }

    public void updateGroupMessageReadList(final String contactId, final String messageId) {
        this.dbHandler.runSafely("updateGroupMessageReadList", new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource$$ExternalSyntheticLambda32
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$updateGroupMessageReadList$14(contactId, messageId);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateGroupMessageReadList$14(String str, String str2) {
        this.chatDatabase.messageDao().updateGroupMessageReadList(str, str2);
    }

    public void updateGroupMessageReceivedList(final String contactId, final String messageId) {
        this.dbHandler.runSafely("updateGroupMessageReceivedList", new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource$$ExternalSyntheticLambda29
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$updateGroupMessageReceivedList$15(contactId, messageId);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateGroupMessageReceivedList$15(String str, String str2) {
        this.chatDatabase.messageDao().updateGroupMessageReceivedList(str, str2);
    }

    public Boolean isGroupChatMessage(final String messageId) {
        Boolean bool = (Boolean) this.dbHandler.querySafely("isGroupChatMessage", new Callable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource$$ExternalSyntheticLambda30
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.lambda$isGroupChatMessage$16(messageId);
            }
        });
        return Boolean.valueOf(bool != null && bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$isGroupChatMessage$16(String str) throws Exception {
        return this.chatDatabase.messageDao().isGroupChatMessage(str);
    }

    public void deleteMessage(final String messageId) {
        this.dbHandler.runSafely("deleteMessage", new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource$$ExternalSyntheticLambda36
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$deleteMessage$17(messageId);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$deleteMessage$17(String str) {
        this.chatDatabase.messageDao().deleteMessage(str);
    }

    public int getThreadMessagesCount(final String threadId) {
        Integer num = (Integer) this.dbHandler.querySafely("getThreadMessagesCount", 0, new Callable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource$$ExternalSyntheticLambda39
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.lambda$getThreadMessagesCount$18(threadId);
            }
        });
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$getThreadMessagesCount$18(String str) throws Exception {
        return Integer.valueOf(this.chatDatabase.messageDao().getThreadMessagesCount(str));
    }

    public List<ChatUnreadMessage> getUnreadMessages(final String loggedUserId) {
        return (List) this.dbHandler.querySafely("getUnreadMessages", Collections.EMPTY_LIST, new Callable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource$$ExternalSyntheticLambda1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.lambda$getUnreadMessages$19(loggedUserId);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getUnreadMessages$19(String str) throws Exception {
        return this.chatDatabase.messageDao().getUnreadMessages(str);
    }

    public ChatUnreadMessage getUnreadMessage(final String messageId) {
        return (ChatUnreadMessage) this.dbHandler.querySafely("getUnreadMessage", new Callable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource$$ExternalSyntheticLambda27
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.lambda$getUnreadMessage$20(messageId);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ChatUnreadMessage lambda$getUnreadMessage$20(String str) throws Exception {
        return this.chatDatabase.messageDao().getUnreadMessage(str);
    }

    public LiveData<Integer> getUnreadMessagesCountLiveData(String loggedUserId) {
        return this.chatDatabase.messageDao().getUnreadMessagesCountLiveData(loggedUserId);
    }

    public PendingAckMessages[] getNonLoggedUserMessages(final String chatId) {
        return (PendingAckMessages[]) this.dbHandler.querySafely("getNonLoggedUserMessages", new Callable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource$$ExternalSyntheticLambda35
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.lambda$getNonLoggedUserMessages$21(chatId);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ PendingAckMessages[] lambda$getNonLoggedUserMessages$21(String str) throws Exception {
        return this.chatDatabase.pendingAckMessageDao().getNonLoggedUserMessages(this.guestData.getChatNumber(), str);
    }

    public void saveStatusMessage(final PendingAckMessages pendingAckMessages) {
        this.dbHandler.runSafely("saveStatusMessage", new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource$$ExternalSyntheticLambda13
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$saveStatusMessage$22(pendingAckMessages);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$saveStatusMessage$22(PendingAckMessages pendingAckMessages) {
        this.chatDatabase.pendingAckMessageDao().insert(pendingAckMessages);
    }

    public PendingAckMessages[] getDisplayedMessagesNotNotified() {
        return (PendingAckMessages[]) this.dbHandler.querySafely("getDisplayedMessagesNotNotified", new Callable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource$$ExternalSyntheticLambda15
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.lambda$getDisplayedMessagesNotNotified$23();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ PendingAckMessages[] lambda$getDisplayedMessagesNotNotified$23() throws Exception {
        return this.chatDatabase.pendingAckMessageDao().getMessageByStatus(ChatMarkersState.displayed.name());
    }

    public PendingAckMessages[] getReceivedMessagesNotNotified() {
        return (PendingAckMessages[]) this.dbHandler.querySafely("getReceivedMessagesNotNotified", new Callable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource$$ExternalSyntheticLambda14
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.lambda$getReceivedMessagesNotNotified$24();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ PendingAckMessages[] lambda$getReceivedMessagesNotNotified$24() throws Exception {
        return this.chatDatabase.pendingAckMessageDao().getMessageByStatus(ChatMarkersState.received.name());
    }

    public void deleteStatusMessage(final PendingAckMessages pendingAckMessages) {
        this.dbHandler.runSafely("deleteStatusMessage", new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource$$ExternalSyntheticLambda20
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$deleteStatusMessage$25(pendingAckMessages);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$deleteStatusMessage$25(PendingAckMessages pendingAckMessages) {
        this.chatDatabase.pendingAckMessageDao().delete(pendingAckMessages);
    }

    public void updatePendingMessageFromId(final String messageId, final String localPart) {
        this.dbHandler.runSafely("updatePendingMessageFromId", new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$updatePendingMessageFromId$26(messageId, localPart);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updatePendingMessageFromId$26(String str, String str2) {
        this.chatDatabase.pendingAckMessageDao().updateFromId(str, str2);
    }

    public void updateUserSendingMessagesStatusToFailed() {
        this.dbHandler.runSafely("updateUserSendingMessagesStatusToFailed", new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$updateUserSendingMessagesStatusToFailed$27();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateUserSendingMessagesStatusToFailed$27() {
        this.chatDatabase.messageDao().updateUserSendingMessagesStatusToFailed(this.guestData.getChatNumber());
    }

    public List<ChatMessage> getSentMessagesWithoutReceivedAck(final String chatId) {
        return (List) this.dbHandler.querySafely("getSentMessagesWithoutReceivedAck", Collections.EMPTY_LIST, new Callable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource$$ExternalSyntheticLambda25
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.lambda$getSentMessagesWithoutReceivedAck$28(chatId);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getSentMessagesWithoutReceivedAck$28(String str) throws Exception {
        return this.chatDatabase.messageDao().getSentMessagesWithoutReceivedAck(this.guestData.getChatNumber(), str);
    }

    public void saveGroupInvitationMessage(final ChatMessage chatMessage) {
        this.dbHandler.runSafely("saveGroupInvitationMessage", new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$saveGroupInvitationMessage$29(chatMessage);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$saveGroupInvitationMessage$29(ChatMessage chatMessage) {
        this.chatDatabase.messageDao().insert(chatMessage);
    }

    public void saveNickNameChangeMessage(final ChatMessage chatMessage) {
        this.dbHandler.runSafely("saveNickNameChangeMessage", new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource$$ExternalSyntheticLambda38
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$saveNickNameChangeMessage$30(chatMessage);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$saveNickNameChangeMessage$30(ChatMessage chatMessage) {
        this.chatDatabase.messageDao().insert(chatMessage);
    }

    public void updateNonUserSendingMessagesStatusToFailed() {
        this.dbHandler.runSafely("updateNonUserSendingMessagesStatusToFailed", new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$updateNonUserSendingMessagesStatusToFailed$31();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateNonUserSendingMessagesStatusToFailed$31() {
        this.chatDatabase.messageDao().updateNonUserSendingMessagesStatusToFailed();
    }

    public List<ChatMessage> getGroupChatInvitationsWithFailedStatus() {
        return (List) this.dbHandler.querySafely("getGroupChatInvitationsWithFailedStatus", Collections.EMPTY_LIST, new Callable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource$$ExternalSyntheticLambda18
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.lambda$getGroupChatInvitationsWithFailedStatus$32();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getGroupChatInvitationsWithFailedStatus$32() throws Exception {
        return this.chatDatabase.messageDao().getGroupChatInvitationMessagesWithFailedStatus();
    }

    public List<ChatMessage> getActionEventMessagesWithFailedStatus() {
        return (List) this.dbHandler.querySafely("getActionEventMessagesWithFailedStatus", Collections.EMPTY_LIST, new Callable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource$$ExternalSyntheticLambda19
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.lambda$getActionEventMessagesWithFailedStatus$33();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getActionEventMessagesWithFailedStatus$33() throws Exception {
        return this.chatDatabase.messageDao().getGroupChatActionEventMessagesWithFailedStatus();
    }

    public List<ChatMessage> getNicknameChangeMessagesWithFailedStatus() {
        return (List) this.dbHandler.querySafely("getNicknameChangeMessagesWithFailedStatus", Collections.EMPTY_LIST, new Callable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource$$ExternalSyntheticLambda9
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.lambda$getNicknameChangeMessagesWithFailedStatus$34();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getNicknameChangeMessagesWithFailedStatus$34() throws Exception {
        return this.chatDatabase.messageDao().getNicknameChangeMessagesWithFailedStatus();
    }

    public List<ChatMessage> getGroupChatInvitationMessagesWithoutReceivedAck(final String chatId) {
        return (List) this.dbHandler.querySafely("getGroupChatInvitationMessagesWithoutReceivedAck", Collections.EMPTY_LIST, new Callable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource$$ExternalSyntheticLambda23
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.lambda$getGroupChatInvitationMessagesWithoutReceivedAck$35(chatId);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getGroupChatInvitationMessagesWithoutReceivedAck$35(String str) throws Exception {
        return this.chatDatabase.messageDao().getGroupChatInvitationMessagesWithoutReceivedAck(str);
    }

    public List<ChatMessage> getActionEventMessagesWithoutReceivedAck(final String chatId) {
        return (List) this.dbHandler.querySafely("getActionEventMessagesWithoutReceivedAck", Collections.EMPTY_LIST, new Callable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource$$ExternalSyntheticLambda24
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.lambda$getActionEventMessagesWithoutReceivedAck$36(chatId);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getActionEventMessagesWithoutReceivedAck$36(String str) throws Exception {
        return this.chatDatabase.messageDao().getActionEventMessagesWithoutReceivedAck(str);
    }

    public void deleteGroupInvitationMessage(final String groupId, final String localPartJid) {
        this.dbHandler.runSafely("deleteGroupInvitationMessage", new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$deleteGroupInvitationMessage$37(groupId, localPartJid);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$deleteGroupInvitationMessage$37(String str, String str2) {
        this.chatDatabase.messageDao().deleteGroupInvitationMessage(str, str2);
    }

    public void updateGroupChatInvitationToReceived(final String groupId, final String sender) {
        this.dbHandler.runSafely("updateGroupChatInvitationToReceived", new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$updateGroupChatInvitationToReceived$38(groupId, sender);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateGroupChatInvitationToReceived$38(String str, String str2) {
        this.chatDatabase.messageDao().updateGroupChatInvitationToReceived(str, str2);
    }

    public List<ChatMessage> getNicknameChangeMessagesWithoutReceivedAck(final String chatId) {
        return (List) this.dbHandler.querySafely("getNicknameChangeMessagesWithoutReceivedAck", Collections.EMPTY_LIST, new Callable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource$$ExternalSyntheticLambda26
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.lambda$getNicknameChangeMessagesWithoutReceivedAck$39(chatId);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getNicknameChangeMessagesWithoutReceivedAck$39(String str) throws Exception {
        return this.chatDatabase.messageDao().getNicknameChangeMessagesWithoutReceivedAck(str);
    }

    public void updateMessagePushTracked(final String messageId, final boolean pushTracked) {
        this.dbHandler.runSafely("updateMessagePushTracked", new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource$$ExternalSyntheticLambda31
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$updateMessagePushTracked$40(messageId, pushTracked);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateMessagePushTracked$40(String str, boolean z) {
        this.chatDatabase.messageDao().updateMessagePushTracked(str, z);
    }
}
