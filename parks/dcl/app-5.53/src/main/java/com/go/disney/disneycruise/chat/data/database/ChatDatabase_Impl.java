package com.go.disney.disneycruise.chat.data.database;

import android.database.sqlite.SQLiteDatabase;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.chat.data.database.dao.ChatConversationDao;
import com.go.disney.disneycruise.chat.data.database.dao.ChatConversationDao_Impl;
import com.go.disney.disneycruise.chat.data.database.dao.ChatInboxDao;
import com.go.disney.disneycruise.chat.data.database.dao.ChatInboxDao_Impl;
import com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao;
import com.go.disney.disneycruise.chat.data.database.dao.ChatMessageDao_Impl;
import com.go.disney.disneycruise.chat.data.database.dao.ContactDao;
import com.go.disney.disneycruise.chat.data.database.dao.ContactDao_Impl;
import com.go.disney.disneycruise.chat.data.database.dao.PendingAckMessagesDao;
import com.go.disney.disneycruise.chat.data.database.dao.PendingAckMessagesDao_Impl;
import com.go.disney.disneycruise.chat.data.database.dao.VirtualDeskContactDao;
import com.go.disney.disneycruise.chat.data.database.dao.VirtualDeskContactDao_Impl;
import com.go.disney.disneycruise.chat.data.database.dao.WorkgroupQueueDao;
import com.go.disney.disneycruise.chat.data.database.dao.WorkgroupQueueDao_Impl;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
public final class ChatDatabase_Impl extends ChatDatabase {
    private volatile ChatConversationDao _chatConversationDao;
    private volatile ChatInboxDao _chatInboxDao;
    private volatile ChatMessageDao _chatMessageDao;
    private volatile ContactDao _contactDao;
    private volatile PendingAckMessagesDao _pendingAckMessagesDao;
    private volatile VirtualDeskContactDao _virtualDeskContactDao;
    private volatile WorkgroupQueueDao _workgroupQueueDao;

    protected SupportSQLiteOpenHelper createOpenHelper(final DatabaseConfiguration config) {
        return config.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(new RoomOpenHelper(config, new RoomOpenHelper.Delegate(8) { // from class: com.go.disney.disneycruise.chat.data.database.ChatDatabase_Impl.1
            public void onPostMigrate(final SupportSQLiteDatabase db) {
            }

            public void createAllTables(final SupportSQLiteDatabase db) {
                boolean z = db instanceof SQLiteDatabase;
                if (z) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `ChatMessage` (`message_order` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `message_id` TEXT NOT NULL, `message_chat_id` TEXT, `message_thread_id` TEXT, `message_from_id` TEXT, `message_type` TEXT, `message_timestamp` INTEGER NOT NULL, `message_server_received_timestamp` TEXT, `message_server_delay_timestamp` TEXT, `message_body` TEXT, `message_event` TEXT, `message_ack_type` TEXT, `message_read_by_list` TEXT, `message_received_by_list` TEXT, `message_last_owner` INTEGER, `message_push_sender_name` TEXT, `message_is_push` INTEGER NOT NULL, `push_received` INTEGER NOT NULL, `push_tracked` INTEGER NOT NULL)");
                } else {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `ChatMessage` (`message_order` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `message_id` TEXT NOT NULL, `message_chat_id` TEXT, `message_thread_id` TEXT, `message_from_id` TEXT, `message_type` TEXT, `message_timestamp` INTEGER NOT NULL, `message_server_received_timestamp` TEXT, `message_server_delay_timestamp` TEXT, `message_body` TEXT, `message_event` TEXT, `message_ack_type` TEXT, `message_read_by_list` TEXT, `message_received_by_list` TEXT, `message_last_owner` INTEGER, `message_push_sender_name` TEXT, `message_is_push` INTEGER NOT NULL, `push_received` INTEGER NOT NULL, `push_tracked` INTEGER NOT NULL)");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `Contact` (`contact_id` TEXT NOT NULL, `contact_nickname` TEXT, `contact_jid` TEXT, `contact_presence` TEXT, `contact_type` TEXT, `contact_status` TEXT, `contact_blocked` INTEGER NOT NULL, `contact_stateroom` INTEGER NOT NULL, `contact_guest_id` INTEGER NOT NULL, `contact_coppa_restricted` INTEGER NOT NULL, `contact_nickname_overridden` INTEGER NOT NULL, `pin` INTEGER, `contact_added_to_roster` INTEGER NOT NULL, `contact_hierarchy_order` INTEGER NOT NULL, `contact_workgroup_id` TEXT, `contact_nickname_update_date` TEXT, PRIMARY KEY(`contact_id`))");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `Contact` (`contact_id` TEXT NOT NULL, `contact_nickname` TEXT, `contact_jid` TEXT, `contact_presence` TEXT, `contact_type` TEXT, `contact_status` TEXT, `contact_blocked` INTEGER NOT NULL, `contact_stateroom` INTEGER NOT NULL, `contact_guest_id` INTEGER NOT NULL, `contact_coppa_restricted` INTEGER NOT NULL, `contact_nickname_overridden` INTEGER NOT NULL, `pin` INTEGER, `contact_added_to_roster` INTEGER NOT NULL, `contact_hierarchy_order` INTEGER NOT NULL, `contact_workgroup_id` TEXT, `contact_nickname_update_date` TEXT, PRIMARY KEY(`contact_id`))");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `ChatConversation` (`conversation_primary_key` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `conversation_chat_id` TEXT, `conversation_contact_id` TEXT, `conversation_contact_joined` INTEGER NOT NULL, `conversation_user_joined` INTEGER NOT NULL, `conversation_type` TEXT, `visible_for_inbox` INTEGER NOT NULL, `conversation_group_created` INTEGER, `conversation_messages_fetch_point` TEXT, `conversation_workgroup_id` TEXT, `conversation_status` INTEGER NOT NULL)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `ChatConversation` (`conversation_primary_key` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `conversation_chat_id` TEXT, `conversation_contact_id` TEXT, `conversation_contact_joined` INTEGER NOT NULL, `conversation_user_joined` INTEGER NOT NULL, `conversation_type` TEXT, `visible_for_inbox` INTEGER NOT NULL, `conversation_group_created` INTEGER, `conversation_messages_fetch_point` TEXT, `conversation_workgroup_id` TEXT, `conversation_status` INTEGER NOT NULL)");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `PendingAckMessages` (`status_message_id` TEXT NOT NULL, `status_message_from_id` TEXT, `status_message_type` TEXT, `status_message_ack_type` TEXT, PRIMARY KEY(`status_message_id`))");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `PendingAckMessages` (`status_message_id` TEXT NOT NULL, `status_message_from_id` TEXT, `status_message_type` TEXT, `status_message_ack_type` TEXT, PRIMARY KEY(`status_message_id`))");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `WorkgroupQueue` (`workgroup_id` TEXT NOT NULL, `workgroup_position` INTEGER NOT NULL, `workgroup_rejoined` INTEGER NOT NULL, PRIMARY KEY(`workgroup_id`))");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `WorkgroupQueue` (`workgroup_id` TEXT NOT NULL, `workgroup_position` INTEGER NOT NULL, `workgroup_rejoined` INTEGER NOT NULL, PRIMARY KEY(`workgroup_id`))");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `Template` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `code` TEXT, `title` TEXT, `sections` TEXT, `pages` TEXT, `name` TEXT)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `Template` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `code` TEXT, `title` TEXT, `sections` TEXT, `pages` TEXT, `name` TEXT)");
                }
                if (!z) {
                    db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_Template_name` ON `Template` (`name`)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE UNIQUE INDEX IF NOT EXISTS `index_Template_name` ON `Template` (`name`)");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                }
                if (!z) {
                    db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'dbfcfa5ddd60dc9a44f970f10b3db106')");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'dbfcfa5ddd60dc9a44f970f10b3db106')");
                }
            }

            public void dropAllTables(final SupportSQLiteDatabase db) {
                boolean z = db instanceof SQLiteDatabase;
                if (z) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `ChatMessage`");
                } else {
                    db.execSQL("DROP TABLE IF EXISTS `ChatMessage`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `Contact`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `Contact`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `ChatConversation`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `ChatConversation`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `PendingAckMessages`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `PendingAckMessages`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `WorkgroupQueue`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `WorkgroupQueue`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `Template`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `Template`");
                }
                List list = ((RoomDatabase) ChatDatabase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((RoomDatabase.Callback) it.next()).onDestructiveMigration(db);
                    }
                }
            }

            public void onCreate(final SupportSQLiteDatabase db) {
                List list = ((RoomDatabase) ChatDatabase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((RoomDatabase.Callback) it.next()).onCreate(db);
                    }
                }
            }

            public void onOpen(final SupportSQLiteDatabase db) {
                ((RoomDatabase) ChatDatabase_Impl.this).mDatabase = db;
                ChatDatabase_Impl.this.internalInitInvalidationTracker(db);
                List list = ((RoomDatabase) ChatDatabase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((RoomDatabase.Callback) it.next()).onOpen(db);
                    }
                }
            }

            public void onPreMigrate(final SupportSQLiteDatabase db) {
                DBUtil.dropFtsSyncTriggers(db);
            }

            public RoomOpenHelper.ValidationResult onValidateSchema(final SupportSQLiteDatabase db) {
                HashMap map = new HashMap(19);
                map.put("message_order", new TableInfo.Column("message_order", "INTEGER", true, 1, (String) null, 1));
                map.put("message_id", new TableInfo.Column("message_id", "TEXT", true, 0, (String) null, 1));
                map.put("message_chat_id", new TableInfo.Column("message_chat_id", "TEXT", false, 0, (String) null, 1));
                map.put("message_thread_id", new TableInfo.Column("message_thread_id", "TEXT", false, 0, (String) null, 1));
                map.put("message_from_id", new TableInfo.Column("message_from_id", "TEXT", false, 0, (String) null, 1));
                map.put("message_type", new TableInfo.Column("message_type", "TEXT", false, 0, (String) null, 1));
                map.put("message_timestamp", new TableInfo.Column("message_timestamp", "INTEGER", true, 0, (String) null, 1));
                map.put("message_server_received_timestamp", new TableInfo.Column("message_server_received_timestamp", "TEXT", false, 0, (String) null, 1));
                map.put("message_server_delay_timestamp", new TableInfo.Column("message_server_delay_timestamp", "TEXT", false, 0, (String) null, 1));
                map.put("message_body", new TableInfo.Column("message_body", "TEXT", false, 0, (String) null, 1));
                map.put("message_event", new TableInfo.Column("message_event", "TEXT", false, 0, (String) null, 1));
                map.put("message_ack_type", new TableInfo.Column("message_ack_type", "TEXT", false, 0, (String) null, 1));
                map.put("message_read_by_list", new TableInfo.Column("message_read_by_list", "TEXT", false, 0, (String) null, 1));
                map.put("message_received_by_list", new TableInfo.Column("message_received_by_list", "TEXT", false, 0, (String) null, 1));
                map.put("message_last_owner", new TableInfo.Column("message_last_owner", "INTEGER", false, 0, (String) null, 1));
                map.put("message_push_sender_name", new TableInfo.Column("message_push_sender_name", "TEXT", false, 0, (String) null, 1));
                map.put("message_is_push", new TableInfo.Column("message_is_push", "INTEGER", true, 0, (String) null, 1));
                map.put("push_received", new TableInfo.Column("push_received", "INTEGER", true, 0, (String) null, 1));
                map.put("push_tracked", new TableInfo.Column("push_tracked", "INTEGER", true, 0, (String) null, 1));
                TableInfo tableInfo = new TableInfo("ChatMessage", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(db, "ChatMessage");
                if (!tableInfo.equals(tableInfo2)) {
                    return new RoomOpenHelper.ValidationResult(false, "ChatMessage(com.go.disney.disneycruise.chat.data.database.entities.ChatMessage).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
                }
                HashMap map2 = new HashMap(16);
                map2.put("contact_id", new TableInfo.Column("contact_id", "TEXT", true, 1, (String) null, 1));
                map2.put("contact_nickname", new TableInfo.Column("contact_nickname", "TEXT", false, 0, (String) null, 1));
                map2.put("contact_jid", new TableInfo.Column("contact_jid", "TEXT", false, 0, (String) null, 1));
                map2.put("contact_presence", new TableInfo.Column("contact_presence", "TEXT", false, 0, (String) null, 1));
                map2.put("contact_type", new TableInfo.Column("contact_type", "TEXT", false, 0, (String) null, 1));
                map2.put("contact_status", new TableInfo.Column("contact_status", "TEXT", false, 0, (String) null, 1));
                map2.put("contact_blocked", new TableInfo.Column("contact_blocked", "INTEGER", true, 0, (String) null, 1));
                map2.put("contact_stateroom", new TableInfo.Column("contact_stateroom", "INTEGER", true, 0, (String) null, 1));
                map2.put("contact_guest_id", new TableInfo.Column("contact_guest_id", "INTEGER", true, 0, (String) null, 1));
                map2.put("contact_coppa_restricted", new TableInfo.Column("contact_coppa_restricted", "INTEGER", true, 0, (String) null, 1));
                map2.put("contact_nickname_overridden", new TableInfo.Column("contact_nickname_overridden", "INTEGER", true, 0, (String) null, 1));
                map2.put("pin", new TableInfo.Column("pin", "INTEGER", false, 0, (String) null, 1));
                map2.put("contact_added_to_roster", new TableInfo.Column("contact_added_to_roster", "INTEGER", true, 0, (String) null, 1));
                map2.put("contact_hierarchy_order", new TableInfo.Column("contact_hierarchy_order", "INTEGER", true, 0, (String) null, 1));
                map2.put("contact_workgroup_id", new TableInfo.Column("contact_workgroup_id", "TEXT", false, 0, (String) null, 1));
                map2.put("contact_nickname_update_date", new TableInfo.Column("contact_nickname_update_date", "TEXT", false, 0, (String) null, 1));
                TableInfo tableInfo3 = new TableInfo("Contact", map2, new HashSet(0), new HashSet(0));
                TableInfo tableInfo4 = TableInfo.read(db, "Contact");
                if (!tableInfo3.equals(tableInfo4)) {
                    return new RoomOpenHelper.ValidationResult(false, "Contact(com.go.disney.disneycruise.chat.data.database.entities.Contact).\n Expected:\n" + tableInfo3 + "\n Found:\n" + tableInfo4);
                }
                HashMap map3 = new HashMap(11);
                map3.put("conversation_primary_key", new TableInfo.Column("conversation_primary_key", "INTEGER", true, 1, (String) null, 1));
                map3.put("conversation_chat_id", new TableInfo.Column("conversation_chat_id", "TEXT", false, 0, (String) null, 1));
                map3.put("conversation_contact_id", new TableInfo.Column("conversation_contact_id", "TEXT", false, 0, (String) null, 1));
                map3.put("conversation_contact_joined", new TableInfo.Column("conversation_contact_joined", "INTEGER", true, 0, (String) null, 1));
                map3.put("conversation_user_joined", new TableInfo.Column("conversation_user_joined", "INTEGER", true, 0, (String) null, 1));
                map3.put("conversation_type", new TableInfo.Column("conversation_type", "TEXT", false, 0, (String) null, 1));
                map3.put("visible_for_inbox", new TableInfo.Column("visible_for_inbox", "INTEGER", true, 0, (String) null, 1));
                map3.put("conversation_group_created", new TableInfo.Column("conversation_group_created", "INTEGER", false, 0, (String) null, 1));
                map3.put("conversation_messages_fetch_point", new TableInfo.Column("conversation_messages_fetch_point", "TEXT", false, 0, (String) null, 1));
                map3.put("conversation_workgroup_id", new TableInfo.Column("conversation_workgroup_id", "TEXT", false, 0, (String) null, 1));
                map3.put("conversation_status", new TableInfo.Column("conversation_status", "INTEGER", true, 0, (String) null, 1));
                TableInfo tableInfo5 = new TableInfo("ChatConversation", map3, new HashSet(0), new HashSet(0));
                TableInfo tableInfo6 = TableInfo.read(db, "ChatConversation");
                if (!tableInfo5.equals(tableInfo6)) {
                    return new RoomOpenHelper.ValidationResult(false, "ChatConversation(com.go.disney.disneycruise.chat.data.database.entities.ChatConversation).\n Expected:\n" + tableInfo5 + "\n Found:\n" + tableInfo6);
                }
                HashMap map4 = new HashMap(4);
                map4.put("status_message_id", new TableInfo.Column("status_message_id", "TEXT", true, 1, (String) null, 1));
                map4.put("status_message_from_id", new TableInfo.Column("status_message_from_id", "TEXT", false, 0, (String) null, 1));
                map4.put("status_message_type", new TableInfo.Column("status_message_type", "TEXT", false, 0, (String) null, 1));
                map4.put("status_message_ack_type", new TableInfo.Column("status_message_ack_type", "TEXT", false, 0, (String) null, 1));
                TableInfo tableInfo7 = new TableInfo("PendingAckMessages", map4, new HashSet(0), new HashSet(0));
                TableInfo tableInfo8 = TableInfo.read(db, "PendingAckMessages");
                if (!tableInfo7.equals(tableInfo8)) {
                    return new RoomOpenHelper.ValidationResult(false, "PendingAckMessages(com.go.disney.disneycruise.chat.data.database.entities.PendingAckMessages).\n Expected:\n" + tableInfo7 + "\n Found:\n" + tableInfo8);
                }
                HashMap map5 = new HashMap(3);
                map5.put("workgroup_id", new TableInfo.Column("workgroup_id", "TEXT", true, 1, (String) null, 1));
                map5.put("workgroup_position", new TableInfo.Column("workgroup_position", "INTEGER", true, 0, (String) null, 1));
                map5.put("workgroup_rejoined", new TableInfo.Column("workgroup_rejoined", "INTEGER", true, 0, (String) null, 1));
                TableInfo tableInfo9 = new TableInfo("WorkgroupQueue", map5, new HashSet(0), new HashSet(0));
                TableInfo tableInfo10 = TableInfo.read(db, "WorkgroupQueue");
                if (!tableInfo9.equals(tableInfo10)) {
                    return new RoomOpenHelper.ValidationResult(false, "WorkgroupQueue(com.go.disney.disneycruise.chat.data.database.entities.WorkgroupQueue).\n Expected:\n" + tableInfo9 + "\n Found:\n" + tableInfo10);
                }
                HashMap map6 = new HashMap(6);
                map6.put(AnalyticsConstants.EVENT_ID, new TableInfo.Column(AnalyticsConstants.EVENT_ID, "INTEGER", true, 1, (String) null, 1));
                map6.put("code", new TableInfo.Column("code", "TEXT", false, 0, (String) null, 1));
                map6.put("title", new TableInfo.Column("title", "TEXT", false, 0, (String) null, 1));
                map6.put(OnBoardMetricsAnalyticsConstants.SECTIONS, new TableInfo.Column(OnBoardMetricsAnalyticsConstants.SECTIONS, "TEXT", false, 0, (String) null, 1));
                map6.put("pages", new TableInfo.Column("pages", "TEXT", false, 0, (String) null, 1));
                map6.put(AppMeasurementSdk.ConditionalUserProperty.NAME, new TableInfo.Column(AppMeasurementSdk.ConditionalUserProperty.NAME, "TEXT", false, 0, (String) null, 1));
                HashSet hashSet = new HashSet(0);
                HashSet hashSet2 = new HashSet(1);
                hashSet2.add(new TableInfo.Index("index_Template_name", true, Arrays.asList(AppMeasurementSdk.ConditionalUserProperty.NAME), Arrays.asList("ASC")));
                TableInfo tableInfo11 = new TableInfo("Template", map6, hashSet, hashSet2);
                TableInfo tableInfo12 = TableInfo.read(db, "Template");
                if (!tableInfo11.equals(tableInfo12)) {
                    return new RoomOpenHelper.ValidationResult(false, "Template(com.go.disney.disneycruise.onboard.data.futurecruisecontent.model.Template).\n Expected:\n" + tableInfo11 + "\n Found:\n" + tableInfo12);
                }
                return new RoomOpenHelper.ValidationResult(true, (String) null);
            }
        }, "dbfcfa5ddd60dc9a44f970f10b3db106", "50154d1b4ee20501db9ab96b402f6394")).build());
    }

    protected InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), new String[]{"ChatMessage", "Contact", "ChatConversation", "PendingAckMessages", "WorkgroupQueue", "Template"});
    }

    public void clearAllTables() {
        boolean zInTransaction;
        super.assertNotMainThread();
        SQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `ChatMessage`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `ChatMessage`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `Contact`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `Contact`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `ChatConversation`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `ChatConversation`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `PendingAckMessages`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `PendingAckMessages`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `WorkgroupQueue`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `WorkgroupQueue`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `Template`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `Template`");
            }
            super.setTransactionSuccessful();
            if (zInTransaction) {
                return;
            }
        } finally {
            super.endTransaction();
            writableDatabase.query("PRAGMA wal_checkpoint(FULL)").close();
            if (!writableDatabase.inTransaction()) {
                if (!(writableDatabase instanceof SQLiteDatabase)) {
                    writableDatabase.execSQL("VACUUM");
                } else {
                    SQLiteInstrumentation.execSQL(writableDatabase, "VACUUM");
                }
            }
        }
    }

    protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(ChatConversationDao.class, ChatConversationDao_Impl.getRequiredConverters());
        map.put(ChatInboxDao.class, ChatInboxDao_Impl.getRequiredConverters());
        map.put(ContactDao.class, ContactDao_Impl.getRequiredConverters());
        map.put(ChatMessageDao.class, ChatMessageDao_Impl.getRequiredConverters());
        map.put(PendingAckMessagesDao.class, PendingAckMessagesDao_Impl.getRequiredConverters());
        map.put(VirtualDeskContactDao.class, VirtualDeskContactDao_Impl.getRequiredConverters());
        map.put(WorkgroupQueueDao.class, WorkgroupQueueDao_Impl.getRequiredConverters());
        return map;
    }

    public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    public List<Migration> getAutoMigrations(final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
        return new ArrayList();
    }

    @Override // com.go.disney.disneycruise.chat.data.database.ChatDatabase
    public ChatConversationDao chatConversationsDao() {
        ChatConversationDao chatConversationDao;
        if (this._chatConversationDao != null) {
            return this._chatConversationDao;
        }
        synchronized (this) {
            try {
                if (this._chatConversationDao == null) {
                    this._chatConversationDao = new ChatConversationDao_Impl(this);
                }
                chatConversationDao = this._chatConversationDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return chatConversationDao;
    }

    @Override // com.go.disney.disneycruise.chat.data.database.ChatDatabase
    public ChatInboxDao chatInboxDao() {
        ChatInboxDao chatInboxDao;
        if (this._chatInboxDao != null) {
            return this._chatInboxDao;
        }
        synchronized (this) {
            try {
                if (this._chatInboxDao == null) {
                    this._chatInboxDao = new ChatInboxDao_Impl(this);
                }
                chatInboxDao = this._chatInboxDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return chatInboxDao;
    }

    @Override // com.go.disney.disneycruise.chat.data.database.ChatDatabase
    public ContactDao contactsDao() {
        ContactDao contactDao;
        if (this._contactDao != null) {
            return this._contactDao;
        }
        synchronized (this) {
            try {
                if (this._contactDao == null) {
                    this._contactDao = new ContactDao_Impl(this);
                }
                contactDao = this._contactDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return contactDao;
    }

    @Override // com.go.disney.disneycruise.chat.data.database.ChatDatabase
    public ChatMessageDao messageDao() {
        ChatMessageDao chatMessageDao;
        if (this._chatMessageDao != null) {
            return this._chatMessageDao;
        }
        synchronized (this) {
            try {
                if (this._chatMessageDao == null) {
                    this._chatMessageDao = new ChatMessageDao_Impl(this);
                }
                chatMessageDao = this._chatMessageDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return chatMessageDao;
    }

    @Override // com.go.disney.disneycruise.chat.data.database.ChatDatabase
    public PendingAckMessagesDao pendingAckMessageDao() {
        PendingAckMessagesDao pendingAckMessagesDao;
        if (this._pendingAckMessagesDao != null) {
            return this._pendingAckMessagesDao;
        }
        synchronized (this) {
            try {
                if (this._pendingAckMessagesDao == null) {
                    this._pendingAckMessagesDao = new PendingAckMessagesDao_Impl(this);
                }
                pendingAckMessagesDao = this._pendingAckMessagesDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return pendingAckMessagesDao;
    }

    @Override // com.go.disney.disneycruise.chat.data.database.ChatDatabase
    public VirtualDeskContactDao virtualDeskContactDao() {
        VirtualDeskContactDao virtualDeskContactDao;
        if (this._virtualDeskContactDao != null) {
            return this._virtualDeskContactDao;
        }
        synchronized (this) {
            try {
                if (this._virtualDeskContactDao == null) {
                    this._virtualDeskContactDao = new VirtualDeskContactDao_Impl(this);
                }
                virtualDeskContactDao = this._virtualDeskContactDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return virtualDeskContactDao;
    }

    @Override // com.go.disney.disneycruise.chat.data.database.ChatDatabase
    public WorkgroupQueueDao workgroupQueue() {
        WorkgroupQueueDao workgroupQueueDao;
        if (this._workgroupQueueDao != null) {
            return this._workgroupQueueDao;
        }
        synchronized (this) {
            try {
                if (this._workgroupQueueDao == null) {
                    this._workgroupQueueDao = new WorkgroupQueueDao_Impl(this);
                }
                workgroupQueueDao = this._workgroupQueueDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return workgroupQueueDao;
    }
}
