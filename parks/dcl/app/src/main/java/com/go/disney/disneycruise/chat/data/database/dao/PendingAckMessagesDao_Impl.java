package com.go.disney.disneycruise.chat.data.database.dao;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.go.disney.disneycruise.chat.data.database.entities.PendingAckMessages;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class PendingAckMessagesDao_Impl implements PendingAckMessagesDao {
    private final RoomDatabase __db;
    private final EntityDeletionOrUpdateAdapter<PendingAckMessages> __deletionAdapterOfPendingAckMessages;
    private final EntityInsertionAdapter<PendingAckMessages> __insertionAdapterOfPendingAckMessages;
    private final EntityInsertionAdapter<PendingAckMessages> __insertionAdapterOfPendingAckMessages_1;
    private final SharedSQLiteStatement __preparedStmtOfUpdateFromId;
    private final EntityDeletionOrUpdateAdapter<PendingAckMessages> __updateAdapterOfPendingAckMessages;

    public PendingAckMessagesDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfPendingAckMessages = new EntityInsertionAdapter<PendingAckMessages>(__db) { // from class: com.go.disney.disneycruise.chat.data.database.dao.PendingAckMessagesDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `PendingAckMessages` (`status_message_id`,`status_message_from_id`,`status_message_type`,`status_message_ack_type`) VALUES (?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(final SupportSQLiteStatement statement, final PendingAckMessages entity) {
                statement.bindString(1, entity.getStanzaId());
                statement.bindString(2, entity.getFromLocalPartJid());
                statement.bindString(3, PendingAckMessages.messageTypeToString(entity.getType()));
                statement.bindString(4, PendingAckMessages.chatMarkerStateToString(entity.getAckType()));
            }
        };
        this.__insertionAdapterOfPendingAckMessages_1 = new EntityInsertionAdapter<PendingAckMessages>(__db) { // from class: com.go.disney.disneycruise.chat.data.database.dao.PendingAckMessagesDao_Impl.2
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR ABORT INTO `PendingAckMessages` (`status_message_id`,`status_message_from_id`,`status_message_type`,`status_message_ack_type`) VALUES (?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(final SupportSQLiteStatement statement, final PendingAckMessages entity) {
                statement.bindString(1, entity.getStanzaId());
                statement.bindString(2, entity.getFromLocalPartJid());
                statement.bindString(3, PendingAckMessages.messageTypeToString(entity.getType()));
                statement.bindString(4, PendingAckMessages.chatMarkerStateToString(entity.getAckType()));
            }
        };
        this.__deletionAdapterOfPendingAckMessages = new EntityDeletionOrUpdateAdapter<PendingAckMessages>(__db) { // from class: com.go.disney.disneycruise.chat.data.database.dao.PendingAckMessagesDao_Impl.3
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "DELETE FROM `PendingAckMessages` WHERE `status_message_id` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(final SupportSQLiteStatement statement, final PendingAckMessages entity) {
                statement.bindString(1, entity.getStanzaId());
            }
        };
        this.__updateAdapterOfPendingAckMessages = new EntityDeletionOrUpdateAdapter<PendingAckMessages>(__db) { // from class: com.go.disney.disneycruise.chat.data.database.dao.PendingAckMessagesDao_Impl.4
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "UPDATE OR ABORT `PendingAckMessages` SET `status_message_id` = ?,`status_message_from_id` = ?,`status_message_type` = ?,`status_message_ack_type` = ? WHERE `status_message_id` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(final SupportSQLiteStatement statement, final PendingAckMessages entity) {
                statement.bindString(1, entity.getStanzaId());
                statement.bindString(2, entity.getFromLocalPartJid());
                statement.bindString(3, PendingAckMessages.messageTypeToString(entity.getType()));
                statement.bindString(4, PendingAckMessages.chatMarkerStateToString(entity.getAckType()));
                statement.bindString(5, entity.getStanzaId());
            }
        };
        this.__preparedStmtOfUpdateFromId = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.chat.data.database.dao.PendingAckMessagesDao_Impl.5
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE PendingAckMessages SET status_message_from_id = ? WHERE PendingAckMessages.status_message_id = ?";
            }
        };
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.PendingAckMessagesDao
    public void insert(final PendingAckMessages... entityToInsert) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfPendingAckMessages.insert(entityToInsert);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.go.disney.disneycruise.db.dao.BaseDao
    public void delete(final PendingAckMessages p0) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfPendingAckMessages.handle(p0);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.PendingAckMessagesDao
    public void updateFromId(final String messageId, final String localPart) {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfUpdateFromId.acquire();
        supportSQLiteStatementAcquire.bindString(1, localPart);
        supportSQLiteStatementAcquire.bindString(2, messageId);
        try {
            this.__db.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                this.__db.endTransaction();
                this.__preparedStmtOfUpdateFromId.release(supportSQLiteStatementAcquire);
            } catch (Throwable th) {
                this.__db.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            this.__preparedStmtOfUpdateFromId.release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.PendingAckMessagesDao
    public PendingAckMessages[] getNonLoggedUserMessages(final long loggedUserId, final String chatId) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT CM.message_id AS status_message_id, CM.message_from_id AS status_message_from_id, CM.message_type AS status_message_type, (CASE CM.message_ack_type WHEN 'Delivered' THEN 'Read' ELSE CM.message_ack_type END ) AS status_message_ack_type FROM ChatMessage AS CM WHERE (CM.message_from_id IS NULL OR CM.message_from_id NOT LIKE ?) AND CM.message_chat_id = ? AND (CM.message_ack_type IS NULL OR CM.message_ack_type NOT LIKE 'Read') AND CM.message_event = 'MESSAGE' ORDER BY CM.message_timestamp DESC ", 2);
        roomSQLiteQueryAcquire.bindLong(1, loggedUserId);
        roomSQLiteQueryAcquire.bindString(2, chatId);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            PendingAckMessages[] pendingAckMessagesArr = new PendingAckMessages[cursorQuery.getCount()];
            int i = 0;
            while (cursorQuery.moveToNext()) {
                PendingAckMessages pendingAckMessages = new PendingAckMessages();
                pendingAckMessages.setStanzaId(cursorQuery.getString(0));
                pendingAckMessages.setFromLocalPartJid(cursorQuery.getString(1));
                pendingAckMessages.setType(PendingAckMessages.stringToType(cursorQuery.getString(2)));
                pendingAckMessages.setAckType(PendingAckMessages.stringToChatMarkerState(cursorQuery.getString(3)));
                pendingAckMessagesArr[i] = pendingAckMessages;
                i++;
            }
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
            return pendingAckMessagesArr;
        } catch (Throwable th) {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
            throw th;
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.PendingAckMessagesDao
    public PendingAckMessages[] getMessageByStatus(final String ackStatus) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM PendingAckMessages WHERE PendingAckMessages.status_message_ack_type = ? AND PendingAckMessages.status_message_from_id IS NOT NULL", 1);
        roomSQLiteQueryAcquire.bindString(1, ackStatus);
        this.__db.assertNotSuspendingTransaction();
        int i = 0;
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "status_message_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "status_message_from_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "status_message_type");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "status_message_ack_type");
            PendingAckMessages[] pendingAckMessagesArr = new PendingAckMessages[cursorQuery.getCount()];
            while (cursorQuery.moveToNext()) {
                PendingAckMessages pendingAckMessages = new PendingAckMessages();
                pendingAckMessages.setStanzaId(cursorQuery.getString(columnIndexOrThrow));
                pendingAckMessages.setFromLocalPartJid(cursorQuery.getString(columnIndexOrThrow2));
                pendingAckMessages.setType(PendingAckMessages.stringToType(cursorQuery.getString(columnIndexOrThrow3)));
                pendingAckMessages.setAckType(PendingAckMessages.stringToChatMarkerState(cursorQuery.getString(columnIndexOrThrow4)));
                pendingAckMessagesArr[i] = pendingAckMessages;
                i++;
            }
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
            return pendingAckMessagesArr;
        } catch (Throwable th) {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
            throw th;
        }
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }
}
