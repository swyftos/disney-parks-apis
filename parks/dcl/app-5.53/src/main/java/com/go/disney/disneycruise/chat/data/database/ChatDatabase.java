package com.go.disney.disneycruise.chat.data.database;

import androidx.room.RoomDatabase;
import com.go.disney.disneycruise.chat.data.database.dao.ChatConversationDao;
import com.go.disney.disneycruise.chat.data.database.dao.ChatInboxDao;
import com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao;
import com.go.disney.disneycruise.chat.data.database.dao.ContactDao;
import com.go.disney.disneycruise.chat.data.database.dao.PendingAckMessagesDao;
import com.go.disney.disneycruise.chat.data.database.dao.VirtualDeskContactDao;
import com.go.disney.disneycruise.chat.data.database.dao.WorkgroupQueueDao;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public abstract class ChatDatabase extends RoomDatabase {
    public abstract ChatConversationDao chatConversationsDao();

    public abstract ChatInboxDao chatInboxDao();

    public abstract ContactDao contactsDao();

    public abstract ChatMessageDao messageDao();

    public abstract PendingAckMessagesDao pendingAckMessageDao();

    public abstract VirtualDeskContactDao virtualDeskContactDao();

    public abstract WorkgroupQueueDao workgroupQueue();
}
