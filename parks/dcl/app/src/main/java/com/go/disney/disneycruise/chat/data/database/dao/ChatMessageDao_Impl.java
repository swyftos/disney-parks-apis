package com.go.disney.disneycruise.chat.data.database.dao;

import android.database.Cursor;
import androidx.lifecycle.LiveData;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.go.disney.disneycruise.chat.data.database.entities.ChatMessage;
import com.go.disney.disneycruise.chat.model.ChatItemMessage;
import com.go.disney.disneycruise.chat.presentation.ui.vo.ChatUnreadMessage;
import com.go.disney.disneycruise.db.converters.DBConverters;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes5.dex */
public final class ChatMessageDao_Impl implements ChatMessageDao {
    private final RoomDatabase __db;
    private final EntityDeletionOrUpdateAdapter<ChatMessage> __deletionAdapterOfChatMessage;
    private final EntityInsertionAdapter<ChatMessage> __insertionAdapterOfChatMessage;
    private final EntityInsertionAdapter<ChatMessage> __insertionAdapterOfChatMessage_1;
    private final SharedSQLiteStatement __preparedStmtOfDeleteAll;
    private final SharedSQLiteStatement __preparedStmtOfDeleteAllMessagesFromChat;
    private final SharedSQLiteStatement __preparedStmtOfDeleteAllMessagesFromThreadId;
    private final SharedSQLiteStatement __preparedStmtOfDeleteGroupInvitationMessage;
    private final SharedSQLiteStatement __preparedStmtOfDeleteMessage;
    private final SharedSQLiteStatement __preparedStmtOfUpdateDeliveredMessagesToRead;
    private final SharedSQLiteStatement __preparedStmtOfUpdateGroupChatInvitationToReceived;
    private final SharedSQLiteStatement __preparedStmtOfUpdateGroupMessageReadList;
    private final SharedSQLiteStatement __preparedStmtOfUpdateGroupMessageReceivedList;
    private final SharedSQLiteStatement __preparedStmtOfUpdateMessagePushTracked;
    private final SharedSQLiteStatement __preparedStmtOfUpdateMessageState;
    private final SharedSQLiteStatement __preparedStmtOfUpdateNonUserSendingMessagesStatusToFailed;
    private final SharedSQLiteStatement __preparedStmtOfUpdatePushMessage;
    private final SharedSQLiteStatement __preparedStmtOfUpdateServerTimestamp;
    private final SharedSQLiteStatement __preparedStmtOfUpdateUserSendingMessagesStatusToFailed;
    private final EntityDeletionOrUpdateAdapter<ChatMessage> __updateAdapterOfChatMessage;

    public ChatMessageDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfChatMessage = new EntityInsertionAdapter<ChatMessage>(__db) { // from class: com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR IGNORE INTO `ChatMessage` (`message_order`,`message_id`,`message_chat_id`,`message_thread_id`,`message_from_id`,`message_type`,`message_timestamp`,`message_server_received_timestamp`,`message_server_delay_timestamp`,`message_body`,`message_event`,`message_ack_type`,`message_read_by_list`,`message_received_by_list`,`message_last_owner`,`message_push_sender_name`,`message_is_push`,`push_received`,`push_tracked`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, ChatMessage chatMessage) {
                supportSQLiteStatement.bindLong(1, chatMessage.getOrder());
                supportSQLiteStatement.bindString(2, chatMessage.getId());
                if (chatMessage.getChatId() == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, chatMessage.getChatId());
                }
                if (chatMessage.getThreadId() == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, chatMessage.getThreadId());
                }
                if (chatMessage.getFromId() == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindString(5, chatMessage.getFromId());
                }
                if (chatMessage.getType() == null) {
                    supportSQLiteStatement.bindNull(6);
                } else {
                    supportSQLiteStatement.bindString(6, chatMessage.getType());
                }
                supportSQLiteStatement.bindLong(7, chatMessage.getTimestamp());
                if (chatMessage.getServerReceivedTimestamp() == null) {
                    supportSQLiteStatement.bindNull(8);
                } else {
                    supportSQLiteStatement.bindString(8, chatMessage.getServerReceivedTimestamp());
                }
                if (chatMessage.getServerDelayTimestamp() == null) {
                    supportSQLiteStatement.bindNull(9);
                } else {
                    supportSQLiteStatement.bindString(9, chatMessage.getServerDelayTimestamp());
                }
                if (chatMessage.getBody() == null) {
                    supportSQLiteStatement.bindNull(10);
                } else {
                    supportSQLiteStatement.bindString(10, chatMessage.getBody());
                }
                if (chatMessage.getEvent() == null) {
                    supportSQLiteStatement.bindNull(11);
                } else {
                    supportSQLiteStatement.bindString(11, chatMessage.getEvent());
                }
                if (chatMessage.getAckType() == null) {
                    supportSQLiteStatement.bindNull(12);
                } else {
                    supportSQLiteStatement.bindString(12, chatMessage.getAckType());
                }
                String strStringListToString = DBConverters.stringListToString(chatMessage.getReadBy());
                if (strStringListToString == null) {
                    supportSQLiteStatement.bindNull(13);
                } else {
                    supportSQLiteStatement.bindString(13, strStringListToString);
                }
                String strStringListToString2 = DBConverters.stringListToString(chatMessage.getReceivedBy());
                if (strStringListToString2 == null) {
                    supportSQLiteStatement.bindNull(14);
                } else {
                    supportSQLiteStatement.bindString(14, strStringListToString2);
                }
                Integer numValueOf = chatMessage.getLastMessageOwner() == null ? null : Integer.valueOf(chatMessage.getLastMessageOwner().booleanValue() ? 1 : 0);
                if (numValueOf == null) {
                    supportSQLiteStatement.bindNull(15);
                } else {
                    supportSQLiteStatement.bindLong(15, numValueOf.intValue());
                }
                if (chatMessage.getPushSenderName() == null) {
                    supportSQLiteStatement.bindNull(16);
                } else {
                    supportSQLiteStatement.bindString(16, chatMessage.getPushSenderName());
                }
                supportSQLiteStatement.bindLong(17, chatMessage.isPushMessage() ? 1L : 0L);
                supportSQLiteStatement.bindLong(18, chatMessage.isPushReceived() ? 1L : 0L);
                supportSQLiteStatement.bindLong(19, chatMessage.isPushTracked() ? 1L : 0L);
            }
        };
        this.__insertionAdapterOfChatMessage_1 = new EntityInsertionAdapter<ChatMessage>(__db) { // from class: com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao_Impl.2
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR ABORT INTO `ChatMessage` (`message_order`,`message_id`,`message_chat_id`,`message_thread_id`,`message_from_id`,`message_type`,`message_timestamp`,`message_server_received_timestamp`,`message_server_delay_timestamp`,`message_body`,`message_event`,`message_ack_type`,`message_read_by_list`,`message_received_by_list`,`message_last_owner`,`message_push_sender_name`,`message_is_push`,`push_received`,`push_tracked`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, ChatMessage chatMessage) {
                supportSQLiteStatement.bindLong(1, chatMessage.getOrder());
                supportSQLiteStatement.bindString(2, chatMessage.getId());
                if (chatMessage.getChatId() == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, chatMessage.getChatId());
                }
                if (chatMessage.getThreadId() == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, chatMessage.getThreadId());
                }
                if (chatMessage.getFromId() == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindString(5, chatMessage.getFromId());
                }
                if (chatMessage.getType() == null) {
                    supportSQLiteStatement.bindNull(6);
                } else {
                    supportSQLiteStatement.bindString(6, chatMessage.getType());
                }
                supportSQLiteStatement.bindLong(7, chatMessage.getTimestamp());
                if (chatMessage.getServerReceivedTimestamp() == null) {
                    supportSQLiteStatement.bindNull(8);
                } else {
                    supportSQLiteStatement.bindString(8, chatMessage.getServerReceivedTimestamp());
                }
                if (chatMessage.getServerDelayTimestamp() == null) {
                    supportSQLiteStatement.bindNull(9);
                } else {
                    supportSQLiteStatement.bindString(9, chatMessage.getServerDelayTimestamp());
                }
                if (chatMessage.getBody() == null) {
                    supportSQLiteStatement.bindNull(10);
                } else {
                    supportSQLiteStatement.bindString(10, chatMessage.getBody());
                }
                if (chatMessage.getEvent() == null) {
                    supportSQLiteStatement.bindNull(11);
                } else {
                    supportSQLiteStatement.bindString(11, chatMessage.getEvent());
                }
                if (chatMessage.getAckType() == null) {
                    supportSQLiteStatement.bindNull(12);
                } else {
                    supportSQLiteStatement.bindString(12, chatMessage.getAckType());
                }
                String strStringListToString = DBConverters.stringListToString(chatMessage.getReadBy());
                if (strStringListToString == null) {
                    supportSQLiteStatement.bindNull(13);
                } else {
                    supportSQLiteStatement.bindString(13, strStringListToString);
                }
                String strStringListToString2 = DBConverters.stringListToString(chatMessage.getReceivedBy());
                if (strStringListToString2 == null) {
                    supportSQLiteStatement.bindNull(14);
                } else {
                    supportSQLiteStatement.bindString(14, strStringListToString2);
                }
                Integer numValueOf = chatMessage.getLastMessageOwner() == null ? null : Integer.valueOf(chatMessage.getLastMessageOwner().booleanValue() ? 1 : 0);
                if (numValueOf == null) {
                    supportSQLiteStatement.bindNull(15);
                } else {
                    supportSQLiteStatement.bindLong(15, numValueOf.intValue());
                }
                if (chatMessage.getPushSenderName() == null) {
                    supportSQLiteStatement.bindNull(16);
                } else {
                    supportSQLiteStatement.bindString(16, chatMessage.getPushSenderName());
                }
                supportSQLiteStatement.bindLong(17, chatMessage.isPushMessage() ? 1L : 0L);
                supportSQLiteStatement.bindLong(18, chatMessage.isPushReceived() ? 1L : 0L);
                supportSQLiteStatement.bindLong(19, chatMessage.isPushTracked() ? 1L : 0L);
            }
        };
        this.__deletionAdapterOfChatMessage = new EntityDeletionOrUpdateAdapter<ChatMessage>(__db) { // from class: com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao_Impl.3
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "DELETE FROM `ChatMessage` WHERE `message_order` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(final SupportSQLiteStatement statement, final ChatMessage entity) {
                statement.bindLong(1, entity.getOrder());
            }
        };
        this.__updateAdapterOfChatMessage = new EntityDeletionOrUpdateAdapter<ChatMessage>(__db) { // from class: com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao_Impl.4
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "UPDATE OR ABORT `ChatMessage` SET `message_order` = ?,`message_id` = ?,`message_chat_id` = ?,`message_thread_id` = ?,`message_from_id` = ?,`message_type` = ?,`message_timestamp` = ?,`message_server_received_timestamp` = ?,`message_server_delay_timestamp` = ?,`message_body` = ?,`message_event` = ?,`message_ack_type` = ?,`message_read_by_list` = ?,`message_received_by_list` = ?,`message_last_owner` = ?,`message_push_sender_name` = ?,`message_is_push` = ?,`push_received` = ?,`push_tracked` = ? WHERE `message_order` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, ChatMessage chatMessage) {
                supportSQLiteStatement.bindLong(1, chatMessage.getOrder());
                supportSQLiteStatement.bindString(2, chatMessage.getId());
                if (chatMessage.getChatId() == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, chatMessage.getChatId());
                }
                if (chatMessage.getThreadId() == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, chatMessage.getThreadId());
                }
                if (chatMessage.getFromId() == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindString(5, chatMessage.getFromId());
                }
                if (chatMessage.getType() == null) {
                    supportSQLiteStatement.bindNull(6);
                } else {
                    supportSQLiteStatement.bindString(6, chatMessage.getType());
                }
                supportSQLiteStatement.bindLong(7, chatMessage.getTimestamp());
                if (chatMessage.getServerReceivedTimestamp() == null) {
                    supportSQLiteStatement.bindNull(8);
                } else {
                    supportSQLiteStatement.bindString(8, chatMessage.getServerReceivedTimestamp());
                }
                if (chatMessage.getServerDelayTimestamp() == null) {
                    supportSQLiteStatement.bindNull(9);
                } else {
                    supportSQLiteStatement.bindString(9, chatMessage.getServerDelayTimestamp());
                }
                if (chatMessage.getBody() == null) {
                    supportSQLiteStatement.bindNull(10);
                } else {
                    supportSQLiteStatement.bindString(10, chatMessage.getBody());
                }
                if (chatMessage.getEvent() == null) {
                    supportSQLiteStatement.bindNull(11);
                } else {
                    supportSQLiteStatement.bindString(11, chatMessage.getEvent());
                }
                if (chatMessage.getAckType() == null) {
                    supportSQLiteStatement.bindNull(12);
                } else {
                    supportSQLiteStatement.bindString(12, chatMessage.getAckType());
                }
                String strStringListToString = DBConverters.stringListToString(chatMessage.getReadBy());
                if (strStringListToString == null) {
                    supportSQLiteStatement.bindNull(13);
                } else {
                    supportSQLiteStatement.bindString(13, strStringListToString);
                }
                String strStringListToString2 = DBConverters.stringListToString(chatMessage.getReceivedBy());
                if (strStringListToString2 == null) {
                    supportSQLiteStatement.bindNull(14);
                } else {
                    supportSQLiteStatement.bindString(14, strStringListToString2);
                }
                Integer numValueOf = chatMessage.getLastMessageOwner() == null ? null : Integer.valueOf(chatMessage.getLastMessageOwner().booleanValue() ? 1 : 0);
                if (numValueOf == null) {
                    supportSQLiteStatement.bindNull(15);
                } else {
                    supportSQLiteStatement.bindLong(15, numValueOf.intValue());
                }
                if (chatMessage.getPushSenderName() == null) {
                    supportSQLiteStatement.bindNull(16);
                } else {
                    supportSQLiteStatement.bindString(16, chatMessage.getPushSenderName());
                }
                supportSQLiteStatement.bindLong(17, chatMessage.isPushMessage() ? 1L : 0L);
                supportSQLiteStatement.bindLong(18, chatMessage.isPushReceived() ? 1L : 0L);
                supportSQLiteStatement.bindLong(19, chatMessage.isPushTracked() ? 1L : 0L);
                supportSQLiteStatement.bindLong(20, chatMessage.getOrder());
            }
        };
        this.__preparedStmtOfUpdateMessageState = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao_Impl.5
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE ChatMessage SET message_ack_type = ? WHERE message_id = ? AND message_ack_type NOT LIKE 'Read'";
            }
        };
        this.__preparedStmtOfUpdateDeliveredMessagesToRead = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao_Impl.6
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE ChatMessage SET message_ack_type = ? WHERE (ChatMessage.message_from_id IS NULL OR ChatMessage.message_from_id NOT LIKE ?) AND ChatMessage.message_chat_id = ? AND (ChatMessage.message_ack_type IS NULL OR ChatMessage.message_ack_type LIKE 'Delivered' ) AND ChatMessage.message_event = 'MESSAGE' ";
            }
        };
        this.__preparedStmtOfDeleteAllMessagesFromChat = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao_Impl.7
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM ChatMessage WHERE ChatMessage.message_chat_id = ?";
            }
        };
        this.__preparedStmtOfDeleteAllMessagesFromThreadId = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao_Impl.8
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM ChatMessage WHERE ChatMessage.message_thread_id = ?";
            }
        };
        this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao_Impl.9
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM ChatMessage";
            }
        };
        this.__preparedStmtOfUpdateGroupMessageReadList = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao_Impl.10
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE ChatMessage SET message_read_by_list = (CASE WHEN message_read_by_list IS NULL THEN ? ELSE message_read_by_list || '|' || ? END) WHERE (message_read_by_list NOT LIKE '%'||?||'%' OR message_read_by_list IS NULL) AND message_chat_id = (SELECT ChatMessage.message_chat_id FROM ChatMessage WHERE ChatMessage.message_id = ?) AND ChatMessage.message_event = 'MESSAGE'";
            }
        };
        this.__preparedStmtOfUpdateGroupMessageReceivedList = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao_Impl.11
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE ChatMessage SET message_received_by_list = (CASE WHEN message_received_by_list IS NULL THEN ? ELSE message_received_by_list || '|' || ? END) WHERE (message_received_by_list NOT LIKE '%'||?||'%' OR message_received_by_list IS NULL) AND message_chat_id = (SELECT ChatMessage.message_chat_id FROM ChatMessage WHERE ChatMessage.message_id = ?)AND ChatMessage.message_event = 'MESSAGE'";
            }
        };
        this.__preparedStmtOfUpdatePushMessage = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao_Impl.12
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE ChatMessage SET message_from_id = ?, message_ack_type = ?, message_last_owner = ?, message_is_push = 0,message_timestamp = ?, message_server_received_timestamp = ?, message_server_delay_timestamp = ? WHERE message_id = ?";
            }
        };
        this.__preparedStmtOfUpdateServerTimestamp = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao_Impl.13
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE ChatMessage SET message_server_received_timestamp = ?, message_server_delay_timestamp = ? WHERE message_id = ?";
            }
        };
        this.__preparedStmtOfDeleteMessage = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao_Impl.14
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM ChatMessage WHERE ChatMessage.message_id = ? AND ChatMessage.message_event = 'MESSAGE'";
            }
        };
        this.__preparedStmtOfUpdateUserSendingMessagesStatusToFailed = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao_Impl.15
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE ChatMessage SET message_ack_type = 'Failed' WHERE message_ack_type = 'Sending' AND message_from_id IS ?";
            }
        };
        this.__preparedStmtOfUpdateNonUserSendingMessagesStatusToFailed = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao_Impl.16
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE ChatMessage SET message_ack_type = 'Failed' WHERE message_ack_type = 'Sending' AND (message_event = 'ACTION_EVENT' OR message_event = 'GROUP_CHAT_INVITATION' OR message_event = 'NICKNAME_CHANGE')";
            }
        };
        this.__preparedStmtOfUpdateGroupChatInvitationToReceived = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao_Impl.17
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE ChatMessage SET message_ack_type = 'Delivered' WHERE message_chat_id = ? AND message_from_id = ? AND message_event = 'GROUP_CHAT_INVITATION'";
            }
        };
        this.__preparedStmtOfDeleteGroupInvitationMessage = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao_Impl.18
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM ChatMessage WHERE message_chat_id = ? AND message_from_id = ? AND message_type = 'normal'";
            }
        };
        this.__preparedStmtOfUpdateMessagePushTracked = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao_Impl.19
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE ChatMessage SET push_tracked = ?, push_received = 1 WHERE message_id = ?";
            }
        };
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao
    public void insert(final ChatMessage... entityToInsert) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfChatMessage.insert(entityToInsert);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao
    public void updateMessageState(final String messageId, final String messageState) {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfUpdateMessageState.acquire();
        supportSQLiteStatementAcquire.bindString(1, messageState);
        supportSQLiteStatementAcquire.bindString(2, messageId);
        try {
            this.__db.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                this.__db.endTransaction();
                this.__preparedStmtOfUpdateMessageState.release(supportSQLiteStatementAcquire);
            } catch (Throwable th) {
                this.__db.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            this.__preparedStmtOfUpdateMessageState.release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao
    public void updateDeliveredMessagesToRead(final String chatId, final String messageState, final long loggedUserId) {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfUpdateDeliveredMessagesToRead.acquire();
        supportSQLiteStatementAcquire.bindString(1, messageState);
        supportSQLiteStatementAcquire.bindLong(2, loggedUserId);
        supportSQLiteStatementAcquire.bindString(3, chatId);
        try {
            this.__db.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                this.__db.endTransaction();
                this.__preparedStmtOfUpdateDeliveredMessagesToRead.release(supportSQLiteStatementAcquire);
            } catch (Throwable th) {
                this.__db.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            this.__preparedStmtOfUpdateDeliveredMessagesToRead.release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao
    public void deleteAllMessagesFromChat(final String chatId) {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfDeleteAllMessagesFromChat.acquire();
        supportSQLiteStatementAcquire.bindString(1, chatId);
        try {
            this.__db.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                this.__db.endTransaction();
                this.__preparedStmtOfDeleteAllMessagesFromChat.release(supportSQLiteStatementAcquire);
            } catch (Throwable th) {
                this.__db.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            this.__preparedStmtOfDeleteAllMessagesFromChat.release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao
    public void deleteAllMessagesFromThreadId(final String threadId) {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfDeleteAllMessagesFromThreadId.acquire();
        supportSQLiteStatementAcquire.bindString(1, threadId);
        try {
            this.__db.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                this.__db.endTransaction();
                this.__preparedStmtOfDeleteAllMessagesFromThreadId.release(supportSQLiteStatementAcquire);
            } catch (Throwable th) {
                this.__db.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            this.__preparedStmtOfDeleteAllMessagesFromThreadId.release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao
    public void updateGroupMessageReadList(final String contactId, final String messageId) {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfUpdateGroupMessageReadList.acquire();
        supportSQLiteStatementAcquire.bindString(1, contactId);
        supportSQLiteStatementAcquire.bindString(2, contactId);
        supportSQLiteStatementAcquire.bindString(3, contactId);
        supportSQLiteStatementAcquire.bindString(4, messageId);
        try {
            this.__db.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                this.__db.endTransaction();
                this.__preparedStmtOfUpdateGroupMessageReadList.release(supportSQLiteStatementAcquire);
            } catch (Throwable th) {
                this.__db.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            this.__preparedStmtOfUpdateGroupMessageReadList.release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao
    public void updateGroupMessageReceivedList(final String contactId, final String messageId) {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfUpdateGroupMessageReceivedList.acquire();
        supportSQLiteStatementAcquire.bindString(1, contactId);
        supportSQLiteStatementAcquire.bindString(2, contactId);
        supportSQLiteStatementAcquire.bindString(3, contactId);
        supportSQLiteStatementAcquire.bindString(4, messageId);
        try {
            this.__db.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                this.__db.endTransaction();
                this.__preparedStmtOfUpdateGroupMessageReceivedList.release(supportSQLiteStatementAcquire);
            } catch (Throwable th) {
                this.__db.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            this.__preparedStmtOfUpdateGroupMessageReceivedList.release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao
    public void updatePushMessage(String str, String str2, String str3, long j, String str4, String str5, Boolean bool) {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfUpdatePushMessage.acquire();
        supportSQLiteStatementAcquire.bindString(1, str2);
        supportSQLiteStatementAcquire.bindString(2, str3);
        Integer numValueOf = bool == null ? null : Integer.valueOf(bool.booleanValue() ? 1 : 0);
        if (numValueOf == null) {
            supportSQLiteStatementAcquire.bindNull(3);
        } else {
            supportSQLiteStatementAcquire.bindLong(3, numValueOf.intValue());
        }
        supportSQLiteStatementAcquire.bindLong(4, j);
        supportSQLiteStatementAcquire.bindString(5, str4);
        supportSQLiteStatementAcquire.bindString(6, str5);
        supportSQLiteStatementAcquire.bindString(7, str);
        try {
            this.__db.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                this.__db.endTransaction();
                this.__preparedStmtOfUpdatePushMessage.release(supportSQLiteStatementAcquire);
            } catch (Throwable th) {
                this.__db.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            this.__preparedStmtOfUpdatePushMessage.release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao
    public void updateServerTimestamp(final String messageId, final String serverReceivedTimestamp, final String serverDelayTimestamp) {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfUpdateServerTimestamp.acquire();
        supportSQLiteStatementAcquire.bindString(1, serverReceivedTimestamp);
        supportSQLiteStatementAcquire.bindString(2, serverDelayTimestamp);
        supportSQLiteStatementAcquire.bindString(3, messageId);
        try {
            this.__db.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                this.__db.endTransaction();
                this.__preparedStmtOfUpdateServerTimestamp.release(supportSQLiteStatementAcquire);
            } catch (Throwable th) {
                this.__db.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            this.__preparedStmtOfUpdateServerTimestamp.release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao
    public void deleteMessage(final String messageId) {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfDeleteMessage.acquire();
        supportSQLiteStatementAcquire.bindString(1, messageId);
        try {
            this.__db.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                this.__db.endTransaction();
                this.__preparedStmtOfDeleteMessage.release(supportSQLiteStatementAcquire);
            } catch (Throwable th) {
                this.__db.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            this.__preparedStmtOfDeleteMessage.release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao
    public void updateUserSendingMessagesStatusToFailed(final long loggedUserId) {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfUpdateUserSendingMessagesStatusToFailed.acquire();
        supportSQLiteStatementAcquire.bindLong(1, loggedUserId);
        try {
            this.__db.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                this.__db.endTransaction();
                this.__preparedStmtOfUpdateUserSendingMessagesStatusToFailed.release(supportSQLiteStatementAcquire);
            } catch (Throwable th) {
                this.__db.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            this.__preparedStmtOfUpdateUserSendingMessagesStatusToFailed.release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao
    public void updateNonUserSendingMessagesStatusToFailed() {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfUpdateNonUserSendingMessagesStatusToFailed.acquire();
        try {
            this.__db.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                this.__db.endTransaction();
                this.__preparedStmtOfUpdateNonUserSendingMessagesStatusToFailed.release(supportSQLiteStatementAcquire);
            } catch (Throwable th) {
                this.__db.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            this.__preparedStmtOfUpdateNonUserSendingMessagesStatusToFailed.release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao
    public void updateGroupChatInvitationToReceived(final String groupId, final String sender) {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfUpdateGroupChatInvitationToReceived.acquire();
        supportSQLiteStatementAcquire.bindString(1, groupId);
        supportSQLiteStatementAcquire.bindString(2, sender);
        try {
            this.__db.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                this.__db.endTransaction();
                this.__preparedStmtOfUpdateGroupChatInvitationToReceived.release(supportSQLiteStatementAcquire);
            } catch (Throwable th) {
                this.__db.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            this.__preparedStmtOfUpdateGroupChatInvitationToReceived.release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao
    public void deleteGroupInvitationMessage(final String groupId, final String localPartJid) {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfDeleteGroupInvitationMessage.acquire();
        supportSQLiteStatementAcquire.bindString(1, groupId);
        supportSQLiteStatementAcquire.bindString(2, localPartJid);
        try {
            this.__db.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                this.__db.endTransaction();
                this.__preparedStmtOfDeleteGroupInvitationMessage.release(supportSQLiteStatementAcquire);
            } catch (Throwable th) {
                this.__db.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            this.__preparedStmtOfDeleteGroupInvitationMessage.release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao
    public void updateMessagePushTracked(String str, boolean z) {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfUpdateMessagePushTracked.acquire();
        supportSQLiteStatementAcquire.bindLong(1, z ? 1L : 0L);
        supportSQLiteStatementAcquire.bindString(2, str);
        try {
            this.__db.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                this.__db.endTransaction();
                this.__preparedStmtOfUpdateMessagePushTracked.release(supportSQLiteStatementAcquire);
            } catch (Throwable th) {
                this.__db.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            this.__preparedStmtOfUpdateMessagePushTracked.release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao
    public LiveData<List<ChatItemMessage>> getChatMessages(final long loggedUserId, final String chatId) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT CM.message_body AS message, CM.message_timestamp AS timeStamp, CM.message_type AS chatType, Contact.contact_nickname AS nickNameFrom, CM.message_id AS stanzaId, CM.message_event AS eventType,CM.message_ack_type AS msnStatus,CM.message_from_id AS fromLocalPartJid, CM.message_last_owner AS lastMessageOwner, CM.message_thread_id AS threadId , (SELECT GROUP_CONCAT(contact_nickname, '|') FROM (SELECT Contact.contact_nickname FROM Contact JOIN ChatMessage ON ChatMessage.message_read_by_list LIKE '%'|| Contact.contact_id||'%' WHERE ChatMessage.message_id = CM.message_id ORDER BY Contact.contact_nickname)) as readByContactList, (SELECT GROUP_CONCAT(contact_nickname, '|') FROM (SELECT Contact.contact_nickname FROM Contact JOIN ChatMessage ON ChatMessage.message_received_by_list LIKE '%'|| Contact.contact_id||'%' WHERE ChatMessage.message_id = CM.message_id ORDER BY Contact.contact_nickname)) as receivedByContactList, (CASE CM.message_from_id WHEN ? THEN 1 ELSE 0 END) as ownMsn FROM ChatMessage AS CM LEFT JOIN Contact ON CM.message_from_id = Contact.contact_id WHERE CM.message_chat_id = ? AND CM.message_from_id IS NOT NULL AND CM.message_is_push = 0 AND CM.message_event NOT LIKE 'GROUP_CHAT_INVITATION'ORDER BY CM.message_order ", 2);
        roomSQLiteQueryAcquire.bindLong(1, loggedUserId);
        roomSQLiteQueryAcquire.bindString(2, chatId);
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"Contact", "ChatMessage"}, false, new Callable<List<ChatItemMessage>>() { // from class: com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao_Impl.20
            @Override // java.util.concurrent.Callable
            public List<ChatItemMessage> call() throws Exception {
                Boolean boolValueOf;
                Cursor cursorQuery = DBUtil.query(ChatMessageDao_Impl.this.__db, roomSQLiteQueryAcquire, false, null);
                try {
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        ChatItemMessage chatItemMessage = new ChatItemMessage();
                        chatItemMessage.setMessage(cursorQuery.getString(0));
                        boolean z = true;
                        chatItemMessage.setTimeStamp(cursorQuery.getLong(1));
                        chatItemMessage.setChatType(cursorQuery.getString(2));
                        chatItemMessage.setNickNameFrom(cursorQuery.getString(3));
                        chatItemMessage.setStanzaId(cursorQuery.getString(4));
                        chatItemMessage.setEventType(cursorQuery.getString(5));
                        chatItemMessage.setMsnStatus(cursorQuery.getString(6));
                        chatItemMessage.setFromLocalPartJid(cursorQuery.getString(7));
                        Integer numValueOf = cursorQuery.isNull(8) ? null : Integer.valueOf(cursorQuery.getInt(8));
                        if (numValueOf == null) {
                            boolValueOf = null;
                        } else {
                            boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                        }
                        chatItemMessage.setLastMessageOwner(boolValueOf);
                        chatItemMessage.setThreadId(cursorQuery.getString(9));
                        chatItemMessage.setReadByContactList(DBConverters.stringToStringList(cursorQuery.isNull(10) ? null : cursorQuery.getString(10)));
                        chatItemMessage.setReceivedByContactList(DBConverters.stringToStringList(cursorQuery.isNull(11) ? null : cursorQuery.getString(11)));
                        if (cursorQuery.getInt(12) == 0) {
                            z = false;
                        }
                        chatItemMessage.setOwnMsn(z);
                        arrayList.add(chatItemMessage);
                    }
                    return arrayList;
                } finally {
                    cursorQuery.close();
                }
            }

            protected void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao
    public int getThreadMessagesCount(final String threadId) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM ChatMessage WHERE ChatMessage.message_thread_id = ?", 1);
        roomSQLiteQueryAcquire.bindString(1, threadId);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            return cursorQuery.moveToFirst() ? cursorQuery.getInt(0) : 0;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao
    public ChatMessage getbyId(final String msgId) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        ChatMessage chatMessage;
        Boolean boolValueOf;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM ChatMessage WHERE ChatMessage.message_id = ?", 1);
        roomSQLiteQueryAcquire.bindString(1, msgId);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_order");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_chat_id");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_thread_id");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_from_id");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_type");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_timestamp");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_server_received_timestamp");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_server_delay_timestamp");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_body");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_event");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_ack_type");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_read_by_list");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_received_by_list");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_last_owner");
                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_push_sender_name");
                int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_is_push");
                int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "push_received");
                int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "push_tracked");
                if (cursorQuery.moveToFirst()) {
                    ChatMessage chatMessage2 = new ChatMessage();
                    chatMessage2.setOrder(cursorQuery.getInt(columnIndexOrThrow));
                    chatMessage2.setId(cursorQuery.getString(columnIndexOrThrow2));
                    chatMessage2.setChatId(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    chatMessage2.setThreadId(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                    chatMessage2.setFromId(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                    chatMessage2.setType(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    chatMessage2.setTimestamp(cursorQuery.getLong(columnIndexOrThrow7));
                    chatMessage2.setServerReceivedTimestamp(cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8));
                    chatMessage2.setServerDelayTimestamp(cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9));
                    chatMessage2.setBody(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    chatMessage2.setEvent(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                    chatMessage2.setAckType(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                    chatMessage2.setReadBy(DBConverters.stringToStringList(cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13)));
                    chatMessage2.setReceivedBy(DBConverters.stringToStringList(cursorQuery.isNull(columnIndexOrThrow14) ? null : cursorQuery.getString(columnIndexOrThrow14)));
                    Integer numValueOf = cursorQuery.isNull(columnIndexOrThrow15) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow15));
                    if (numValueOf == null) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                    }
                    chatMessage2.setLastMessageOwner(boolValueOf);
                    chatMessage2.setPushSenderName(cursorQuery.isNull(columnIndexOrThrow16) ? null : cursorQuery.getString(columnIndexOrThrow16));
                    chatMessage2.setPushMessage(cursorQuery.getInt(columnIndexOrThrow17) != 0);
                    chatMessage2.setPushReceived(cursorQuery.getInt(columnIndexOrThrow18) != 0);
                    chatMessage2.setPushTracked(cursorQuery.getInt(columnIndexOrThrow19) != 0);
                    chatMessage = chatMessage2;
                } else {
                    chatMessage = null;
                }
                cursorQuery.close();
                roomSQLiteQuery.release();
                return chatMessage;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao
    public ChatMessage getChatMessage(final String id) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        ChatMessage chatMessage;
        Boolean boolValueOf;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM ChatMessage WHERE ChatMessage.message_id = ?", 1);
        roomSQLiteQueryAcquire.bindString(1, id);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_order");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_chat_id");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_thread_id");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_from_id");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_type");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_timestamp");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_server_received_timestamp");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_server_delay_timestamp");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_body");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_event");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_ack_type");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_read_by_list");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_received_by_list");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_last_owner");
                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_push_sender_name");
                int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_is_push");
                int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "push_received");
                int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "push_tracked");
                if (cursorQuery.moveToFirst()) {
                    ChatMessage chatMessage2 = new ChatMessage();
                    chatMessage2.setOrder(cursorQuery.getInt(columnIndexOrThrow));
                    chatMessage2.setId(cursorQuery.getString(columnIndexOrThrow2));
                    chatMessage2.setChatId(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    chatMessage2.setThreadId(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                    chatMessage2.setFromId(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                    chatMessage2.setType(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    chatMessage2.setTimestamp(cursorQuery.getLong(columnIndexOrThrow7));
                    chatMessage2.setServerReceivedTimestamp(cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8));
                    chatMessage2.setServerDelayTimestamp(cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9));
                    chatMessage2.setBody(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    chatMessage2.setEvent(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                    chatMessage2.setAckType(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                    chatMessage2.setReadBy(DBConverters.stringToStringList(cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13)));
                    chatMessage2.setReceivedBy(DBConverters.stringToStringList(cursorQuery.isNull(columnIndexOrThrow14) ? null : cursorQuery.getString(columnIndexOrThrow14)));
                    Integer numValueOf = cursorQuery.isNull(columnIndexOrThrow15) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow15));
                    if (numValueOf == null) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                    }
                    chatMessage2.setLastMessageOwner(boolValueOf);
                    chatMessage2.setPushSenderName(cursorQuery.isNull(columnIndexOrThrow16) ? null : cursorQuery.getString(columnIndexOrThrow16));
                    chatMessage2.setPushMessage(cursorQuery.getInt(columnIndexOrThrow17) != 0);
                    chatMessage2.setPushReceived(cursorQuery.getInt(columnIndexOrThrow18) != 0);
                    chatMessage2.setPushTracked(cursorQuery.getInt(columnIndexOrThrow19) != 0);
                    chatMessage = chatMessage2;
                } else {
                    chatMessage = null;
                }
                cursorQuery.close();
                roomSQLiteQuery.release();
                return chatMessage;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao
    public ChatMessage getSystemMessage(final String systemType) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        ChatMessage chatMessage;
        Boolean boolValueOf;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM ChatMessage WHERE ChatMessage.message_type = ?", 1);
        roomSQLiteQueryAcquire.bindString(1, systemType);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_order");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_chat_id");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_thread_id");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_from_id");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_type");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_timestamp");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_server_received_timestamp");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_server_delay_timestamp");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_body");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_event");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_ack_type");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_read_by_list");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_received_by_list");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_last_owner");
                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_push_sender_name");
                int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_is_push");
                int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "push_received");
                int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "push_tracked");
                if (cursorQuery.moveToFirst()) {
                    ChatMessage chatMessage2 = new ChatMessage();
                    chatMessage2.setOrder(cursorQuery.getInt(columnIndexOrThrow));
                    chatMessage2.setId(cursorQuery.getString(columnIndexOrThrow2));
                    chatMessage2.setChatId(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    chatMessage2.setThreadId(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                    chatMessage2.setFromId(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                    chatMessage2.setType(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    chatMessage2.setTimestamp(cursorQuery.getLong(columnIndexOrThrow7));
                    chatMessage2.setServerReceivedTimestamp(cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8));
                    chatMessage2.setServerDelayTimestamp(cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9));
                    chatMessage2.setBody(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    chatMessage2.setEvent(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                    chatMessage2.setAckType(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                    chatMessage2.setReadBy(DBConverters.stringToStringList(cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13)));
                    chatMessage2.setReceivedBy(DBConverters.stringToStringList(cursorQuery.isNull(columnIndexOrThrow14) ? null : cursorQuery.getString(columnIndexOrThrow14)));
                    Integer numValueOf = cursorQuery.isNull(columnIndexOrThrow15) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow15));
                    if (numValueOf == null) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                    }
                    chatMessage2.setLastMessageOwner(boolValueOf);
                    chatMessage2.setPushSenderName(cursorQuery.isNull(columnIndexOrThrow16) ? null : cursorQuery.getString(columnIndexOrThrow16));
                    chatMessage2.setPushMessage(cursorQuery.getInt(columnIndexOrThrow17) != 0);
                    chatMessage2.setPushReceived(cursorQuery.getInt(columnIndexOrThrow18) != 0);
                    chatMessage2.setPushTracked(cursorQuery.getInt(columnIndexOrThrow19) != 0);
                    chatMessage = chatMessage2;
                } else {
                    chatMessage = null;
                }
                cursorQuery.close();
                roomSQLiteQuery.release();
                return chatMessage;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao
    public List<ChatUnreadMessage> getUnreadMessages(final String loggedUserId) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT ChatMessage.message_id AS id, ChatMessage.message_chat_id AS chatId, (CASE WHEN Contact.contact_nickname IS NULL THEN ChatMessage.message_push_sender_name ELSE Contact.contact_nickname END) AS sender,ChatMessage.message_body AS text, ChatMessage.message_timestamp AS timestamp, ChatMessage.push_tracked AS pushTracked, ChatMessage.message_is_push AS pushReceived, (CASE ChatMessage.message_type WHEN 'groupchat' THEN 1 ELSE 0 END) AS isGroup FROM ChatMessage LEFT JOIN Contact ON Contact.contact_id = ChatMessage.message_from_id WHERE ChatMessage.message_event = 'MESSAGE' AND ChatMessage.message_from_id IS NOT ? AND (ChatMessage.message_ack_type IS NULL OR ChatMessage.message_ack_type NOT LIKE 'Read' )ORDER BY ChatMessage.message_order", 1);
        roomSQLiteQueryAcquire.bindString(1, loggedUserId);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                ChatUnreadMessage chatUnreadMessage = new ChatUnreadMessage();
                chatUnreadMessage.setId(cursorQuery.getString(0));
                chatUnreadMessage.setChatId(cursorQuery.getString(1));
                chatUnreadMessage.setSender(cursorQuery.getString(2));
                chatUnreadMessage.setText(cursorQuery.getString(3));
                chatUnreadMessage.setTimestamp(cursorQuery.getLong(4));
                chatUnreadMessage.setPushTracked(cursorQuery.getInt(5) != 0);
                chatUnreadMessage.setPushReceived(cursorQuery.getInt(6) != 0);
                chatUnreadMessage.setGroup(cursorQuery.getInt(7) != 0);
                arrayList.add(chatUnreadMessage);
            }
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
            return arrayList;
        } catch (Throwable th) {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
            throw th;
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao
    public ChatUnreadMessage getUnreadMessage(final String messageId) {
        boolean z = true;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT ChatMessage.message_id AS id, ChatMessage.message_chat_id AS chatId, (CASE WHEN Contact.contact_nickname IS NULL THEN ChatMessage.message_push_sender_name ELSE Contact.contact_nickname END) AS sender,ChatMessage.message_body AS text, ChatMessage.message_timestamp AS timestamp, ChatMessage.push_tracked AS pushTracked, ChatMessage.push_received AS pushReceived, (CASE ChatMessage.message_type WHEN 'groupchat' THEN 1 ELSE 0 END) AS isGroup FROM ChatMessage LEFT JOIN Contact ON Contact.contact_id = ChatMessage.message_from_id WHERE ChatMessage.message_id = ? AND (ChatMessage.message_ack_type IS NULL OR ChatMessage.message_ack_type NOT LIKE 'Read' )", 1);
        roomSQLiteQueryAcquire.bindString(1, messageId);
        this.__db.assertNotSuspendingTransaction();
        ChatUnreadMessage chatUnreadMessage = null;
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            if (cursorQuery.moveToFirst()) {
                chatUnreadMessage = new ChatUnreadMessage();
                chatUnreadMessage.setId(cursorQuery.getString(0));
                chatUnreadMessage.setChatId(cursorQuery.getString(1));
                chatUnreadMessage.setSender(cursorQuery.getString(2));
                chatUnreadMessage.setText(cursorQuery.getString(3));
                chatUnreadMessage.setTimestamp(cursorQuery.getLong(4));
                chatUnreadMessage.setPushTracked(cursorQuery.getInt(5) != 0);
                chatUnreadMessage.setPushReceived(cursorQuery.getInt(6) != 0);
                if (cursorQuery.getInt(7) == 0) {
                    z = false;
                }
                chatUnreadMessage.setGroup(z);
            }
            return chatUnreadMessage;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao
    public LiveData<Integer> getUnreadMessagesCountLiveData(final String loggedUserId) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT COUNT(ChatMessage.message_id) FROM ChatMessage LEFT JOIN Contact ON Contact.contact_id = ChatMessage.message_from_id WHERE ChatMessage.message_event = 'MESSAGE' AND ChatMessage.message_from_id IS NOT ? AND (ChatMessage.message_ack_type IS NULL OR ChatMessage.message_ack_type NOT LIKE 'Read' )AND ChatMessage.message_is_push = 0 ORDER BY ChatMessage.message_order", 1);
        roomSQLiteQueryAcquire.bindString(1, loggedUserId);
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"ChatMessage", "Contact"}, false, new Callable<Integer>() { // from class: com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao_Impl.23
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Integer call() throws Exception {
                Integer numValueOf = null;
                Cursor cursorQuery = DBUtil.query(ChatMessageDao_Impl.this.__db, roomSQLiteQueryAcquire, false, null);
                try {
                    if (cursorQuery.moveToFirst() && !cursorQuery.isNull(0)) {
                        numValueOf = Integer.valueOf(cursorQuery.getInt(0));
                    }
                    return numValueOf;
                } finally {
                    cursorQuery.close();
                }
            }

            protected void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao
    public ChatMessage getLastMessage(final String chatId) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        ChatMessage chatMessage;
        Boolean boolValueOf;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM ChatMessage WHERE ChatMessage.message_chat_id = ? AND ChatMessage.message_event = 'MESSAGE' GROUP BY ChatMessage.message_chat_id HAVING MAX(ChatMessage.message_order)", 1);
        roomSQLiteQueryAcquire.bindString(1, chatId);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_order");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_chat_id");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_thread_id");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_from_id");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_type");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_timestamp");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_server_received_timestamp");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_server_delay_timestamp");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_body");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_event");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_ack_type");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_read_by_list");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_received_by_list");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_last_owner");
                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_push_sender_name");
                int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_is_push");
                int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "push_received");
                int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "push_tracked");
                if (cursorQuery.moveToFirst()) {
                    ChatMessage chatMessage2 = new ChatMessage();
                    chatMessage2.setOrder(cursorQuery.getInt(columnIndexOrThrow));
                    chatMessage2.setId(cursorQuery.getString(columnIndexOrThrow2));
                    chatMessage2.setChatId(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    chatMessage2.setThreadId(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                    chatMessage2.setFromId(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                    chatMessage2.setType(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    chatMessage2.setTimestamp(cursorQuery.getLong(columnIndexOrThrow7));
                    chatMessage2.setServerReceivedTimestamp(cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8));
                    chatMessage2.setServerDelayTimestamp(cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9));
                    chatMessage2.setBody(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    chatMessage2.setEvent(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                    chatMessage2.setAckType(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                    chatMessage2.setReadBy(DBConverters.stringToStringList(cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13)));
                    chatMessage2.setReceivedBy(DBConverters.stringToStringList(cursorQuery.isNull(columnIndexOrThrow14) ? null : cursorQuery.getString(columnIndexOrThrow14)));
                    Integer numValueOf = cursorQuery.isNull(columnIndexOrThrow15) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow15));
                    if (numValueOf == null) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                    }
                    chatMessage2.setLastMessageOwner(boolValueOf);
                    chatMessage2.setPushSenderName(cursorQuery.isNull(columnIndexOrThrow16) ? null : cursorQuery.getString(columnIndexOrThrow16));
                    chatMessage2.setPushMessage(cursorQuery.getInt(columnIndexOrThrow17) != 0);
                    chatMessage2.setPushReceived(cursorQuery.getInt(columnIndexOrThrow18) != 0);
                    chatMessage2.setPushTracked(cursorQuery.getInt(columnIndexOrThrow19) != 0);
                    chatMessage = chatMessage2;
                } else {
                    chatMessage = null;
                }
                cursorQuery.close();
                roomSQLiteQuery.release();
                return chatMessage;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao
    public ChatMessage getLastNonPushMessage(final String chatId) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        ChatMessage chatMessage;
        Boolean boolValueOf;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM ChatMessage WHERE ChatMessage.message_chat_id = ? AND ChatMessage.message_is_push = 0 AND ChatMessage.message_event = 'MESSAGE' GROUP BY ChatMessage.message_chat_id HAVING MAX(ChatMessage.message_order)", 1);
        roomSQLiteQueryAcquire.bindString(1, chatId);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_order");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_chat_id");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_thread_id");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_from_id");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_type");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_timestamp");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_server_received_timestamp");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_server_delay_timestamp");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_body");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_event");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_ack_type");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_read_by_list");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_received_by_list");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_last_owner");
                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_push_sender_name");
                int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_is_push");
                int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "push_received");
                int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "push_tracked");
                if (cursorQuery.moveToFirst()) {
                    ChatMessage chatMessage2 = new ChatMessage();
                    chatMessage2.setOrder(cursorQuery.getInt(columnIndexOrThrow));
                    chatMessage2.setId(cursorQuery.getString(columnIndexOrThrow2));
                    chatMessage2.setChatId(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    chatMessage2.setThreadId(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                    chatMessage2.setFromId(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                    chatMessage2.setType(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    chatMessage2.setTimestamp(cursorQuery.getLong(columnIndexOrThrow7));
                    chatMessage2.setServerReceivedTimestamp(cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8));
                    chatMessage2.setServerDelayTimestamp(cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9));
                    chatMessage2.setBody(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    chatMessage2.setEvent(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                    chatMessage2.setAckType(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                    chatMessage2.setReadBy(DBConverters.stringToStringList(cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13)));
                    chatMessage2.setReceivedBy(DBConverters.stringToStringList(cursorQuery.isNull(columnIndexOrThrow14) ? null : cursorQuery.getString(columnIndexOrThrow14)));
                    Integer numValueOf = cursorQuery.isNull(columnIndexOrThrow15) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow15));
                    if (numValueOf == null) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                    }
                    chatMessage2.setLastMessageOwner(boolValueOf);
                    chatMessage2.setPushSenderName(cursorQuery.isNull(columnIndexOrThrow16) ? null : cursorQuery.getString(columnIndexOrThrow16));
                    chatMessage2.setPushMessage(cursorQuery.getInt(columnIndexOrThrow17) != 0);
                    chatMessage2.setPushReceived(cursorQuery.getInt(columnIndexOrThrow18) != 0);
                    chatMessage2.setPushTracked(cursorQuery.getInt(columnIndexOrThrow19) != 0);
                    chatMessage = chatMessage2;
                } else {
                    chatMessage = null;
                }
                cursorQuery.close();
                roomSQLiteQuery.release();
                return chatMessage;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao
    public ChatMessage getPreviousMessage(final String chatId, final int order) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        ChatMessage chatMessage;
        Boolean boolValueOf;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM ChatMessage WHERE ChatMessage.message_chat_id = ? AND ChatMessage.message_order < ? ORDER BY ChatMessage.message_order DESC LIMIT 1", 2);
        roomSQLiteQueryAcquire.bindString(1, chatId);
        roomSQLiteQueryAcquire.bindLong(2, order);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_order");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_chat_id");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_thread_id");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_from_id");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_type");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_timestamp");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_server_received_timestamp");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_server_delay_timestamp");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_body");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_event");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_ack_type");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_read_by_list");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_received_by_list");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_last_owner");
                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_push_sender_name");
                int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_is_push");
                int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "push_received");
                int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "push_tracked");
                if (cursorQuery.moveToFirst()) {
                    ChatMessage chatMessage2 = new ChatMessage();
                    chatMessage2.setOrder(cursorQuery.getInt(columnIndexOrThrow));
                    chatMessage2.setId(cursorQuery.getString(columnIndexOrThrow2));
                    chatMessage2.setChatId(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    chatMessage2.setThreadId(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                    chatMessage2.setFromId(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                    chatMessage2.setType(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    chatMessage2.setTimestamp(cursorQuery.getLong(columnIndexOrThrow7));
                    chatMessage2.setServerReceivedTimestamp(cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8));
                    chatMessage2.setServerDelayTimestamp(cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9));
                    chatMessage2.setBody(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    chatMessage2.setEvent(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                    chatMessage2.setAckType(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                    chatMessage2.setReadBy(DBConverters.stringToStringList(cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13)));
                    chatMessage2.setReceivedBy(DBConverters.stringToStringList(cursorQuery.isNull(columnIndexOrThrow14) ? null : cursorQuery.getString(columnIndexOrThrow14)));
                    Integer numValueOf = cursorQuery.isNull(columnIndexOrThrow15) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow15));
                    if (numValueOf == null) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                    }
                    chatMessage2.setLastMessageOwner(boolValueOf);
                    chatMessage2.setPushSenderName(cursorQuery.isNull(columnIndexOrThrow16) ? null : cursorQuery.getString(columnIndexOrThrow16));
                    chatMessage2.setPushMessage(cursorQuery.getInt(columnIndexOrThrow17) != 0);
                    chatMessage2.setPushReceived(cursorQuery.getInt(columnIndexOrThrow18) != 0);
                    chatMessage2.setPushTracked(cursorQuery.getInt(columnIndexOrThrow19) != 0);
                    chatMessage = chatMessage2;
                } else {
                    chatMessage = null;
                }
                cursorQuery.close();
                roomSQLiteQuery.release();
                return chatMessage;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao
    public Boolean isGroupChatMessage(final String messageId) {
        boolean z = true;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT (CASE ChatMessage.message_type WHEN 'groupchat' THEN 1 ELSE 0 END) FROM ChatMessage WHERE ChatMessage.message_id = ?", 1);
        roomSQLiteQueryAcquire.bindString(1, messageId);
        this.__db.assertNotSuspendingTransaction();
        Boolean boolValueOf = null;
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            if (cursorQuery.moveToFirst()) {
                Integer numValueOf = cursorQuery.isNull(0) ? null : Integer.valueOf(cursorQuery.getInt(0));
                if (numValueOf != null) {
                    if (numValueOf.intValue() == 0) {
                        z = false;
                    }
                    boolValueOf = Boolean.valueOf(z);
                }
            }
            return boolValueOf;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao
    public List<ChatMessage> getGroupChatInvitationMessagesWithFailedStatus() throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        Boolean boolValueOf;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM ChatMessage WHERE (message_ack_type = 'Failed') AND message_event = 'GROUP_CHAT_INVITATION'", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_order");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_chat_id");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_thread_id");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_from_id");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_type");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_timestamp");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_server_received_timestamp");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_server_delay_timestamp");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_body");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_event");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_ack_type");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_read_by_list");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_received_by_list");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_last_owner");
                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_push_sender_name");
                int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_is_push");
                int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "push_received");
                int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "push_tracked");
                int i = columnIndexOrThrow14;
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    ChatMessage chatMessage = new ChatMessage();
                    ArrayList arrayList2 = arrayList;
                    chatMessage.setOrder(cursorQuery.getInt(columnIndexOrThrow));
                    chatMessage.setId(cursorQuery.getString(columnIndexOrThrow2));
                    chatMessage.setChatId(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    chatMessage.setThreadId(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                    chatMessage.setFromId(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                    chatMessage.setType(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    int i2 = columnIndexOrThrow;
                    chatMessage.setTimestamp(cursorQuery.getLong(columnIndexOrThrow7));
                    chatMessage.setServerReceivedTimestamp(cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8));
                    chatMessage.setServerDelayTimestamp(cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9));
                    chatMessage.setBody(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    chatMessage.setEvent(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                    chatMessage.setAckType(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                    chatMessage.setReadBy(DBConverters.stringToStringList(cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13)));
                    int i3 = i;
                    chatMessage.setReceivedBy(DBConverters.stringToStringList(cursorQuery.isNull(i3) ? null : cursorQuery.getString(i3)));
                    int i4 = columnIndexOrThrow15;
                    Integer numValueOf = cursorQuery.isNull(i4) ? null : Integer.valueOf(cursorQuery.getInt(i4));
                    if (numValueOf == null) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                    }
                    chatMessage.setLastMessageOwner(boolValueOf);
                    columnIndexOrThrow16 = columnIndexOrThrow16;
                    chatMessage.setPushSenderName(cursorQuery.isNull(columnIndexOrThrow16) ? null : cursorQuery.getString(columnIndexOrThrow16));
                    int i5 = columnIndexOrThrow17;
                    columnIndexOrThrow17 = i5;
                    chatMessage.setPushMessage(cursorQuery.getInt(i5) != 0);
                    int i6 = columnIndexOrThrow18;
                    columnIndexOrThrow18 = i6;
                    chatMessage.setPushReceived(cursorQuery.getInt(i6) != 0);
                    int i7 = columnIndexOrThrow19;
                    columnIndexOrThrow19 = i7;
                    chatMessage.setPushTracked(cursorQuery.getInt(i7) != 0);
                    arrayList2.add(chatMessage);
                    columnIndexOrThrow15 = i4;
                    i = i3;
                    arrayList = arrayList2;
                    columnIndexOrThrow = i2;
                }
                ArrayList arrayList3 = arrayList;
                cursorQuery.close();
                roomSQLiteQuery.release();
                return arrayList3;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao
    public List<ChatMessage> getGroupChatActionEventMessagesWithFailedStatus() throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        Boolean boolValueOf;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM ChatMessage WHERE message_ack_type = 'Failed' AND message_event = 'ACTION_EVENT'", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_order");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_chat_id");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_thread_id");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_from_id");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_type");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_timestamp");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_server_received_timestamp");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_server_delay_timestamp");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_body");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_event");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_ack_type");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_read_by_list");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_received_by_list");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_last_owner");
                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_push_sender_name");
                int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_is_push");
                int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "push_received");
                int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "push_tracked");
                int i = columnIndexOrThrow14;
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    ChatMessage chatMessage = new ChatMessage();
                    ArrayList arrayList2 = arrayList;
                    chatMessage.setOrder(cursorQuery.getInt(columnIndexOrThrow));
                    chatMessage.setId(cursorQuery.getString(columnIndexOrThrow2));
                    chatMessage.setChatId(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    chatMessage.setThreadId(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                    chatMessage.setFromId(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                    chatMessage.setType(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    int i2 = columnIndexOrThrow;
                    chatMessage.setTimestamp(cursorQuery.getLong(columnIndexOrThrow7));
                    chatMessage.setServerReceivedTimestamp(cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8));
                    chatMessage.setServerDelayTimestamp(cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9));
                    chatMessage.setBody(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    chatMessage.setEvent(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                    chatMessage.setAckType(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                    chatMessage.setReadBy(DBConverters.stringToStringList(cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13)));
                    int i3 = i;
                    chatMessage.setReceivedBy(DBConverters.stringToStringList(cursorQuery.isNull(i3) ? null : cursorQuery.getString(i3)));
                    int i4 = columnIndexOrThrow15;
                    Integer numValueOf = cursorQuery.isNull(i4) ? null : Integer.valueOf(cursorQuery.getInt(i4));
                    if (numValueOf == null) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                    }
                    chatMessage.setLastMessageOwner(boolValueOf);
                    columnIndexOrThrow16 = columnIndexOrThrow16;
                    chatMessage.setPushSenderName(cursorQuery.isNull(columnIndexOrThrow16) ? null : cursorQuery.getString(columnIndexOrThrow16));
                    int i5 = columnIndexOrThrow17;
                    columnIndexOrThrow17 = i5;
                    chatMessage.setPushMessage(cursorQuery.getInt(i5) != 0);
                    int i6 = columnIndexOrThrow18;
                    columnIndexOrThrow18 = i6;
                    chatMessage.setPushReceived(cursorQuery.getInt(i6) != 0);
                    int i7 = columnIndexOrThrow19;
                    columnIndexOrThrow19 = i7;
                    chatMessage.setPushTracked(cursorQuery.getInt(i7) != 0);
                    arrayList2.add(chatMessage);
                    columnIndexOrThrow15 = i4;
                    i = i3;
                    arrayList = arrayList2;
                    columnIndexOrThrow = i2;
                }
                ArrayList arrayList3 = arrayList;
                cursorQuery.close();
                roomSQLiteQuery.release();
                return arrayList3;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao
    public List<ChatMessage> getNicknameChangeMessagesWithFailedStatus() throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        Boolean boolValueOf;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM ChatMessage WHERE message_ack_type = 'Failed' AND message_event = 'NICKNAME_CHANGE'", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_order");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_chat_id");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_thread_id");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_from_id");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_type");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_timestamp");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_server_received_timestamp");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_server_delay_timestamp");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_body");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_event");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_ack_type");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_read_by_list");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_received_by_list");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_last_owner");
                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_push_sender_name");
                int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_is_push");
                int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "push_received");
                int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "push_tracked");
                int i = columnIndexOrThrow14;
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    ChatMessage chatMessage = new ChatMessage();
                    ArrayList arrayList2 = arrayList;
                    chatMessage.setOrder(cursorQuery.getInt(columnIndexOrThrow));
                    chatMessage.setId(cursorQuery.getString(columnIndexOrThrow2));
                    chatMessage.setChatId(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    chatMessage.setThreadId(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                    chatMessage.setFromId(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                    chatMessage.setType(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    int i2 = columnIndexOrThrow;
                    chatMessage.setTimestamp(cursorQuery.getLong(columnIndexOrThrow7));
                    chatMessage.setServerReceivedTimestamp(cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8));
                    chatMessage.setServerDelayTimestamp(cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9));
                    chatMessage.setBody(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    chatMessage.setEvent(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                    chatMessage.setAckType(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                    chatMessage.setReadBy(DBConverters.stringToStringList(cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13)));
                    int i3 = i;
                    chatMessage.setReceivedBy(DBConverters.stringToStringList(cursorQuery.isNull(i3) ? null : cursorQuery.getString(i3)));
                    int i4 = columnIndexOrThrow15;
                    Integer numValueOf = cursorQuery.isNull(i4) ? null : Integer.valueOf(cursorQuery.getInt(i4));
                    if (numValueOf == null) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                    }
                    chatMessage.setLastMessageOwner(boolValueOf);
                    columnIndexOrThrow16 = columnIndexOrThrow16;
                    chatMessage.setPushSenderName(cursorQuery.isNull(columnIndexOrThrow16) ? null : cursorQuery.getString(columnIndexOrThrow16));
                    int i5 = columnIndexOrThrow17;
                    columnIndexOrThrow17 = i5;
                    chatMessage.setPushMessage(cursorQuery.getInt(i5) != 0);
                    int i6 = columnIndexOrThrow18;
                    columnIndexOrThrow18 = i6;
                    chatMessage.setPushReceived(cursorQuery.getInt(i6) != 0);
                    int i7 = columnIndexOrThrow19;
                    columnIndexOrThrow19 = i7;
                    chatMessage.setPushTracked(cursorQuery.getInt(i7) != 0);
                    arrayList2.add(chatMessage);
                    columnIndexOrThrow15 = i4;
                    i = i3;
                    arrayList = arrayList2;
                    columnIndexOrThrow = i2;
                }
                ArrayList arrayList3 = arrayList;
                cursorQuery.close();
                roomSQLiteQuery.release();
                return arrayList3;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao
    public List<ChatMessage> getSentMessagesWithoutReceivedAck(final long loggedUserId, final String chatId) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        Boolean boolValueOf;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM ChatMessage WHERE ChatMessage.message_chat_id = ? AND ChatMessage.message_from_id = ? AND ChatMessage.message_type = 'chat' AND ChatMessage.message_event = 'MESSAGE' AND ChatMessage.message_ack_type = 'Sent'", 2);
        roomSQLiteQueryAcquire.bindString(1, chatId);
        roomSQLiteQueryAcquire.bindLong(2, loggedUserId);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_order");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_chat_id");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_thread_id");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_from_id");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_type");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_timestamp");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_server_received_timestamp");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_server_delay_timestamp");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_body");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_event");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_ack_type");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_read_by_list");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_received_by_list");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_last_owner");
                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_push_sender_name");
                int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_is_push");
                int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "push_received");
                int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "push_tracked");
                int i = columnIndexOrThrow14;
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    ChatMessage chatMessage = new ChatMessage();
                    ArrayList arrayList2 = arrayList;
                    chatMessage.setOrder(cursorQuery.getInt(columnIndexOrThrow));
                    chatMessage.setId(cursorQuery.getString(columnIndexOrThrow2));
                    chatMessage.setChatId(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    chatMessage.setThreadId(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                    chatMessage.setFromId(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                    chatMessage.setType(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    int i2 = columnIndexOrThrow;
                    chatMessage.setTimestamp(cursorQuery.getLong(columnIndexOrThrow7));
                    chatMessage.setServerReceivedTimestamp(cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8));
                    chatMessage.setServerDelayTimestamp(cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9));
                    chatMessage.setBody(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    chatMessage.setEvent(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                    chatMessage.setAckType(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                    chatMessage.setReadBy(DBConverters.stringToStringList(cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13)));
                    int i3 = i;
                    chatMessage.setReceivedBy(DBConverters.stringToStringList(cursorQuery.isNull(i3) ? null : cursorQuery.getString(i3)));
                    int i4 = columnIndexOrThrow15;
                    Integer numValueOf = cursorQuery.isNull(i4) ? null : Integer.valueOf(cursorQuery.getInt(i4));
                    if (numValueOf == null) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                    }
                    chatMessage.setLastMessageOwner(boolValueOf);
                    columnIndexOrThrow16 = columnIndexOrThrow16;
                    chatMessage.setPushSenderName(cursorQuery.isNull(columnIndexOrThrow16) ? null : cursorQuery.getString(columnIndexOrThrow16));
                    columnIndexOrThrow17 = columnIndexOrThrow17;
                    chatMessage.setPushMessage(cursorQuery.getInt(columnIndexOrThrow17) != 0);
                    columnIndexOrThrow18 = columnIndexOrThrow18;
                    chatMessage.setPushReceived(cursorQuery.getInt(columnIndexOrThrow18) != 0);
                    columnIndexOrThrow19 = columnIndexOrThrow19;
                    chatMessage.setPushTracked(cursorQuery.getInt(columnIndexOrThrow19) != 0);
                    arrayList2.add(chatMessage);
                    i = i3;
                    columnIndexOrThrow15 = i4;
                    arrayList = arrayList2;
                    columnIndexOrThrow = i2;
                }
                ArrayList arrayList3 = arrayList;
                cursorQuery.close();
                roomSQLiteQuery.release();
                return arrayList3;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao
    public List<ChatMessage> getGroupChatInvitationMessagesWithoutReceivedAck(final String chatId) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        Boolean boolValueOf;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM ChatMessage WHERE (message_ack_type = 'Sent') AND message_event = 'GROUP_CHAT_INVITATION' AND message_from_id =  ?", 1);
        roomSQLiteQueryAcquire.bindString(1, chatId);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_order");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_chat_id");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_thread_id");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_from_id");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_type");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_timestamp");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_server_received_timestamp");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_server_delay_timestamp");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_body");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_event");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_ack_type");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_read_by_list");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_received_by_list");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_last_owner");
                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_push_sender_name");
                int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_is_push");
                int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "push_received");
                int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "push_tracked");
                int i = columnIndexOrThrow14;
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    ChatMessage chatMessage = new ChatMessage();
                    ArrayList arrayList2 = arrayList;
                    chatMessage.setOrder(cursorQuery.getInt(columnIndexOrThrow));
                    chatMessage.setId(cursorQuery.getString(columnIndexOrThrow2));
                    chatMessage.setChatId(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    chatMessage.setThreadId(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                    chatMessage.setFromId(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                    chatMessage.setType(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    int i2 = columnIndexOrThrow;
                    chatMessage.setTimestamp(cursorQuery.getLong(columnIndexOrThrow7));
                    chatMessage.setServerReceivedTimestamp(cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8));
                    chatMessage.setServerDelayTimestamp(cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9));
                    chatMessage.setBody(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    chatMessage.setEvent(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                    chatMessage.setAckType(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                    chatMessage.setReadBy(DBConverters.stringToStringList(cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13)));
                    i = i;
                    chatMessage.setReceivedBy(DBConverters.stringToStringList(cursorQuery.isNull(i) ? null : cursorQuery.getString(i)));
                    int i3 = columnIndexOrThrow15;
                    Integer numValueOf = cursorQuery.isNull(i3) ? null : Integer.valueOf(cursorQuery.getInt(i3));
                    if (numValueOf == null) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                    }
                    chatMessage.setLastMessageOwner(boolValueOf);
                    columnIndexOrThrow16 = columnIndexOrThrow16;
                    chatMessage.setPushSenderName(cursorQuery.isNull(columnIndexOrThrow16) ? null : cursorQuery.getString(columnIndexOrThrow16));
                    int i4 = columnIndexOrThrow17;
                    columnIndexOrThrow17 = i4;
                    chatMessage.setPushMessage(cursorQuery.getInt(i4) != 0);
                    int i5 = columnIndexOrThrow18;
                    columnIndexOrThrow18 = i5;
                    chatMessage.setPushReceived(cursorQuery.getInt(i5) != 0);
                    int i6 = columnIndexOrThrow19;
                    columnIndexOrThrow19 = i6;
                    chatMessage.setPushTracked(cursorQuery.getInt(i6) != 0);
                    arrayList2.add(chatMessage);
                    columnIndexOrThrow15 = i3;
                    arrayList = arrayList2;
                    columnIndexOrThrow = i2;
                }
                ArrayList arrayList3 = arrayList;
                cursorQuery.close();
                roomSQLiteQuery.release();
                return arrayList3;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao
    public List<ChatMessage> getActionEventMessagesWithoutReceivedAck(final String chatId) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        Boolean boolValueOf;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM ChatMessage WHERE message_ack_type = 'Sent' AND message_event = 'ACTION_EVENT' AND message_from_id =  ?", 1);
        roomSQLiteQueryAcquire.bindString(1, chatId);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_order");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_chat_id");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_thread_id");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_from_id");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_type");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_timestamp");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_server_received_timestamp");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_server_delay_timestamp");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_body");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_event");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_ack_type");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_read_by_list");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_received_by_list");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_last_owner");
                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_push_sender_name");
                int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_is_push");
                int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "push_received");
                int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "push_tracked");
                int i = columnIndexOrThrow14;
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    ChatMessage chatMessage = new ChatMessage();
                    ArrayList arrayList2 = arrayList;
                    chatMessage.setOrder(cursorQuery.getInt(columnIndexOrThrow));
                    chatMessage.setId(cursorQuery.getString(columnIndexOrThrow2));
                    chatMessage.setChatId(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    chatMessage.setThreadId(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                    chatMessage.setFromId(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                    chatMessage.setType(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    int i2 = columnIndexOrThrow;
                    chatMessage.setTimestamp(cursorQuery.getLong(columnIndexOrThrow7));
                    chatMessage.setServerReceivedTimestamp(cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8));
                    chatMessage.setServerDelayTimestamp(cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9));
                    chatMessage.setBody(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    chatMessage.setEvent(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                    chatMessage.setAckType(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                    chatMessage.setReadBy(DBConverters.stringToStringList(cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13)));
                    i = i;
                    chatMessage.setReceivedBy(DBConverters.stringToStringList(cursorQuery.isNull(i) ? null : cursorQuery.getString(i)));
                    int i3 = columnIndexOrThrow15;
                    Integer numValueOf = cursorQuery.isNull(i3) ? null : Integer.valueOf(cursorQuery.getInt(i3));
                    if (numValueOf == null) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                    }
                    chatMessage.setLastMessageOwner(boolValueOf);
                    columnIndexOrThrow16 = columnIndexOrThrow16;
                    chatMessage.setPushSenderName(cursorQuery.isNull(columnIndexOrThrow16) ? null : cursorQuery.getString(columnIndexOrThrow16));
                    int i4 = columnIndexOrThrow17;
                    columnIndexOrThrow17 = i4;
                    chatMessage.setPushMessage(cursorQuery.getInt(i4) != 0);
                    int i5 = columnIndexOrThrow18;
                    columnIndexOrThrow18 = i5;
                    chatMessage.setPushReceived(cursorQuery.getInt(i5) != 0);
                    int i6 = columnIndexOrThrow19;
                    columnIndexOrThrow19 = i6;
                    chatMessage.setPushTracked(cursorQuery.getInt(i6) != 0);
                    arrayList2.add(chatMessage);
                    columnIndexOrThrow15 = i3;
                    arrayList = arrayList2;
                    columnIndexOrThrow = i2;
                }
                ArrayList arrayList3 = arrayList;
                cursorQuery.close();
                roomSQLiteQuery.release();
                return arrayList3;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao
    public List<ChatMessage> getNicknameChangeMessagesWithoutReceivedAck(final String chatId) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        Boolean boolValueOf;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM ChatMessage WHERE message_ack_type = 'Sent' AND message_event = 'NICKNAME_CHANGE' AND message_from_id =  ?", 1);
        roomSQLiteQueryAcquire.bindString(1, chatId);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_order");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_chat_id");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_thread_id");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_from_id");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_type");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_timestamp");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_server_received_timestamp");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_server_delay_timestamp");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_body");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_event");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_ack_type");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_read_by_list");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_received_by_list");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_last_owner");
                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_push_sender_name");
                int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_is_push");
                int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "push_received");
                int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "push_tracked");
                int i = columnIndexOrThrow14;
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    ChatMessage chatMessage = new ChatMessage();
                    ArrayList arrayList2 = arrayList;
                    chatMessage.setOrder(cursorQuery.getInt(columnIndexOrThrow));
                    chatMessage.setId(cursorQuery.getString(columnIndexOrThrow2));
                    chatMessage.setChatId(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    chatMessage.setThreadId(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                    chatMessage.setFromId(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                    chatMessage.setType(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    int i2 = columnIndexOrThrow;
                    chatMessage.setTimestamp(cursorQuery.getLong(columnIndexOrThrow7));
                    chatMessage.setServerReceivedTimestamp(cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8));
                    chatMessage.setServerDelayTimestamp(cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9));
                    chatMessage.setBody(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    chatMessage.setEvent(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                    chatMessage.setAckType(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                    chatMessage.setReadBy(DBConverters.stringToStringList(cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13)));
                    i = i;
                    chatMessage.setReceivedBy(DBConverters.stringToStringList(cursorQuery.isNull(i) ? null : cursorQuery.getString(i)));
                    int i3 = columnIndexOrThrow15;
                    Integer numValueOf = cursorQuery.isNull(i3) ? null : Integer.valueOf(cursorQuery.getInt(i3));
                    if (numValueOf == null) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                    }
                    chatMessage.setLastMessageOwner(boolValueOf);
                    columnIndexOrThrow16 = columnIndexOrThrow16;
                    chatMessage.setPushSenderName(cursorQuery.isNull(columnIndexOrThrow16) ? null : cursorQuery.getString(columnIndexOrThrow16));
                    int i4 = columnIndexOrThrow17;
                    columnIndexOrThrow17 = i4;
                    chatMessage.setPushMessage(cursorQuery.getInt(i4) != 0);
                    int i5 = columnIndexOrThrow18;
                    columnIndexOrThrow18 = i5;
                    chatMessage.setPushReceived(cursorQuery.getInt(i5) != 0);
                    int i6 = columnIndexOrThrow19;
                    columnIndexOrThrow19 = i6;
                    chatMessage.setPushTracked(cursorQuery.getInt(i6) != 0);
                    arrayList2.add(chatMessage);
                    columnIndexOrThrow15 = i3;
                    arrayList = arrayList2;
                    columnIndexOrThrow = i2;
                }
                ArrayList arrayList3 = arrayList;
                cursorQuery.close();
                roomSQLiteQuery.release();
                return arrayList3;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }
}
