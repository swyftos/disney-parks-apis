package com.go.disney.disneycruise.chat.data.database.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.lifecycle.LiveData;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.DBUtil;
import com.go.disney.disneycruise.chat.model.ChatInboxContact;
import com.go.disney.disneycruise.db.converters.DBConverters;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ChatInboxDao_Impl implements ChatInboxDao {
    private final RoomDatabase __db;

    public ChatInboxDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ChatInboxDao
    public LiveData<List<ChatInboxContact>> getActiveMessageConversationsLiveData(long j, boolean z) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT ChatMessage.message_timestamp AS timestamp, Contact.contact_coppa_restricted AS coppaRestricted, Contact.contact_type AS contactType, Contact.contact_status AS contactStatus, ChatMessage.message_body AS messageBody, ChatMessage.message_type AS messageType, (CASE ChatMessage.message_from_id WHEN ? THEN 1 ELSE 0 END) as ownMessage, ChatMessage.message_ack_type AS messageStatus, Contact.contact_type AS contactType, ? AS guestPrimary, (CASE WHEN ChatMessage.message_ack_type IS 'Read' AND Contact.contact_type IS 'system' THEN 0 ELSE Contact.contact_hierarchy_order END) AS hierarchyOrder,Contact.contact_blocked AS contactBlocked, C.conversation_type AS conversationType, C.conversation_chat_id AS chatId, C.conversation_workgroup_id AS workgroupId,(CASE WHEN C.conversation_type = 'chat' AND Contact.contact_status = 'active' AND Contact.contact_blocked = 0 THEN 1 WHEN C.conversation_type = 'groupchat' AND C.conversation_user_joined = 1 THEN 1 ELSE 0 END) AS chatConversationStatus, CASE C.conversation_type WHEN 'chat' THEN Contact.contact_nickname ELSE (SELECT GROUP_CONCAT(contact_nickname, '|') FROM (SELECT Contact.contact_nickname FROM Contact JOIN ChatConversation ON ChatConversation.conversation_contact_id = Contact.contact_id WHERE ChatConversation.conversation_chat_id = C.conversation_chat_id ORDER BY ChatConversation.conversation_contact_joined DESC, Contact.contact_nickname))END AS contactList FROM ChatConversation AS C JOIN Contact ON Contact.contact_id = C.conversation_contact_id LEFT JOIN ChatMessage ON (ChatMessage.message_chat_id = C.conversation_chat_id AND ChatMessage.message_event = 'MESSAGE') WHERE ChatMessage.message_body IS NOT NULL AND chatConversationStatus = 1 AND ChatMessage.message_is_push = 0 AND C.visible_for_inbox = 1 GROUP BY ChatMessage.message_chat_id HAVING MAX(ChatMessage.message_order) ORDER BY hierarchyOrder DESC, ChatMessage.message_timestamp DESC", 2);
        roomSQLiteQueryAcquire.bindLong(1, j);
        roomSQLiteQueryAcquire.bindLong(2, z ? 1L : 0L);
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"Contact", "ChatConversation", "ChatMessage"}, false, new Callable<List<ChatInboxContact>>() { // from class: com.go.disney.disneycruise.chat.data.database.dao.ChatInboxDao_Impl.1
            @Override // java.util.concurrent.Callable
            public List<ChatInboxContact> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(ChatInboxDao_Impl.this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        Long lValueOf = cursorQuery.isNull(0) ? null : Long.valueOf(cursorQuery.getLong(0));
                        boolean z2 = cursorQuery.getInt(1) != 0;
                        String string = cursorQuery.getString(2);
                        String string2 = cursorQuery.isNull(3) ? null : cursorQuery.getString(3);
                        String string3 = cursorQuery.isNull(4) ? null : cursorQuery.getString(4);
                        String string4 = cursorQuery.isNull(5) ? null : cursorQuery.getString(5);
                        boolean z3 = cursorQuery.getInt(6) != 0;
                        String string5 = cursorQuery.isNull(7) ? null : cursorQuery.getString(7);
                        boolean z4 = cursorQuery.getInt(9) != 0;
                        boolean z5 = cursorQuery.getInt(11) != 0;
                        String string6 = cursorQuery.isNull(12) ? null : cursorQuery.getString(12);
                        String string7 = cursorQuery.getString(13);
                        String string8 = cursorQuery.isNull(14) ? null : cursorQuery.getString(14);
                        boolean z6 = cursorQuery.getInt(15) != 0;
                        List<String> listStringToStringList = DBConverters.stringToStringList(cursorQuery.isNull(16) ? null : cursorQuery.getString(16));
                        if (listStringToStringList == null) {
                            throw new IllegalStateException("Expected NON-NULL 'java.util.List<java.lang.String>', but it was NULL.");
                        }
                        arrayList.add(new ChatInboxContact(string7, lValueOf, listStringToStringList, z5, z2, string, string2, string3, string4, string5, z3, string6, z6, z4, string8, null));
                    }
                    cursorQuery.close();
                    return arrayList;
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }

            protected void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ChatInboxDao
    public LiveData<List<ChatInboxContact>> getInactiveMessageConversationsLiveData(long j, boolean z) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT ChatMessage.message_timestamp AS timestamp, Contact.contact_coppa_restricted AS coppaRestricted, Contact.contact_type AS contactType, Contact.contact_status AS contactStatus, ChatMessage.message_body AS messageBody, ChatMessage.message_type AS messageType, (CASE ChatMessage.message_from_id WHEN ? THEN 1 ELSE 0 END) as ownMessage, ChatMessage.message_ack_type AS messageStatus, Contact.contact_type AS contactType, ? AS guestPrimary, Contact.contact_blocked AS contactBlocked, C.conversation_type AS conversationType, C.conversation_chat_id AS chatId, C.conversation_workgroup_id AS workgroupId,(CASE WHEN C.conversation_type = 'chat' AND Contact.contact_status = 'active' AND Contact.contact_blocked = 0 THEN 1 WHEN C.conversation_type = 'groupchat' AND C.conversation_user_joined = 1 THEN 1 WHEN C.conversation_type = 'headline' THEN 1 ELSE 0 END) AS chatConversationStatus, CASE C.conversation_type WHEN  'chat' THEN Contact.contact_nickname ELSE (SELECT GROUP_CONCAT(contact_nickname, '|') FROM (SELECT Contact.contact_nickname FROM Contact JOIN ChatConversation ON ChatConversation.conversation_contact_id = Contact.contact_id WHERE ChatConversation.conversation_chat_id = C.conversation_chat_id ORDER BY ChatConversation.conversation_contact_joined DESC, Contact.contact_nickname)) END AS contactList FROM ChatConversation AS C JOIN Contact ON Contact.contact_id = C.conversation_contact_id LEFT JOIN ChatMessage ON (ChatMessage.message_chat_id = C.conversation_chat_id AND ChatMessage.message_event = 'MESSAGE') WHERE ((ChatMessage.message_body IS NULL AND C.conversation_type IS NOT 'headline') OR chatConversationStatus = 0) AND C.visible_for_inbox = 1 GROUP BY C.conversation_chat_id ORDER BY chatConversationStatus DESC, contactList", 2);
        roomSQLiteQueryAcquire.bindLong(1, j);
        roomSQLiteQueryAcquire.bindLong(2, z ? 1L : 0L);
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"Contact", "ChatConversation", "ChatMessage"}, false, new Callable<List<ChatInboxContact>>() { // from class: com.go.disney.disneycruise.chat.data.database.dao.ChatInboxDao_Impl.2
            @Override // java.util.concurrent.Callable
            public List<ChatInboxContact> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(ChatInboxDao_Impl.this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        Long lValueOf = cursorQuery.isNull(0) ? null : Long.valueOf(cursorQuery.getLong(0));
                        boolean z2 = cursorQuery.getInt(1) != 0;
                        String string = cursorQuery.getString(2);
                        String string2 = cursorQuery.isNull(3) ? null : cursorQuery.getString(3);
                        String string3 = cursorQuery.isNull(4) ? null : cursorQuery.getString(4);
                        String string4 = cursorQuery.isNull(5) ? null : cursorQuery.getString(5);
                        boolean z3 = cursorQuery.getInt(6) != 0;
                        String string5 = cursorQuery.isNull(7) ? null : cursorQuery.getString(7);
                        boolean z4 = cursorQuery.getInt(9) != 0;
                        boolean z5 = cursorQuery.getInt(10) != 0;
                        String string6 = cursorQuery.isNull(11) ? null : cursorQuery.getString(11);
                        String string7 = cursorQuery.getString(12);
                        String string8 = cursorQuery.isNull(13) ? null : cursorQuery.getString(13);
                        boolean z6 = cursorQuery.getInt(14) != 0;
                        List<String> listStringToStringList = DBConverters.stringToStringList(cursorQuery.isNull(15) ? null : cursorQuery.getString(15));
                        if (listStringToStringList == null) {
                            throw new IllegalStateException("Expected NON-NULL 'java.util.List<java.lang.String>', but it was NULL.");
                        }
                        arrayList.add(new ChatInboxContact(string7, lValueOf, listStringToStringList, z5, z2, string, string2, string3, string4, string5, z3, string6, z6, z4, string8, null));
                    }
                    cursorQuery.close();
                    return arrayList;
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }

            protected void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ChatInboxDao
    public List<ChatInboxContact> getActiveMessageConversations(long j, boolean z) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT ChatMessage.message_timestamp AS timestamp, Contact.contact_coppa_restricted AS coppaRestricted, Contact.contact_type AS contactType, Contact.contact_status AS contactStatus, ChatMessage.message_body AS messageBody, ChatMessage.message_type AS messageType, (CASE ChatMessage.message_from_id WHEN ? THEN 1 ELSE 0 END) as ownMessage, ChatMessage.message_ack_type AS messageStatus, Contact.contact_type AS contactType, ? AS guestPrimary, (CASE WHEN ChatMessage.message_ack_type IS 'Read' AND Contact.contact_type IS 'system' THEN 0 ELSE Contact.contact_hierarchy_order END) AS hierarchyOrder,Contact.contact_blocked AS contactBlocked, C.conversation_type AS conversationType, C.conversation_chat_id AS chatId, C.conversation_workgroup_id AS workgroupId,(CASE WHEN C.conversation_type = 'chat' AND Contact.contact_status = 'active' AND Contact.contact_blocked = 0 THEN 1 WHEN C.conversation_type = 'groupchat' AND C.conversation_user_joined = 1 THEN 1 ELSE 0 END) AS chatConversationStatus, CASE C.conversation_type WHEN 'chat' THEN Contact.contact_nickname ELSE (SELECT GROUP_CONCAT(contact_nickname, '|') FROM (SELECT Contact.contact_nickname FROM Contact JOIN ChatConversation ON ChatConversation.conversation_contact_id = Contact.contact_id WHERE ChatConversation.conversation_chat_id = C.conversation_chat_id ORDER BY ChatConversation.conversation_contact_joined DESC, Contact.contact_nickname))END AS contactList FROM ChatConversation AS C JOIN Contact ON Contact.contact_id = C.conversation_contact_id LEFT JOIN ChatMessage ON (ChatMessage.message_chat_id = C.conversation_chat_id AND ChatMessage.message_event = 'MESSAGE') WHERE ChatMessage.message_body IS NOT NULL AND chatConversationStatus = 1 AND ChatMessage.message_is_push = 0 AND C.visible_for_inbox = 1 GROUP BY ChatMessage.message_chat_id HAVING MAX(ChatMessage.message_order) ORDER BY hierarchyOrder DESC, ChatMessage.message_timestamp DESC", 2);
        roomSQLiteQueryAcquire.bindLong(1, j);
        roomSQLiteQueryAcquire.bindLong(2, z ? 1L : 0L);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
        try {
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                Long lValueOf = cursorQuery.isNull(0) ? null : Long.valueOf(cursorQuery.getLong(0));
                boolean z2 = cursorQuery.getInt(1) != 0;
                String string = cursorQuery.getString(2);
                String string2 = cursorQuery.isNull(3) ? null : cursorQuery.getString(3);
                String string3 = cursorQuery.isNull(4) ? null : cursorQuery.getString(4);
                String string4 = cursorQuery.isNull(5) ? null : cursorQuery.getString(5);
                boolean z3 = cursorQuery.getInt(6) != 0;
                String string5 = cursorQuery.isNull(7) ? null : cursorQuery.getString(7);
                boolean z4 = cursorQuery.getInt(9) != 0;
                boolean z5 = cursorQuery.getInt(11) != 0;
                String string6 = cursorQuery.isNull(12) ? null : cursorQuery.getString(12);
                String string7 = cursorQuery.getString(13);
                String string8 = cursorQuery.isNull(14) ? null : cursorQuery.getString(14);
                boolean z6 = cursorQuery.getInt(15) != 0;
                List<String> listStringToStringList = DBConverters.stringToStringList(cursorQuery.isNull(16) ? null : cursorQuery.getString(16));
                if (listStringToStringList == null) {
                    throw new IllegalStateException("Expected NON-NULL 'java.util.List<java.lang.String>', but it was NULL.");
                }
                arrayList.add(new ChatInboxContact(string7, lValueOf, listStringToStringList, z5, z2, string, string2, string3, string4, string5, z3, string6, z6, z4, string8, null));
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

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ChatInboxDao
    public List<ChatInboxContact> getInactiveMessageConversations(long j, boolean z) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT ChatMessage.message_timestamp AS timestamp, Contact.contact_coppa_restricted AS coppaRestricted, Contact.contact_type AS contactType, Contact.contact_status AS contactStatus, ChatMessage.message_body AS messageBody, ChatMessage.message_type AS messageType, (CASE ChatMessage.message_from_id WHEN ? THEN 1 ELSE 0 END) as ownMessage, ChatMessage.message_ack_type AS messageStatus, Contact.contact_type AS contactType, ? AS guestPrimary, Contact.contact_blocked AS contactBlocked, C.conversation_type AS conversationType, C.conversation_chat_id AS chatId, C.conversation_workgroup_id AS workgroupId,(CASE WHEN C.conversation_type = 'chat' AND Contact.contact_status = 'active' AND Contact.contact_blocked = 0 THEN 1 WHEN C.conversation_type = 'groupchat' AND C.conversation_user_joined = 1 THEN 1 WHEN C.conversation_type = 'headline' THEN 1 ELSE 0 END) AS chatConversationStatus, CASE C.conversation_type WHEN  'chat' THEN Contact.contact_nickname ELSE (SELECT GROUP_CONCAT(contact_nickname, '|') FROM (SELECT Contact.contact_nickname FROM Contact JOIN ChatConversation ON ChatConversation.conversation_contact_id = Contact.contact_id WHERE ChatConversation.conversation_chat_id = C.conversation_chat_id ORDER BY ChatConversation.conversation_contact_joined DESC, Contact.contact_nickname)) END AS contactList FROM ChatConversation AS C JOIN Contact ON Contact.contact_id = C.conversation_contact_id LEFT JOIN ChatMessage ON (ChatMessage.message_chat_id = C.conversation_chat_id AND ChatMessage.message_event = 'MESSAGE') WHERE ((ChatMessage.message_body IS NULL AND C.conversation_type IS NOT 'headline') OR chatConversationStatus = 0) AND C.visible_for_inbox = 1 GROUP BY C.conversation_chat_id ORDER BY chatConversationStatus DESC, contactList", 2);
        roomSQLiteQueryAcquire.bindLong(1, j);
        roomSQLiteQueryAcquire.bindLong(2, z ? 1L : 0L);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
        try {
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                Long lValueOf = cursorQuery.isNull(0) ? null : Long.valueOf(cursorQuery.getLong(0));
                boolean z2 = cursorQuery.getInt(1) != 0;
                String string = cursorQuery.getString(2);
                String string2 = cursorQuery.isNull(3) ? null : cursorQuery.getString(3);
                String string3 = cursorQuery.isNull(4) ? null : cursorQuery.getString(4);
                String string4 = cursorQuery.isNull(5) ? null : cursorQuery.getString(5);
                boolean z3 = cursorQuery.getInt(6) != 0;
                String string5 = cursorQuery.isNull(7) ? null : cursorQuery.getString(7);
                boolean z4 = cursorQuery.getInt(9) != 0;
                boolean z5 = cursorQuery.getInt(10) != 0;
                String string6 = cursorQuery.isNull(11) ? null : cursorQuery.getString(11);
                String string7 = cursorQuery.getString(12);
                String string8 = cursorQuery.isNull(13) ? null : cursorQuery.getString(13);
                boolean z6 = cursorQuery.getInt(14) != 0;
                List<String> listStringToStringList = DBConverters.stringToStringList(cursorQuery.isNull(15) ? null : cursorQuery.getString(15));
                if (listStringToStringList == null) {
                    throw new IllegalStateException("Expected NON-NULL 'java.util.List<java.lang.String>', but it was NULL.");
                }
                arrayList.add(new ChatInboxContact(string7, lValueOf, listStringToStringList, z5, z2, string, string2, string3, string4, string5, z3, string6, z6, z4, string8, null));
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

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ChatInboxDao
    public LiveData<List<ChatInboxContact>> getNotificationsChatLiveData(long j, boolean z) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT ChatMessage.message_timestamp AS timestamp, Contact.contact_coppa_restricted AS coppaRestricted, Contact.contact_type AS contactType, Contact.contact_status AS contactStatus, ChatMessage.message_body AS messageBody, ChatMessage.message_type AS messageType, (CASE ChatMessage.message_from_id WHEN ? THEN 1 ELSE 0 END) as ownMessage, ChatMessage.message_ack_type AS messageStatus, Contact.contact_type AS contactType, ? AS guestPrimary, (CASE WHEN ChatMessage.message_ack_type IS 'Read' AND Contact.contact_type IS 'system' THEN 0 ELSE Contact.contact_hierarchy_order END) AS hierarchyOrder,Contact.contact_blocked AS contactBlocked, C.conversation_type AS conversationType, C.conversation_chat_id AS chatId, (CASE WHEN C.conversation_type = 'headline' AND ChatMessage.message_body IS NOT NULL THEN 1 ELSE 0 END) AS chatConversationStatus, CASE C.conversation_type WHEN 'chat' THEN Contact.contact_nickname ELSE (SELECT GROUP_CONCAT(contact_nickname, '|') FROM (SELECT Contact.contact_nickname FROM Contact JOIN ChatConversation ON ChatConversation.conversation_contact_id = Contact.contact_id WHERE ChatConversation.conversation_chat_id = C.conversation_chat_id ORDER BY ChatConversation.conversation_contact_joined DESC, Contact.contact_nickname))END AS contactList FROM ChatConversation AS C JOIN Contact ON Contact.contact_id = C.conversation_contact_id LEFT JOIN ChatMessage ON (ChatMessage.message_chat_id = C.conversation_chat_id AND ChatMessage.message_event = 'MESSAGE') WHERE ChatMessage.message_body IS NOT NULL AND chatConversationStatus = 1 AND ChatMessage.message_is_push = 0 AND C.visible_for_inbox = 1 GROUP BY ChatMessage.message_chat_id HAVING MAX(ChatMessage.message_order) ORDER BY hierarchyOrder DESC, ChatMessage.message_timestamp DESC", 2);
        roomSQLiteQueryAcquire.bindLong(1, j);
        roomSQLiteQueryAcquire.bindLong(2, z ? 1L : 0L);
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"Contact", "ChatConversation", "ChatMessage"}, false, new Callable<List<ChatInboxContact>>() { // from class: com.go.disney.disneycruise.chat.data.database.dao.ChatInboxDao_Impl.3
            @Override // java.util.concurrent.Callable
            public List<ChatInboxContact> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(ChatInboxDao_Impl.this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        Long lValueOf = cursorQuery.isNull(0) ? null : Long.valueOf(cursorQuery.getLong(0));
                        boolean z2 = cursorQuery.getInt(1) != 0;
                        String string = cursorQuery.getString(2);
                        String string2 = cursorQuery.isNull(3) ? null : cursorQuery.getString(3);
                        String string3 = cursorQuery.isNull(4) ? null : cursorQuery.getString(4);
                        String string4 = cursorQuery.isNull(5) ? null : cursorQuery.getString(5);
                        boolean z3 = cursorQuery.getInt(6) != 0;
                        String string5 = cursorQuery.isNull(7) ? null : cursorQuery.getString(7);
                        boolean z4 = cursorQuery.getInt(9) != 0;
                        boolean z5 = cursorQuery.getInt(11) != 0;
                        String string6 = cursorQuery.isNull(12) ? null : cursorQuery.getString(12);
                        String string7 = cursorQuery.getString(13);
                        boolean z6 = cursorQuery.getInt(14) != 0;
                        List<String> listStringToStringList = DBConverters.stringToStringList(cursorQuery.isNull(15) ? null : cursorQuery.getString(15));
                        if (listStringToStringList == null) {
                            throw new IllegalStateException("Expected NON-NULL 'java.util.List<java.lang.String>', but it was NULL.");
                        }
                        arrayList.add(new ChatInboxContact(string7, lValueOf, listStringToStringList, z5, z2, string, string2, string3, string4, string5, z3, string6, z6, z4, null, null));
                    }
                    cursorQuery.close();
                    return arrayList;
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }

            protected void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.ChatInboxDao
    public List<ChatInboxContact> getNotificationsChat(long j, boolean z) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT ChatMessage.message_timestamp AS timestamp, Contact.contact_coppa_restricted AS coppaRestricted, Contact.contact_type AS contactType, Contact.contact_status AS contactStatus, ChatMessage.message_body AS messageBody, ChatMessage.message_type AS messageType, (CASE ChatMessage.message_from_id WHEN ? THEN 1 ELSE 0 END) as ownMessage, ChatMessage.message_ack_type AS messageStatus, Contact.contact_type AS contactType, ? AS guestPrimary, (CASE WHEN ChatMessage.message_ack_type IS 'Read' AND Contact.contact_type IS 'system' THEN 0 ELSE Contact.contact_hierarchy_order END) AS hierarchyOrder,Contact.contact_blocked AS contactBlocked, C.conversation_type AS conversationType, C.conversation_chat_id AS chatId, (CASE WHEN C.conversation_type = 'headline' AND ChatMessage.message_body IS NOT NULL THEN 1 ELSE 0 END) AS chatConversationStatus, CASE C.conversation_type WHEN 'chat' THEN Contact.contact_nickname ELSE (SELECT GROUP_CONCAT(contact_nickname, '|') FROM (SELECT Contact.contact_nickname FROM Contact JOIN ChatConversation ON ChatConversation.conversation_contact_id = Contact.contact_id WHERE ChatConversation.conversation_chat_id = C.conversation_chat_id ORDER BY ChatConversation.conversation_contact_joined DESC, Contact.contact_nickname))END AS contactList FROM ChatConversation AS C JOIN Contact ON Contact.contact_id = C.conversation_contact_id LEFT JOIN ChatMessage ON (ChatMessage.message_chat_id = C.conversation_chat_id AND ChatMessage.message_event = 'MESSAGE') WHERE ChatMessage.message_body IS NOT NULL AND chatConversationStatus = 1 AND ChatMessage.message_is_push = 0 AND C.visible_for_inbox = 1 GROUP BY ChatMessage.message_chat_id HAVING MAX(ChatMessage.message_order) ORDER BY hierarchyOrder DESC, ChatMessage.message_timestamp DESC", 2);
        roomSQLiteQueryAcquire.bindLong(1, j);
        roomSQLiteQueryAcquire.bindLong(2, z ? 1L : 0L);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
        try {
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                Long lValueOf = cursorQuery.isNull(0) ? null : Long.valueOf(cursorQuery.getLong(0));
                boolean z2 = cursorQuery.getInt(1) != 0;
                String string = cursorQuery.getString(2);
                String string2 = cursorQuery.isNull(3) ? null : cursorQuery.getString(3);
                String string3 = cursorQuery.isNull(4) ? null : cursorQuery.getString(4);
                String string4 = cursorQuery.isNull(5) ? null : cursorQuery.getString(5);
                boolean z3 = cursorQuery.getInt(6) != 0;
                String string5 = cursorQuery.isNull(7) ? null : cursorQuery.getString(7);
                boolean z4 = cursorQuery.getInt(9) != 0;
                boolean z5 = cursorQuery.getInt(11) != 0;
                String string6 = cursorQuery.isNull(12) ? null : cursorQuery.getString(12);
                String string7 = cursorQuery.getString(13);
                boolean z6 = cursorQuery.getInt(14) != 0;
                List<String> listStringToStringList = DBConverters.stringToStringList(cursorQuery.isNull(15) ? null : cursorQuery.getString(15));
                if (listStringToStringList == null) {
                    throw new IllegalStateException("Expected NON-NULL 'java.util.List<java.lang.String>', but it was NULL.");
                }
                arrayList.add(new ChatInboxContact(string7, lValueOf, listStringToStringList, z5, z2, string, string2, string3, string4, string5, z3, string6, z6, z4, null, null));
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

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }
}
