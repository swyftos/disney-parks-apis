package com.urbanairship.automation.storage;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.collection.ArrayMap;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.RelationUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.urbanairship.json.JsonTypeConverters;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class AutomationDao_Impl extends AutomationDao {
    private final RoomDatabase __db;
    private final EntityDeletionOrUpdateAdapter __deletionAdapterOfScheduleEntity;
    private final EntityInsertionAdapter __insertionAdapterOfScheduleEntity;
    private final EntityInsertionAdapter __insertionAdapterOfTriggerEntity;
    private final JsonTypeConverters __jsonTypeConverters = new JsonTypeConverters();

    public AutomationDao_Impl(@NonNull RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
        this.__insertionAdapterOfScheduleEntity = new EntityInsertionAdapter(roomDatabase) { // from class: com.urbanairship.automation.storage.AutomationDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `schedules` (`id`,`scheduleId`,`group`,`metadata`,`limit`,`priority`,`triggeredTime`,`scheduleStart`,`scheduleEnd`,`editGracePeriod`,`interval`,`scheduleType`,`data`,`count`,`executionState`,`executionStateChangeDate`,`triggerContext`,`appState`,`screens`,`seconds`,`regionId`,`audience`,`campaigns`,`reportingContext`,`frequencyConstraintIds`,`messageType`,`bypassHoldoutGroups`,`newUserEvaluationDate`,`productId`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, ScheduleEntity scheduleEntity) {
                supportSQLiteStatement.bindLong(1, scheduleEntity.id);
                supportSQLiteStatement.bindString(2, scheduleEntity.scheduleId);
                String str = scheduleEntity.group;
                if (str == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, str);
                }
                String strJsonMapToString = AutomationDao_Impl.this.__jsonTypeConverters.jsonMapToString(scheduleEntity.metadata);
                if (strJsonMapToString == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, strJsonMapToString);
                }
                supportSQLiteStatement.bindLong(5, scheduleEntity.limit);
                supportSQLiteStatement.bindLong(6, scheduleEntity.priority);
                supportSQLiteStatement.bindLong(7, scheduleEntity.triggeredTime);
                supportSQLiteStatement.bindLong(8, scheduleEntity.scheduleStart);
                supportSQLiteStatement.bindLong(9, scheduleEntity.scheduleEnd);
                supportSQLiteStatement.bindLong(10, scheduleEntity.editGracePeriod);
                supportSQLiteStatement.bindLong(11, scheduleEntity.interval);
                supportSQLiteStatement.bindString(12, scheduleEntity.scheduleType);
                String strJsonValueToString = AutomationDao_Impl.this.__jsonTypeConverters.jsonValueToString(scheduleEntity.data);
                if (strJsonValueToString == null) {
                    supportSQLiteStatement.bindNull(13);
                } else {
                    supportSQLiteStatement.bindString(13, strJsonValueToString);
                }
                supportSQLiteStatement.bindLong(14, scheduleEntity.count);
                supportSQLiteStatement.bindLong(15, scheduleEntity.executionState);
                supportSQLiteStatement.bindLong(16, scheduleEntity.executionStateChangeDate);
                String str2 = scheduleEntity.triggerContext;
                if (str2 == null) {
                    supportSQLiteStatement.bindNull(17);
                } else {
                    supportSQLiteStatement.bindString(17, str2);
                }
                supportSQLiteStatement.bindLong(18, scheduleEntity.appState);
                supportSQLiteStatement.bindString(19, Converters.fromArrayList(scheduleEntity.screens));
                supportSQLiteStatement.bindLong(20, scheduleEntity.seconds);
                String str3 = scheduleEntity.regionId;
                if (str3 == null) {
                    supportSQLiteStatement.bindNull(21);
                } else {
                    supportSQLiteStatement.bindString(21, str3);
                }
                String str4 = scheduleEntity.audience;
                if (str4 == null) {
                    supportSQLiteStatement.bindNull(22);
                } else {
                    supportSQLiteStatement.bindString(22, str4);
                }
                String strJsonValueToString2 = AutomationDao_Impl.this.__jsonTypeConverters.jsonValueToString(scheduleEntity.campaigns);
                if (strJsonValueToString2 == null) {
                    supportSQLiteStatement.bindNull(23);
                } else {
                    supportSQLiteStatement.bindString(23, strJsonValueToString2);
                }
                String strJsonValueToString3 = AutomationDao_Impl.this.__jsonTypeConverters.jsonValueToString(scheduleEntity.reportingContext);
                if (strJsonValueToString3 == null) {
                    supportSQLiteStatement.bindNull(24);
                } else {
                    supportSQLiteStatement.bindString(24, strJsonValueToString3);
                }
                supportSQLiteStatement.bindString(25, Converters.fromArrayList(scheduleEntity.frequencyConstraintIds));
                String str5 = scheduleEntity.messageType;
                if (str5 == null) {
                    supportSQLiteStatement.bindNull(26);
                } else {
                    supportSQLiteStatement.bindString(26, str5);
                }
                supportSQLiteStatement.bindLong(27, scheduleEntity.bypassHoldoutGroups ? 1L : 0L);
                supportSQLiteStatement.bindLong(28, scheduleEntity.newUserEvaluationDate);
                String str6 = scheduleEntity.productId;
                if (str6 == null) {
                    supportSQLiteStatement.bindNull(29);
                } else {
                    supportSQLiteStatement.bindString(29, str6);
                }
            }
        };
        this.__insertionAdapterOfTriggerEntity = new EntityInsertionAdapter(roomDatabase) { // from class: com.urbanairship.automation.storage.AutomationDao_Impl.2
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `triggers` (`id`,`triggerType`,`goal`,`jsonPredicate`,`isCancellation`,`progress`,`parentScheduleId`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, TriggerEntity triggerEntity) {
                supportSQLiteStatement.bindLong(1, triggerEntity.id);
                supportSQLiteStatement.bindLong(2, triggerEntity.triggerType);
                supportSQLiteStatement.bindDouble(3, triggerEntity.goal);
                String strJsonPredicateToString = AutomationDao_Impl.this.__jsonTypeConverters.jsonPredicateToString(triggerEntity.jsonPredicate);
                if (strJsonPredicateToString == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, strJsonPredicateToString);
                }
                supportSQLiteStatement.bindLong(5, triggerEntity.isCancellation ? 1L : 0L);
                supportSQLiteStatement.bindDouble(6, triggerEntity.progress);
                supportSQLiteStatement.bindString(7, triggerEntity.parentScheduleId);
            }
        };
        this.__deletionAdapterOfScheduleEntity = new EntityDeletionOrUpdateAdapter(roomDatabase) { // from class: com.urbanairship.automation.storage.AutomationDao_Impl.3
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "DELETE FROM `schedules` WHERE `id` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, ScheduleEntity scheduleEntity) {
                supportSQLiteStatement.bindLong(1, scheduleEntity.id);
            }
        };
    }

    @Override // com.urbanairship.automation.storage.AutomationDao
    public void insert(ScheduleEntity scheduleEntity, List<TriggerEntity> list) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfScheduleEntity.insert(scheduleEntity);
            this.__insertionAdapterOfTriggerEntity.insert((Iterable) list);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.urbanairship.automation.storage.AutomationDao
    public void delete(ScheduleEntity scheduleEntity) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfScheduleEntity.handle(scheduleEntity);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.urbanairship.automation.storage.AutomationDao
    public void insert(Collection<FullSchedule> collection) {
        this.__db.beginTransaction();
        try {
            super.insert(collection);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x02ab A[Catch: all -> 0x011d, TryCatch #2 {all -> 0x011d, blocks: (B:6:0x006c, B:7:0x00f2, B:9:0x00f8, B:14:0x010c, B:16:0x0112, B:12:0x0102, B:21:0x0127, B:22:0x013b, B:24:0x0141, B:26:0x0147, B:28:0x014d, B:30:0x0153, B:32:0x0159, B:34:0x015f, B:36:0x0165, B:38:0x016b, B:40:0x0171, B:42:0x0177, B:44:0x017d, B:46:0x0183, B:48:0x018b, B:50:0x0195, B:52:0x019f, B:54:0x01a9, B:56:0x01b3, B:58:0x01bd, B:60:0x01c7, B:62:0x01d1, B:64:0x01db, B:66:0x01e5, B:68:0x01ef, B:70:0x01f9, B:72:0x0203, B:74:0x020d, B:76:0x0217, B:78:0x0221, B:80:0x022b, B:102:0x0292, B:104:0x02ab, B:106:0x02b5, B:110:0x02c5, B:114:0x0311, B:116:0x033f, B:119:0x034e, B:121:0x0376, B:124:0x0383, B:126:0x0389, B:129:0x039a, B:133:0x03b0, B:137:0x03ca, B:139:0x03e6, B:142:0x03f7, B:146:0x0402, B:148:0x0418, B:150:0x0422, B:155:0x0430, B:158:0x0447, B:157:0x043d, B:153:0x042a, B:149:0x041c, B:141:0x03ee, B:136:0x03c4, B:132:0x03a6, B:128:0x0391, B:123:0x037c, B:118:0x0347, B:113:0x030b, B:109:0x02bf, B:105:0x02af, B:159:0x0476), top: B:174:0x006c }] */
    /* JADX WARN: Code duplicated, block: B:105:0x02af A[Catch: all -> 0x011d, TryCatch #2 {all -> 0x011d, blocks: (B:6:0x006c, B:7:0x00f2, B:9:0x00f8, B:14:0x010c, B:16:0x0112, B:12:0x0102, B:21:0x0127, B:22:0x013b, B:24:0x0141, B:26:0x0147, B:28:0x014d, B:30:0x0153, B:32:0x0159, B:34:0x015f, B:36:0x0165, B:38:0x016b, B:40:0x0171, B:42:0x0177, B:44:0x017d, B:46:0x0183, B:48:0x018b, B:50:0x0195, B:52:0x019f, B:54:0x01a9, B:56:0x01b3, B:58:0x01bd, B:60:0x01c7, B:62:0x01d1, B:64:0x01db, B:66:0x01e5, B:68:0x01ef, B:70:0x01f9, B:72:0x0203, B:74:0x020d, B:76:0x0217, B:78:0x0221, B:80:0x022b, B:102:0x0292, B:104:0x02ab, B:106:0x02b5, B:110:0x02c5, B:114:0x0311, B:116:0x033f, B:119:0x034e, B:121:0x0376, B:124:0x0383, B:126:0x0389, B:129:0x039a, B:133:0x03b0, B:137:0x03ca, B:139:0x03e6, B:142:0x03f7, B:146:0x0402, B:148:0x0418, B:150:0x0422, B:155:0x0430, B:158:0x0447, B:157:0x043d, B:153:0x042a, B:149:0x041c, B:141:0x03ee, B:136:0x03c4, B:132:0x03a6, B:128:0x0391, B:123:0x037c, B:118:0x0347, B:113:0x030b, B:109:0x02bf, B:105:0x02af, B:159:0x0476), top: B:174:0x006c }] */
    /* JADX WARN: Code duplicated, block: B:108:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:109:0x02bf A[Catch: all -> 0x011d, TryCatch #2 {all -> 0x011d, blocks: (B:6:0x006c, B:7:0x00f2, B:9:0x00f8, B:14:0x010c, B:16:0x0112, B:12:0x0102, B:21:0x0127, B:22:0x013b, B:24:0x0141, B:26:0x0147, B:28:0x014d, B:30:0x0153, B:32:0x0159, B:34:0x015f, B:36:0x0165, B:38:0x016b, B:40:0x0171, B:42:0x0177, B:44:0x017d, B:46:0x0183, B:48:0x018b, B:50:0x0195, B:52:0x019f, B:54:0x01a9, B:56:0x01b3, B:58:0x01bd, B:60:0x01c7, B:62:0x01d1, B:64:0x01db, B:66:0x01e5, B:68:0x01ef, B:70:0x01f9, B:72:0x0203, B:74:0x020d, B:76:0x0217, B:78:0x0221, B:80:0x022b, B:102:0x0292, B:104:0x02ab, B:106:0x02b5, B:110:0x02c5, B:114:0x0311, B:116:0x033f, B:119:0x034e, B:121:0x0376, B:124:0x0383, B:126:0x0389, B:129:0x039a, B:133:0x03b0, B:137:0x03ca, B:139:0x03e6, B:142:0x03f7, B:146:0x0402, B:148:0x0418, B:150:0x0422, B:155:0x0430, B:158:0x0447, B:157:0x043d, B:153:0x042a, B:149:0x041c, B:141:0x03ee, B:136:0x03c4, B:132:0x03a6, B:128:0x0391, B:123:0x037c, B:118:0x0347, B:113:0x030b, B:109:0x02bf, B:105:0x02af, B:159:0x0476), top: B:174:0x006c }] */
    /* JADX WARN: Code duplicated, block: B:112:0x0307  */
    /* JADX WARN: Code duplicated, block: B:113:0x030b A[Catch: all -> 0x011d, TryCatch #2 {all -> 0x011d, blocks: (B:6:0x006c, B:7:0x00f2, B:9:0x00f8, B:14:0x010c, B:16:0x0112, B:12:0x0102, B:21:0x0127, B:22:0x013b, B:24:0x0141, B:26:0x0147, B:28:0x014d, B:30:0x0153, B:32:0x0159, B:34:0x015f, B:36:0x0165, B:38:0x016b, B:40:0x0171, B:42:0x0177, B:44:0x017d, B:46:0x0183, B:48:0x018b, B:50:0x0195, B:52:0x019f, B:54:0x01a9, B:56:0x01b3, B:58:0x01bd, B:60:0x01c7, B:62:0x01d1, B:64:0x01db, B:66:0x01e5, B:68:0x01ef, B:70:0x01f9, B:72:0x0203, B:74:0x020d, B:76:0x0217, B:78:0x0221, B:80:0x022b, B:102:0x0292, B:104:0x02ab, B:106:0x02b5, B:110:0x02c5, B:114:0x0311, B:116:0x033f, B:119:0x034e, B:121:0x0376, B:124:0x0383, B:126:0x0389, B:129:0x039a, B:133:0x03b0, B:137:0x03ca, B:139:0x03e6, B:142:0x03f7, B:146:0x0402, B:148:0x0418, B:150:0x0422, B:155:0x0430, B:158:0x0447, B:157:0x043d, B:153:0x042a, B:149:0x041c, B:141:0x03ee, B:136:0x03c4, B:132:0x03a6, B:128:0x0391, B:123:0x037c, B:118:0x0347, B:113:0x030b, B:109:0x02bf, B:105:0x02af, B:159:0x0476), top: B:174:0x006c }] */
    /* JADX WARN: Code duplicated, block: B:116:0x033f A[Catch: all -> 0x011d, TryCatch #2 {all -> 0x011d, blocks: (B:6:0x006c, B:7:0x00f2, B:9:0x00f8, B:14:0x010c, B:16:0x0112, B:12:0x0102, B:21:0x0127, B:22:0x013b, B:24:0x0141, B:26:0x0147, B:28:0x014d, B:30:0x0153, B:32:0x0159, B:34:0x015f, B:36:0x0165, B:38:0x016b, B:40:0x0171, B:42:0x0177, B:44:0x017d, B:46:0x0183, B:48:0x018b, B:50:0x0195, B:52:0x019f, B:54:0x01a9, B:56:0x01b3, B:58:0x01bd, B:60:0x01c7, B:62:0x01d1, B:64:0x01db, B:66:0x01e5, B:68:0x01ef, B:70:0x01f9, B:72:0x0203, B:74:0x020d, B:76:0x0217, B:78:0x0221, B:80:0x022b, B:102:0x0292, B:104:0x02ab, B:106:0x02b5, B:110:0x02c5, B:114:0x0311, B:116:0x033f, B:119:0x034e, B:121:0x0376, B:124:0x0383, B:126:0x0389, B:129:0x039a, B:133:0x03b0, B:137:0x03ca, B:139:0x03e6, B:142:0x03f7, B:146:0x0402, B:148:0x0418, B:150:0x0422, B:155:0x0430, B:158:0x0447, B:157:0x043d, B:153:0x042a, B:149:0x041c, B:141:0x03ee, B:136:0x03c4, B:132:0x03a6, B:128:0x0391, B:123:0x037c, B:118:0x0347, B:113:0x030b, B:109:0x02bf, B:105:0x02af, B:159:0x0476), top: B:174:0x006c }] */
    /* JADX WARN: Code duplicated, block: B:118:0x0347 A[Catch: all -> 0x011d, TryCatch #2 {all -> 0x011d, blocks: (B:6:0x006c, B:7:0x00f2, B:9:0x00f8, B:14:0x010c, B:16:0x0112, B:12:0x0102, B:21:0x0127, B:22:0x013b, B:24:0x0141, B:26:0x0147, B:28:0x014d, B:30:0x0153, B:32:0x0159, B:34:0x015f, B:36:0x0165, B:38:0x016b, B:40:0x0171, B:42:0x0177, B:44:0x017d, B:46:0x0183, B:48:0x018b, B:50:0x0195, B:52:0x019f, B:54:0x01a9, B:56:0x01b3, B:58:0x01bd, B:60:0x01c7, B:62:0x01d1, B:64:0x01db, B:66:0x01e5, B:68:0x01ef, B:70:0x01f9, B:72:0x0203, B:74:0x020d, B:76:0x0217, B:78:0x0221, B:80:0x022b, B:102:0x0292, B:104:0x02ab, B:106:0x02b5, B:110:0x02c5, B:114:0x0311, B:116:0x033f, B:119:0x034e, B:121:0x0376, B:124:0x0383, B:126:0x0389, B:129:0x039a, B:133:0x03b0, B:137:0x03ca, B:139:0x03e6, B:142:0x03f7, B:146:0x0402, B:148:0x0418, B:150:0x0422, B:155:0x0430, B:158:0x0447, B:157:0x043d, B:153:0x042a, B:149:0x041c, B:141:0x03ee, B:136:0x03c4, B:132:0x03a6, B:128:0x0391, B:123:0x037c, B:118:0x0347, B:113:0x030b, B:109:0x02bf, B:105:0x02af, B:159:0x0476), top: B:174:0x006c }] */
    /* JADX WARN: Code duplicated, block: B:121:0x0376 A[Catch: all -> 0x011d, TryCatch #2 {all -> 0x011d, blocks: (B:6:0x006c, B:7:0x00f2, B:9:0x00f8, B:14:0x010c, B:16:0x0112, B:12:0x0102, B:21:0x0127, B:22:0x013b, B:24:0x0141, B:26:0x0147, B:28:0x014d, B:30:0x0153, B:32:0x0159, B:34:0x015f, B:36:0x0165, B:38:0x016b, B:40:0x0171, B:42:0x0177, B:44:0x017d, B:46:0x0183, B:48:0x018b, B:50:0x0195, B:52:0x019f, B:54:0x01a9, B:56:0x01b3, B:58:0x01bd, B:60:0x01c7, B:62:0x01d1, B:64:0x01db, B:66:0x01e5, B:68:0x01ef, B:70:0x01f9, B:72:0x0203, B:74:0x020d, B:76:0x0217, B:78:0x0221, B:80:0x022b, B:102:0x0292, B:104:0x02ab, B:106:0x02b5, B:110:0x02c5, B:114:0x0311, B:116:0x033f, B:119:0x034e, B:121:0x0376, B:124:0x0383, B:126:0x0389, B:129:0x039a, B:133:0x03b0, B:137:0x03ca, B:139:0x03e6, B:142:0x03f7, B:146:0x0402, B:148:0x0418, B:150:0x0422, B:155:0x0430, B:158:0x0447, B:157:0x043d, B:153:0x042a, B:149:0x041c, B:141:0x03ee, B:136:0x03c4, B:132:0x03a6, B:128:0x0391, B:123:0x037c, B:118:0x0347, B:113:0x030b, B:109:0x02bf, B:105:0x02af, B:159:0x0476), top: B:174:0x006c }] */
    /* JADX WARN: Code duplicated, block: B:123:0x037c A[Catch: all -> 0x011d, TryCatch #2 {all -> 0x011d, blocks: (B:6:0x006c, B:7:0x00f2, B:9:0x00f8, B:14:0x010c, B:16:0x0112, B:12:0x0102, B:21:0x0127, B:22:0x013b, B:24:0x0141, B:26:0x0147, B:28:0x014d, B:30:0x0153, B:32:0x0159, B:34:0x015f, B:36:0x0165, B:38:0x016b, B:40:0x0171, B:42:0x0177, B:44:0x017d, B:46:0x0183, B:48:0x018b, B:50:0x0195, B:52:0x019f, B:54:0x01a9, B:56:0x01b3, B:58:0x01bd, B:60:0x01c7, B:62:0x01d1, B:64:0x01db, B:66:0x01e5, B:68:0x01ef, B:70:0x01f9, B:72:0x0203, B:74:0x020d, B:76:0x0217, B:78:0x0221, B:80:0x022b, B:102:0x0292, B:104:0x02ab, B:106:0x02b5, B:110:0x02c5, B:114:0x0311, B:116:0x033f, B:119:0x034e, B:121:0x0376, B:124:0x0383, B:126:0x0389, B:129:0x039a, B:133:0x03b0, B:137:0x03ca, B:139:0x03e6, B:142:0x03f7, B:146:0x0402, B:148:0x0418, B:150:0x0422, B:155:0x0430, B:158:0x0447, B:157:0x043d, B:153:0x042a, B:149:0x041c, B:141:0x03ee, B:136:0x03c4, B:132:0x03a6, B:128:0x0391, B:123:0x037c, B:118:0x0347, B:113:0x030b, B:109:0x02bf, B:105:0x02af, B:159:0x0476), top: B:174:0x006c }] */
    /* JADX WARN: Code duplicated, block: B:126:0x0389 A[Catch: all -> 0x011d, TryCatch #2 {all -> 0x011d, blocks: (B:6:0x006c, B:7:0x00f2, B:9:0x00f8, B:14:0x010c, B:16:0x0112, B:12:0x0102, B:21:0x0127, B:22:0x013b, B:24:0x0141, B:26:0x0147, B:28:0x014d, B:30:0x0153, B:32:0x0159, B:34:0x015f, B:36:0x0165, B:38:0x016b, B:40:0x0171, B:42:0x0177, B:44:0x017d, B:46:0x0183, B:48:0x018b, B:50:0x0195, B:52:0x019f, B:54:0x01a9, B:56:0x01b3, B:58:0x01bd, B:60:0x01c7, B:62:0x01d1, B:64:0x01db, B:66:0x01e5, B:68:0x01ef, B:70:0x01f9, B:72:0x0203, B:74:0x020d, B:76:0x0217, B:78:0x0221, B:80:0x022b, B:102:0x0292, B:104:0x02ab, B:106:0x02b5, B:110:0x02c5, B:114:0x0311, B:116:0x033f, B:119:0x034e, B:121:0x0376, B:124:0x0383, B:126:0x0389, B:129:0x039a, B:133:0x03b0, B:137:0x03ca, B:139:0x03e6, B:142:0x03f7, B:146:0x0402, B:148:0x0418, B:150:0x0422, B:155:0x0430, B:158:0x0447, B:157:0x043d, B:153:0x042a, B:149:0x041c, B:141:0x03ee, B:136:0x03c4, B:132:0x03a6, B:128:0x0391, B:123:0x037c, B:118:0x0347, B:113:0x030b, B:109:0x02bf, B:105:0x02af, B:159:0x0476), top: B:174:0x006c }] */
    /* JADX WARN: Code duplicated, block: B:128:0x0391 A[Catch: all -> 0x011d, TryCatch #2 {all -> 0x011d, blocks: (B:6:0x006c, B:7:0x00f2, B:9:0x00f8, B:14:0x010c, B:16:0x0112, B:12:0x0102, B:21:0x0127, B:22:0x013b, B:24:0x0141, B:26:0x0147, B:28:0x014d, B:30:0x0153, B:32:0x0159, B:34:0x015f, B:36:0x0165, B:38:0x016b, B:40:0x0171, B:42:0x0177, B:44:0x017d, B:46:0x0183, B:48:0x018b, B:50:0x0195, B:52:0x019f, B:54:0x01a9, B:56:0x01b3, B:58:0x01bd, B:60:0x01c7, B:62:0x01d1, B:64:0x01db, B:66:0x01e5, B:68:0x01ef, B:70:0x01f9, B:72:0x0203, B:74:0x020d, B:76:0x0217, B:78:0x0221, B:80:0x022b, B:102:0x0292, B:104:0x02ab, B:106:0x02b5, B:110:0x02c5, B:114:0x0311, B:116:0x033f, B:119:0x034e, B:121:0x0376, B:124:0x0383, B:126:0x0389, B:129:0x039a, B:133:0x03b0, B:137:0x03ca, B:139:0x03e6, B:142:0x03f7, B:146:0x0402, B:148:0x0418, B:150:0x0422, B:155:0x0430, B:158:0x0447, B:157:0x043d, B:153:0x042a, B:149:0x041c, B:141:0x03ee, B:136:0x03c4, B:132:0x03a6, B:128:0x0391, B:123:0x037c, B:118:0x0347, B:113:0x030b, B:109:0x02bf, B:105:0x02af, B:159:0x0476), top: B:174:0x006c }] */
    /* JADX WARN: Code duplicated, block: B:131:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:132:0x03a6 A[Catch: all -> 0x011d, TryCatch #2 {all -> 0x011d, blocks: (B:6:0x006c, B:7:0x00f2, B:9:0x00f8, B:14:0x010c, B:16:0x0112, B:12:0x0102, B:21:0x0127, B:22:0x013b, B:24:0x0141, B:26:0x0147, B:28:0x014d, B:30:0x0153, B:32:0x0159, B:34:0x015f, B:36:0x0165, B:38:0x016b, B:40:0x0171, B:42:0x0177, B:44:0x017d, B:46:0x0183, B:48:0x018b, B:50:0x0195, B:52:0x019f, B:54:0x01a9, B:56:0x01b3, B:58:0x01bd, B:60:0x01c7, B:62:0x01d1, B:64:0x01db, B:66:0x01e5, B:68:0x01ef, B:70:0x01f9, B:72:0x0203, B:74:0x020d, B:76:0x0217, B:78:0x0221, B:80:0x022b, B:102:0x0292, B:104:0x02ab, B:106:0x02b5, B:110:0x02c5, B:114:0x0311, B:116:0x033f, B:119:0x034e, B:121:0x0376, B:124:0x0383, B:126:0x0389, B:129:0x039a, B:133:0x03b0, B:137:0x03ca, B:139:0x03e6, B:142:0x03f7, B:146:0x0402, B:148:0x0418, B:150:0x0422, B:155:0x0430, B:158:0x0447, B:157:0x043d, B:153:0x042a, B:149:0x041c, B:141:0x03ee, B:136:0x03c4, B:132:0x03a6, B:128:0x0391, B:123:0x037c, B:118:0x0347, B:113:0x030b, B:109:0x02bf, B:105:0x02af, B:159:0x0476), top: B:174:0x006c }] */
    /* JADX WARN: Code duplicated, block: B:135:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:136:0x03c4 A[Catch: all -> 0x011d, TryCatch #2 {all -> 0x011d, blocks: (B:6:0x006c, B:7:0x00f2, B:9:0x00f8, B:14:0x010c, B:16:0x0112, B:12:0x0102, B:21:0x0127, B:22:0x013b, B:24:0x0141, B:26:0x0147, B:28:0x014d, B:30:0x0153, B:32:0x0159, B:34:0x015f, B:36:0x0165, B:38:0x016b, B:40:0x0171, B:42:0x0177, B:44:0x017d, B:46:0x0183, B:48:0x018b, B:50:0x0195, B:52:0x019f, B:54:0x01a9, B:56:0x01b3, B:58:0x01bd, B:60:0x01c7, B:62:0x01d1, B:64:0x01db, B:66:0x01e5, B:68:0x01ef, B:70:0x01f9, B:72:0x0203, B:74:0x020d, B:76:0x0217, B:78:0x0221, B:80:0x022b, B:102:0x0292, B:104:0x02ab, B:106:0x02b5, B:110:0x02c5, B:114:0x0311, B:116:0x033f, B:119:0x034e, B:121:0x0376, B:124:0x0383, B:126:0x0389, B:129:0x039a, B:133:0x03b0, B:137:0x03ca, B:139:0x03e6, B:142:0x03f7, B:146:0x0402, B:148:0x0418, B:150:0x0422, B:155:0x0430, B:158:0x0447, B:157:0x043d, B:153:0x042a, B:149:0x041c, B:141:0x03ee, B:136:0x03c4, B:132:0x03a6, B:128:0x0391, B:123:0x037c, B:118:0x0347, B:113:0x030b, B:109:0x02bf, B:105:0x02af, B:159:0x0476), top: B:174:0x006c }] */
    /* JADX WARN: Code duplicated, block: B:139:0x03e6 A[Catch: all -> 0x011d, TryCatch #2 {all -> 0x011d, blocks: (B:6:0x006c, B:7:0x00f2, B:9:0x00f8, B:14:0x010c, B:16:0x0112, B:12:0x0102, B:21:0x0127, B:22:0x013b, B:24:0x0141, B:26:0x0147, B:28:0x014d, B:30:0x0153, B:32:0x0159, B:34:0x015f, B:36:0x0165, B:38:0x016b, B:40:0x0171, B:42:0x0177, B:44:0x017d, B:46:0x0183, B:48:0x018b, B:50:0x0195, B:52:0x019f, B:54:0x01a9, B:56:0x01b3, B:58:0x01bd, B:60:0x01c7, B:62:0x01d1, B:64:0x01db, B:66:0x01e5, B:68:0x01ef, B:70:0x01f9, B:72:0x0203, B:74:0x020d, B:76:0x0217, B:78:0x0221, B:80:0x022b, B:102:0x0292, B:104:0x02ab, B:106:0x02b5, B:110:0x02c5, B:114:0x0311, B:116:0x033f, B:119:0x034e, B:121:0x0376, B:124:0x0383, B:126:0x0389, B:129:0x039a, B:133:0x03b0, B:137:0x03ca, B:139:0x03e6, B:142:0x03f7, B:146:0x0402, B:148:0x0418, B:150:0x0422, B:155:0x0430, B:158:0x0447, B:157:0x043d, B:153:0x042a, B:149:0x041c, B:141:0x03ee, B:136:0x03c4, B:132:0x03a6, B:128:0x0391, B:123:0x037c, B:118:0x0347, B:113:0x030b, B:109:0x02bf, B:105:0x02af, B:159:0x0476), top: B:174:0x006c }] */
    /* JADX WARN: Code duplicated, block: B:141:0x03ee A[Catch: all -> 0x011d, TryCatch #2 {all -> 0x011d, blocks: (B:6:0x006c, B:7:0x00f2, B:9:0x00f8, B:14:0x010c, B:16:0x0112, B:12:0x0102, B:21:0x0127, B:22:0x013b, B:24:0x0141, B:26:0x0147, B:28:0x014d, B:30:0x0153, B:32:0x0159, B:34:0x015f, B:36:0x0165, B:38:0x016b, B:40:0x0171, B:42:0x0177, B:44:0x017d, B:46:0x0183, B:48:0x018b, B:50:0x0195, B:52:0x019f, B:54:0x01a9, B:56:0x01b3, B:58:0x01bd, B:60:0x01c7, B:62:0x01d1, B:64:0x01db, B:66:0x01e5, B:68:0x01ef, B:70:0x01f9, B:72:0x0203, B:74:0x020d, B:76:0x0217, B:78:0x0221, B:80:0x022b, B:102:0x0292, B:104:0x02ab, B:106:0x02b5, B:110:0x02c5, B:114:0x0311, B:116:0x033f, B:119:0x034e, B:121:0x0376, B:124:0x0383, B:126:0x0389, B:129:0x039a, B:133:0x03b0, B:137:0x03ca, B:139:0x03e6, B:142:0x03f7, B:146:0x0402, B:148:0x0418, B:150:0x0422, B:155:0x0430, B:158:0x0447, B:157:0x043d, B:153:0x042a, B:149:0x041c, B:141:0x03ee, B:136:0x03c4, B:132:0x03a6, B:128:0x0391, B:123:0x037c, B:118:0x0347, B:113:0x030b, B:109:0x02bf, B:105:0x02af, B:159:0x0476), top: B:174:0x006c }] */
    /* JADX WARN: Code duplicated, block: B:144:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:145:0x0401  */
    /* JADX WARN: Code duplicated, block: B:148:0x0418 A[Catch: all -> 0x011d, TryCatch #2 {all -> 0x011d, blocks: (B:6:0x006c, B:7:0x00f2, B:9:0x00f8, B:14:0x010c, B:16:0x0112, B:12:0x0102, B:21:0x0127, B:22:0x013b, B:24:0x0141, B:26:0x0147, B:28:0x014d, B:30:0x0153, B:32:0x0159, B:34:0x015f, B:36:0x0165, B:38:0x016b, B:40:0x0171, B:42:0x0177, B:44:0x017d, B:46:0x0183, B:48:0x018b, B:50:0x0195, B:52:0x019f, B:54:0x01a9, B:56:0x01b3, B:58:0x01bd, B:60:0x01c7, B:62:0x01d1, B:64:0x01db, B:66:0x01e5, B:68:0x01ef, B:70:0x01f9, B:72:0x0203, B:74:0x020d, B:76:0x0217, B:78:0x0221, B:80:0x022b, B:102:0x0292, B:104:0x02ab, B:106:0x02b5, B:110:0x02c5, B:114:0x0311, B:116:0x033f, B:119:0x034e, B:121:0x0376, B:124:0x0383, B:126:0x0389, B:129:0x039a, B:133:0x03b0, B:137:0x03ca, B:139:0x03e6, B:142:0x03f7, B:146:0x0402, B:148:0x0418, B:150:0x0422, B:155:0x0430, B:158:0x0447, B:157:0x043d, B:153:0x042a, B:149:0x041c, B:141:0x03ee, B:136:0x03c4, B:132:0x03a6, B:128:0x0391, B:123:0x037c, B:118:0x0347, B:113:0x030b, B:109:0x02bf, B:105:0x02af, B:159:0x0476), top: B:174:0x006c }] */
    /* JADX WARN: Code duplicated, block: B:149:0x041c A[Catch: all -> 0x011d, TryCatch #2 {all -> 0x011d, blocks: (B:6:0x006c, B:7:0x00f2, B:9:0x00f8, B:14:0x010c, B:16:0x0112, B:12:0x0102, B:21:0x0127, B:22:0x013b, B:24:0x0141, B:26:0x0147, B:28:0x014d, B:30:0x0153, B:32:0x0159, B:34:0x015f, B:36:0x0165, B:38:0x016b, B:40:0x0171, B:42:0x0177, B:44:0x017d, B:46:0x0183, B:48:0x018b, B:50:0x0195, B:52:0x019f, B:54:0x01a9, B:56:0x01b3, B:58:0x01bd, B:60:0x01c7, B:62:0x01d1, B:64:0x01db, B:66:0x01e5, B:68:0x01ef, B:70:0x01f9, B:72:0x0203, B:74:0x020d, B:76:0x0217, B:78:0x0221, B:80:0x022b, B:102:0x0292, B:104:0x02ab, B:106:0x02b5, B:110:0x02c5, B:114:0x0311, B:116:0x033f, B:119:0x034e, B:121:0x0376, B:124:0x0383, B:126:0x0389, B:129:0x039a, B:133:0x03b0, B:137:0x03ca, B:139:0x03e6, B:142:0x03f7, B:146:0x0402, B:148:0x0418, B:150:0x0422, B:155:0x0430, B:158:0x0447, B:157:0x043d, B:153:0x042a, B:149:0x041c, B:141:0x03ee, B:136:0x03c4, B:132:0x03a6, B:128:0x0391, B:123:0x037c, B:118:0x0347, B:113:0x030b, B:109:0x02bf, B:105:0x02af, B:159:0x0476), top: B:174:0x006c }] */
    /* JADX WARN: Code duplicated, block: B:152:0x0428  */
    /* JADX WARN: Code duplicated, block: B:153:0x042a A[Catch: all -> 0x011d, TryCatch #2 {all -> 0x011d, blocks: (B:6:0x006c, B:7:0x00f2, B:9:0x00f8, B:14:0x010c, B:16:0x0112, B:12:0x0102, B:21:0x0127, B:22:0x013b, B:24:0x0141, B:26:0x0147, B:28:0x014d, B:30:0x0153, B:32:0x0159, B:34:0x015f, B:36:0x0165, B:38:0x016b, B:40:0x0171, B:42:0x0177, B:44:0x017d, B:46:0x0183, B:48:0x018b, B:50:0x0195, B:52:0x019f, B:54:0x01a9, B:56:0x01b3, B:58:0x01bd, B:60:0x01c7, B:62:0x01d1, B:64:0x01db, B:66:0x01e5, B:68:0x01ef, B:70:0x01f9, B:72:0x0203, B:74:0x020d, B:76:0x0217, B:78:0x0221, B:80:0x022b, B:102:0x0292, B:104:0x02ab, B:106:0x02b5, B:110:0x02c5, B:114:0x0311, B:116:0x033f, B:119:0x034e, B:121:0x0376, B:124:0x0383, B:126:0x0389, B:129:0x039a, B:133:0x03b0, B:137:0x03ca, B:139:0x03e6, B:142:0x03f7, B:146:0x0402, B:148:0x0418, B:150:0x0422, B:155:0x0430, B:158:0x0447, B:157:0x043d, B:153:0x042a, B:149:0x041c, B:141:0x03ee, B:136:0x03c4, B:132:0x03a6, B:128:0x0391, B:123:0x037c, B:118:0x0347, B:113:0x030b, B:109:0x02bf, B:105:0x02af, B:159:0x0476), top: B:174:0x006c }] */
    /* JADX WARN: Code duplicated, block: B:155:0x0430 A[Catch: all -> 0x011d, TryCatch #2 {all -> 0x011d, blocks: (B:6:0x006c, B:7:0x00f2, B:9:0x00f8, B:14:0x010c, B:16:0x0112, B:12:0x0102, B:21:0x0127, B:22:0x013b, B:24:0x0141, B:26:0x0147, B:28:0x014d, B:30:0x0153, B:32:0x0159, B:34:0x015f, B:36:0x0165, B:38:0x016b, B:40:0x0171, B:42:0x0177, B:44:0x017d, B:46:0x0183, B:48:0x018b, B:50:0x0195, B:52:0x019f, B:54:0x01a9, B:56:0x01b3, B:58:0x01bd, B:60:0x01c7, B:62:0x01d1, B:64:0x01db, B:66:0x01e5, B:68:0x01ef, B:70:0x01f9, B:72:0x0203, B:74:0x020d, B:76:0x0217, B:78:0x0221, B:80:0x022b, B:102:0x0292, B:104:0x02ab, B:106:0x02b5, B:110:0x02c5, B:114:0x0311, B:116:0x033f, B:119:0x034e, B:121:0x0376, B:124:0x0383, B:126:0x0389, B:129:0x039a, B:133:0x03b0, B:137:0x03ca, B:139:0x03e6, B:142:0x03f7, B:146:0x0402, B:148:0x0418, B:150:0x0422, B:155:0x0430, B:158:0x0447, B:157:0x043d, B:153:0x042a, B:149:0x041c, B:141:0x03ee, B:136:0x03c4, B:132:0x03a6, B:128:0x0391, B:123:0x037c, B:118:0x0347, B:113:0x030b, B:109:0x02bf, B:105:0x02af, B:159:0x0476), top: B:174:0x006c }] */
    /* JADX WARN: Code duplicated, block: B:157:0x043d A[Catch: all -> 0x011d, TryCatch #2 {all -> 0x011d, blocks: (B:6:0x006c, B:7:0x00f2, B:9:0x00f8, B:14:0x010c, B:16:0x0112, B:12:0x0102, B:21:0x0127, B:22:0x013b, B:24:0x0141, B:26:0x0147, B:28:0x014d, B:30:0x0153, B:32:0x0159, B:34:0x015f, B:36:0x0165, B:38:0x016b, B:40:0x0171, B:42:0x0177, B:44:0x017d, B:46:0x0183, B:48:0x018b, B:50:0x0195, B:52:0x019f, B:54:0x01a9, B:56:0x01b3, B:58:0x01bd, B:60:0x01c7, B:62:0x01d1, B:64:0x01db, B:66:0x01e5, B:68:0x01ef, B:70:0x01f9, B:72:0x0203, B:74:0x020d, B:76:0x0217, B:78:0x0221, B:80:0x022b, B:102:0x0292, B:104:0x02ab, B:106:0x02b5, B:110:0x02c5, B:114:0x0311, B:116:0x033f, B:119:0x034e, B:121:0x0376, B:124:0x0383, B:126:0x0389, B:129:0x039a, B:133:0x03b0, B:137:0x03ca, B:139:0x03e6, B:142:0x03f7, B:146:0x0402, B:148:0x0418, B:150:0x0422, B:155:0x0430, B:158:0x0447, B:157:0x043d, B:153:0x042a, B:149:0x041c, B:141:0x03ee, B:136:0x03c4, B:132:0x03a6, B:128:0x0391, B:123:0x037c, B:118:0x0347, B:113:0x030b, B:109:0x02bf, B:105:0x02af, B:159:0x0476), top: B:174:0x006c }] */
    /* JADX WARN: Not found block with instruction: 0x02d9: MOVE (r8v2 ?? I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) A[DONT_GENERATE, REMOVE] */
    @Override // com.urbanairship.automation.storage.AutomationDao
    public List<FullSchedule> getSchedules() {
        RoomSQLiteQuery roomSQLiteQuery;
        int i;
        ArrayList arrayList;
        int i2;
        ArrayMap arrayMap;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        ScheduleEntity scheduleEntity;
        int i14;
        int i15;
        String string;
        ArrayMap arrayMap2;
        ArrayList arrayList2;
        String string2;
        String string3;
        int i16;
        int i17;
        int i18;
        String string4;
        String string5;
        int i19;
        boolean z;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM schedules", 0);
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, true, null);
            try {
                int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "scheduleId");
                int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "group");
                int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "metadata");
                int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "limit");
                int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "priority");
                int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "triggeredTime");
                int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "scheduleStart");
                int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "scheduleEnd");
                int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "editGracePeriod");
                int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "interval");
                int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "scheduleType");
                int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "data");
                roomSQLiteQuery = roomSQLiteQueryAcquire;
                try {
                    int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "count");
                    int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "executionState");
                    int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "executionStateChangeDate");
                    int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "triggerContext");
                    int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "appState");
                    int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "screens");
                    int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "seconds");
                    int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "regionId");
                    int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "audience");
                    int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "campaigns");
                    int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "reportingContext");
                    int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "frequencyConstraintIds");
                    int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "messageType");
                    int columnIndexOrThrow27 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "bypassHoldoutGroups");
                    int columnIndexOrThrow28 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "newUserEvaluationDate");
                    int columnIndexOrThrow29 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "productId");
                    ArrayMap arrayMap3 = new ArrayMap();
                    while (cursorQuery.moveToNext()) {
                        String string6 = cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2);
                        if (string6 != null && !arrayMap3.containsKey(string6)) {
                            arrayMap3.put(string6, new ArrayList());
                        }
                        columnIndexOrThrow12 = columnIndexOrThrow12;
                        columnIndexOrThrow13 = columnIndexOrThrow13;
                    }
                    int i20 = columnIndexOrThrow12;
                    int i21 = columnIndexOrThrow13;
                    cursorQuery.moveToPosition(-1);
                    __fetchRelationshiptriggersAscomUrbanairshipAutomationStorageTriggerEntity(arrayMap3);
                    ArrayList arrayList3 = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        if (cursorQuery.isNull(columnIndexOrThrow) && cursorQuery.isNull(columnIndexOrThrow2) && cursorQuery.isNull(columnIndexOrThrow3) && cursorQuery.isNull(columnIndexOrThrow4) && cursorQuery.isNull(columnIndexOrThrow5) && cursorQuery.isNull(columnIndexOrThrow6) && cursorQuery.isNull(columnIndexOrThrow7) && cursorQuery.isNull(columnIndexOrThrow8) && cursorQuery.isNull(columnIndexOrThrow9) && cursorQuery.isNull(columnIndexOrThrow10) && cursorQuery.isNull(columnIndexOrThrow11)) {
                            i = i20;
                            if (cursorQuery.isNull(i)) {
                                arrayList = arrayList3;
                                i2 = i21;
                                if (cursorQuery.isNull(i2)) {
                                    arrayMap = arrayMap3;
                                    int i22 = columnIndexOrThrow14;
                                    if (cursorQuery.isNull(i22)) {
                                        columnIndexOrThrow14 = i22;
                                        int i23 = columnIndexOrThrow15;
                                        if (cursorQuery.isNull(i23)) {
                                            columnIndexOrThrow15 = i23;
                                            int i24 = columnIndexOrThrow16;
                                            if (cursorQuery.isNull(i24)) {
                                                columnIndexOrThrow16 = i24;
                                                int i25 = columnIndexOrThrow17;
                                                if (cursorQuery.isNull(i25)) {
                                                    columnIndexOrThrow17 = i25;
                                                    int i26 = columnIndexOrThrow18;
                                                    if (cursorQuery.isNull(i26)) {
                                                        columnIndexOrThrow18 = i26;
                                                        int i27 = columnIndexOrThrow19;
                                                        if (cursorQuery.isNull(i27)) {
                                                            columnIndexOrThrow19 = i27;
                                                            int i28 = columnIndexOrThrow20;
                                                            if (cursorQuery.isNull(i28)) {
                                                                columnIndexOrThrow20 = i28;
                                                                int i29 = columnIndexOrThrow21;
                                                                if (cursorQuery.isNull(i29)) {
                                                                    columnIndexOrThrow21 = i29;
                                                                    int i30 = columnIndexOrThrow22;
                                                                    if (cursorQuery.isNull(i30)) {
                                                                        columnIndexOrThrow22 = i30;
                                                                        int i31 = columnIndexOrThrow23;
                                                                        if (cursorQuery.isNull(i31)) {
                                                                            columnIndexOrThrow23 = i31;
                                                                            int i32 = columnIndexOrThrow24;
                                                                            if (cursorQuery.isNull(i32)) {
                                                                                columnIndexOrThrow24 = i32;
                                                                                int i33 = columnIndexOrThrow25;
                                                                                if (cursorQuery.isNull(i33)) {
                                                                                    columnIndexOrThrow25 = i33;
                                                                                    int i34 = columnIndexOrThrow26;
                                                                                    if (cursorQuery.isNull(i34)) {
                                                                                        columnIndexOrThrow26 = i34;
                                                                                        int i35 = columnIndexOrThrow27;
                                                                                        if (cursorQuery.isNull(i35)) {
                                                                                            columnIndexOrThrow27 = i35;
                                                                                            int i36 = columnIndexOrThrow28;
                                                                                            if (cursorQuery.isNull(i36)) {
                                                                                                columnIndexOrThrow28 = i36;
                                                                                                int i37 = columnIndexOrThrow29;
                                                                                                if (cursorQuery.isNull(i37)) {
                                                                                                    columnIndexOrThrow = columnIndexOrThrow;
                                                                                                    i15 = columnIndexOrThrow28;
                                                                                                    i12 = i2;
                                                                                                    i3 = columnIndexOrThrow22;
                                                                                                    columnIndexOrThrow11 = columnIndexOrThrow11;
                                                                                                    i13 = i37;
                                                                                                    i14 = columnIndexOrThrow26;
                                                                                                    scheduleEntity = null;
                                                                                                    i4 = columnIndexOrThrow21;
                                                                                                    i5 = columnIndexOrThrow20;
                                                                                                    i6 = columnIndexOrThrow18;
                                                                                                    i7 = columnIndexOrThrow17;
                                                                                                    i8 = columnIndexOrThrow16;
                                                                                                    i9 = columnIndexOrThrow4;
                                                                                                    i11 = columnIndexOrThrow15;
                                                                                                    i10 = i;
                                                                                                } else {
                                                                                                    columnIndexOrThrow29 = i37;
                                                                                                }
                                                                                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                                                                                    string = null;
                                                                                                } else {
                                                                                                    string = cursorQuery.getString(columnIndexOrThrow2);
                                                                                                }
                                                                                                if (string != null) {
                                                                                                    arrayMap2 = arrayMap;
                                                                                                    arrayList2 = (ArrayList) arrayMap2.get(string);
                                                                                                } else {
                                                                                                    arrayMap2 = arrayMap;
                                                                                                    arrayList2 = new ArrayList();
                                                                                                }
                                                                                                ArrayMap arrayMap4 = arrayMap2;
                                                                                                FullSchedule fullSchedule = new FullSchedule(scheduleEntity, arrayList2);
                                                                                                ArrayList arrayList4 = arrayList;
                                                                                                arrayList4.add(fullSchedule);
                                                                                                i20 = i10;
                                                                                                columnIndexOrThrow = columnIndexOrThrow;
                                                                                                columnIndexOrThrow15 = i11;
                                                                                                columnIndexOrThrow4 = i9;
                                                                                                columnIndexOrThrow16 = i8;
                                                                                                columnIndexOrThrow17 = i7;
                                                                                                columnIndexOrThrow18 = i6;
                                                                                                columnIndexOrThrow20 = i5;
                                                                                                columnIndexOrThrow21 = i4;
                                                                                                columnIndexOrThrow26 = i14;
                                                                                                columnIndexOrThrow11 = columnIndexOrThrow11;
                                                                                                columnIndexOrThrow22 = i3;
                                                                                                columnIndexOrThrow28 = i15;
                                                                                                columnIndexOrThrow29 = i13;
                                                                                                arrayList3 = arrayList4;
                                                                                                arrayMap3 = arrayMap4;
                                                                                                i21 = i12;
                                                                                                columnIndexOrThrow3 = columnIndexOrThrow3;
                                                                                            } else {
                                                                                                columnIndexOrThrow28 = i36;
                                                                                            }
                                                                                        } else {
                                                                                            columnIndexOrThrow27 = i35;
                                                                                        }
                                                                                    } else {
                                                                                        columnIndexOrThrow26 = i34;
                                                                                    }
                                                                                } else {
                                                                                    columnIndexOrThrow25 = i33;
                                                                                }
                                                                            } else {
                                                                                columnIndexOrThrow24 = i32;
                                                                            }
                                                                        } else {
                                                                            columnIndexOrThrow23 = i31;
                                                                        }
                                                                    } else {
                                                                        columnIndexOrThrow22 = i30;
                                                                    }
                                                                } else {
                                                                    columnIndexOrThrow21 = i29;
                                                                }
                                                            } else {
                                                                columnIndexOrThrow20 = i28;
                                                            }
                                                        } else {
                                                            columnIndexOrThrow19 = i27;
                                                        }
                                                    } else {
                                                        columnIndexOrThrow18 = i26;
                                                    }
                                                } else {
                                                    columnIndexOrThrow17 = i25;
                                                }
                                            } else {
                                                columnIndexOrThrow16 = i24;
                                            }
                                        } else {
                                            columnIndexOrThrow15 = i23;
                                        }
                                    } else {
                                        columnIndexOrThrow14 = i22;
                                    }
                                }
                                scheduleEntity = new ScheduleEntity();
                                int i38 = i2;
                                scheduleEntity.id = cursorQuery.getInt(columnIndexOrThrow);
                                scheduleEntity.scheduleId = cursorQuery.getString(columnIndexOrThrow2);
                                if (cursorQuery.isNull(columnIndexOrThrow3)) {
                                    scheduleEntity.group = null;
                                } else {
                                    scheduleEntity.group = cursorQuery.getString(columnIndexOrThrow3);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow4)) {
                                    string2 = null;
                                } else {
                                    string2 = cursorQuery.getString(columnIndexOrThrow4);
                                }
                                scheduleEntity.metadata = this.__jsonTypeConverters.jsonMapFromString(string2);
                                scheduleEntity.limit = cursorQuery.getInt(columnIndexOrThrow5);
                                scheduleEntity.priority = cursorQuery.getInt(columnIndexOrThrow6);
                                int i39 = columnIndexOrThrow4;
                                scheduleEntity.triggeredTime = cursorQuery.getLong(columnIndexOrThrow7);
                                scheduleEntity.scheduleStart = cursorQuery.getLong(columnIndexOrThrow8);
                                scheduleEntity.scheduleEnd = cursorQuery.getLong(columnIndexOrThrow9);
                                scheduleEntity.editGracePeriod = cursorQuery.getLong(columnIndexOrThrow10);
                                scheduleEntity.interval = cursorQuery.getLong(columnIndexOrThrow11);
                                scheduleEntity.scheduleType = cursorQuery.getString(i);
                                i12 = i38;
                                if (cursorQuery.isNull(i12)) {
                                    string3 = null;
                                } else {
                                    string3 = cursorQuery.getString(i12);
                                }
                                scheduleEntity.data = this.__jsonTypeConverters.jsonValueFromString(string3);
                                int i40 = columnIndexOrThrow14;
                                scheduleEntity.count = cursorQuery.getInt(i40);
                                columnIndexOrThrow14 = i40;
                                i11 = columnIndexOrThrow15;
                                scheduleEntity.executionState = cursorQuery.getInt(i11);
                                i10 = i;
                                int i41 = columnIndexOrThrow16;
                                i9 = i39;
                                scheduleEntity.executionStateChangeDate = cursorQuery.getLong(i41);
                                i16 = columnIndexOrThrow17;
                                if (cursorQuery.isNull(i16)) {
                                    scheduleEntity.triggerContext = null;
                                } else {
                                    scheduleEntity.triggerContext = cursorQuery.getString(i16);
                                }
                                i8 = i41;
                                int i42 = columnIndexOrThrow18;
                                scheduleEntity.appState = cursorQuery.getInt(i42);
                                int i43 = columnIndexOrThrow19;
                                columnIndexOrThrow19 = i43;
                                scheduleEntity.screens = Converters.stringArrayFromString(cursorQuery.getString(i43));
                                i7 = i16;
                                i5 = columnIndexOrThrow20;
                                i6 = i42;
                                scheduleEntity.seconds = cursorQuery.getLong(i5);
                                i17 = columnIndexOrThrow21;
                                if (cursorQuery.isNull(i17)) {
                                    scheduleEntity.regionId = null;
                                } else {
                                    scheduleEntity.regionId = cursorQuery.getString(i17);
                                }
                                i18 = columnIndexOrThrow22;
                                if (cursorQuery.isNull(i18)) {
                                    scheduleEntity.audience = null;
                                } else {
                                    scheduleEntity.audience = cursorQuery.getString(i18);
                                }
                                columnIndexOrThrow23 = columnIndexOrThrow23;
                                if (cursorQuery.isNull(columnIndexOrThrow23)) {
                                    string4 = null;
                                } else {
                                    string4 = cursorQuery.getString(columnIndexOrThrow23);
                                }
                                scheduleEntity.campaigns = this.__jsonTypeConverters.jsonValueFromString(string4);
                                columnIndexOrThrow24 = columnIndexOrThrow24;
                                if (cursorQuery.isNull(columnIndexOrThrow24)) {
                                    string5 = null;
                                } else {
                                    string5 = cursorQuery.getString(columnIndexOrThrow24);
                                }
                                scheduleEntity.reportingContext = this.__jsonTypeConverters.jsonValueFromString(string5);
                                columnIndexOrThrow25 = columnIndexOrThrow25;
                                scheduleEntity.frequencyConstraintIds = Converters.stringArrayFromString(cursorQuery.getString(columnIndexOrThrow25));
                                i14 = columnIndexOrThrow26;
                                if (cursorQuery.isNull(i14)) {
                                    scheduleEntity.messageType = null;
                                } else {
                                    scheduleEntity.messageType = cursorQuery.getString(i14);
                                }
                                i19 = columnIndexOrThrow27;
                                columnIndexOrThrow27 = i19;
                                if (cursorQuery.getInt(i19) != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                scheduleEntity.bypassHoldoutGroups = z;
                                i4 = i17;
                                i15 = columnIndexOrThrow28;
                                i3 = i18;
                                scheduleEntity.newUserEvaluationDate = cursorQuery.getLong(i15);
                                i13 = columnIndexOrThrow29;
                                if (cursorQuery.isNull(i13)) {
                                    scheduleEntity.productId = null;
                                } else {
                                    scheduleEntity.productId = cursorQuery.getString(i13);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                    string = null;
                                } else {
                                    string = cursorQuery.getString(columnIndexOrThrow2);
                                }
                                if (string != null) {
                                    arrayMap2 = arrayMap;
                                    arrayList2 = (ArrayList) arrayMap2.get(string);
                                } else {
                                    arrayMap2 = arrayMap;
                                    arrayList2 = new ArrayList();
                                }
                                ArrayMap arrayMap5 = arrayMap2;
                                FullSchedule fullSchedule2 = new FullSchedule(scheduleEntity, arrayList2);
                                ArrayList arrayList5 = arrayList;
                                arrayList5.add(fullSchedule2);
                                i20 = i10;
                                columnIndexOrThrow = columnIndexOrThrow;
                                columnIndexOrThrow15 = i11;
                                columnIndexOrThrow4 = i9;
                                columnIndexOrThrow16 = i8;
                                columnIndexOrThrow17 = i7;
                                columnIndexOrThrow18 = i6;
                                columnIndexOrThrow20 = i5;
                                columnIndexOrThrow21 = i4;
                                columnIndexOrThrow26 = i14;
                                columnIndexOrThrow11 = columnIndexOrThrow11;
                                columnIndexOrThrow22 = i3;
                                columnIndexOrThrow28 = i15;
                                columnIndexOrThrow29 = i13;
                                arrayList3 = arrayList5;
                                arrayMap3 = arrayMap5;
                                i21 = i12;
                                columnIndexOrThrow3 = columnIndexOrThrow3;
                            }
                            arrayMap = arrayMap3;
                            scheduleEntity = new ScheduleEntity();
                            int i310 = i2;
                            scheduleEntity.id = cursorQuery.getInt(columnIndexOrThrow);
                            scheduleEntity.scheduleId = cursorQuery.getString(columnIndexOrThrow2);
                            if (cursorQuery.isNull(columnIndexOrThrow3)) {
                                scheduleEntity.group = null;
                            } else {
                                scheduleEntity.group = cursorQuery.getString(columnIndexOrThrow3);
                            }
                            if (cursorQuery.isNull(columnIndexOrThrow4)) {
                                string2 = null;
                            } else {
                                string2 = cursorQuery.getString(columnIndexOrThrow4);
                            }
                            scheduleEntity.metadata = this.__jsonTypeConverters.jsonMapFromString(string2);
                            scheduleEntity.limit = cursorQuery.getInt(columnIndexOrThrow5);
                            scheduleEntity.priority = cursorQuery.getInt(columnIndexOrThrow6);
                            int i311 = columnIndexOrThrow4;
                            scheduleEntity.triggeredTime = cursorQuery.getLong(columnIndexOrThrow7);
                            scheduleEntity.scheduleStart = cursorQuery.getLong(columnIndexOrThrow8);
                            scheduleEntity.scheduleEnd = cursorQuery.getLong(columnIndexOrThrow9);
                            scheduleEntity.editGracePeriod = cursorQuery.getLong(columnIndexOrThrow10);
                            scheduleEntity.interval = cursorQuery.getLong(columnIndexOrThrow11);
                            scheduleEntity.scheduleType = cursorQuery.getString(i);
                            i12 = i310;
                            if (cursorQuery.isNull(i12)) {
                                string3 = null;
                            } else {
                                string3 = cursorQuery.getString(i12);
                            }
                            scheduleEntity.data = this.__jsonTypeConverters.jsonValueFromString(string3);
                            int i44 = columnIndexOrThrow14;
                            scheduleEntity.count = cursorQuery.getInt(i44);
                            columnIndexOrThrow14 = i44;
                            i11 = columnIndexOrThrow15;
                            scheduleEntity.executionState = cursorQuery.getInt(i11);
                            i10 = i;
                            int i45 = columnIndexOrThrow16;
                            i9 = i311;
                            scheduleEntity.executionStateChangeDate = cursorQuery.getLong(i45);
                            i16 = columnIndexOrThrow17;
                            if (cursorQuery.isNull(i16)) {
                                scheduleEntity.triggerContext = null;
                            } else {
                                scheduleEntity.triggerContext = cursorQuery.getString(i16);
                            }
                            i8 = i45;
                            int i46 = columnIndexOrThrow18;
                            scheduleEntity.appState = cursorQuery.getInt(i46);
                            int i47 = columnIndexOrThrow19;
                            columnIndexOrThrow19 = i47;
                            scheduleEntity.screens = Converters.stringArrayFromString(cursorQuery.getString(i47));
                            i7 = i16;
                            i5 = columnIndexOrThrow20;
                            i6 = i46;
                            scheduleEntity.seconds = cursorQuery.getLong(i5);
                            i17 = columnIndexOrThrow21;
                            if (cursorQuery.isNull(i17)) {
                                scheduleEntity.regionId = null;
                            } else {
                                scheduleEntity.regionId = cursorQuery.getString(i17);
                            }
                            i18 = columnIndexOrThrow22;
                            if (cursorQuery.isNull(i18)) {
                                scheduleEntity.audience = null;
                            } else {
                                scheduleEntity.audience = cursorQuery.getString(i18);
                            }
                            columnIndexOrThrow23 = columnIndexOrThrow23;
                            if (cursorQuery.isNull(columnIndexOrThrow23)) {
                                string4 = null;
                            } else {
                                string4 = cursorQuery.getString(columnIndexOrThrow23);
                            }
                            scheduleEntity.campaigns = this.__jsonTypeConverters.jsonValueFromString(string4);
                            columnIndexOrThrow24 = columnIndexOrThrow24;
                            if (cursorQuery.isNull(columnIndexOrThrow24)) {
                                string5 = null;
                            } else {
                                string5 = cursorQuery.getString(columnIndexOrThrow24);
                            }
                            scheduleEntity.reportingContext = this.__jsonTypeConverters.jsonValueFromString(string5);
                            columnIndexOrThrow25 = columnIndexOrThrow25;
                            scheduleEntity.frequencyConstraintIds = Converters.stringArrayFromString(cursorQuery.getString(columnIndexOrThrow25));
                            i14 = columnIndexOrThrow26;
                            if (cursorQuery.isNull(i14)) {
                                scheduleEntity.messageType = null;
                            } else {
                                scheduleEntity.messageType = cursorQuery.getString(i14);
                            }
                            i19 = columnIndexOrThrow27;
                            columnIndexOrThrow27 = i19;
                            if (cursorQuery.getInt(i19) != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            scheduleEntity.bypassHoldoutGroups = z;
                            i4 = i17;
                            i15 = columnIndexOrThrow28;
                            i3 = i18;
                            scheduleEntity.newUserEvaluationDate = cursorQuery.getLong(i15);
                            i13 = columnIndexOrThrow29;
                            if (cursorQuery.isNull(i13)) {
                                scheduleEntity.productId = null;
                            } else {
                                scheduleEntity.productId = cursorQuery.getString(i13);
                            }
                            if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                string = null;
                            } else {
                                string = cursorQuery.getString(columnIndexOrThrow2);
                            }
                            if (string != null) {
                                arrayMap2 = arrayMap;
                                arrayList2 = (ArrayList) arrayMap2.get(string);
                            } else {
                                arrayMap2 = arrayMap;
                                arrayList2 = new ArrayList();
                            }
                            ArrayMap arrayMap6 = arrayMap2;
                            FullSchedule fullSchedule3 = new FullSchedule(scheduleEntity, arrayList2);
                            ArrayList arrayList6 = arrayList;
                            arrayList6.add(fullSchedule3);
                            i20 = i10;
                            columnIndexOrThrow = columnIndexOrThrow;
                            columnIndexOrThrow15 = i11;
                            columnIndexOrThrow4 = i9;
                            columnIndexOrThrow16 = i8;
                            columnIndexOrThrow17 = i7;
                            columnIndexOrThrow18 = i6;
                            columnIndexOrThrow20 = i5;
                            columnIndexOrThrow21 = i4;
                            columnIndexOrThrow26 = i14;
                            columnIndexOrThrow11 = columnIndexOrThrow11;
                            columnIndexOrThrow22 = i3;
                            columnIndexOrThrow28 = i15;
                            columnIndexOrThrow29 = i13;
                            arrayList3 = arrayList6;
                            arrayMap3 = arrayMap6;
                            i21 = i12;
                            columnIndexOrThrow3 = columnIndexOrThrow3;
                        } else {
                            i = i20;
                        }
                        arrayList = arrayList3;
                        i2 = i21;
                        arrayMap = arrayMap3;
                        scheduleEntity = new ScheduleEntity();
                        int i312 = i2;
                        scheduleEntity.id = cursorQuery.getInt(columnIndexOrThrow);
                        scheduleEntity.scheduleId = cursorQuery.getString(columnIndexOrThrow2);
                        if (cursorQuery.isNull(columnIndexOrThrow3)) {
                            scheduleEntity.group = null;
                        } else {
                            scheduleEntity.group = cursorQuery.getString(columnIndexOrThrow3);
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow4)) {
                            string2 = null;
                        } else {
                            string2 = cursorQuery.getString(columnIndexOrThrow4);
                        }
                        scheduleEntity.metadata = this.__jsonTypeConverters.jsonMapFromString(string2);
                        scheduleEntity.limit = cursorQuery.getInt(columnIndexOrThrow5);
                        scheduleEntity.priority = cursorQuery.getInt(columnIndexOrThrow6);
                        int i313 = columnIndexOrThrow4;
                        scheduleEntity.triggeredTime = cursorQuery.getLong(columnIndexOrThrow7);
                        scheduleEntity.scheduleStart = cursorQuery.getLong(columnIndexOrThrow8);
                        scheduleEntity.scheduleEnd = cursorQuery.getLong(columnIndexOrThrow9);
                        scheduleEntity.editGracePeriod = cursorQuery.getLong(columnIndexOrThrow10);
                        scheduleEntity.interval = cursorQuery.getLong(columnIndexOrThrow11);
                        scheduleEntity.scheduleType = cursorQuery.getString(i);
                        i12 = i312;
                        if (cursorQuery.isNull(i12)) {
                            string3 = null;
                        } else {
                            string3 = cursorQuery.getString(i12);
                        }
                        scheduleEntity.data = this.__jsonTypeConverters.jsonValueFromString(string3);
                        int i48 = columnIndexOrThrow14;
                        scheduleEntity.count = cursorQuery.getInt(i48);
                        columnIndexOrThrow14 = i48;
                        i11 = columnIndexOrThrow15;
                        scheduleEntity.executionState = cursorQuery.getInt(i11);
                        i10 = i;
                        int i49 = columnIndexOrThrow16;
                        i9 = i313;
                        scheduleEntity.executionStateChangeDate = cursorQuery.getLong(i49);
                        i16 = columnIndexOrThrow17;
                        if (cursorQuery.isNull(i16)) {
                            scheduleEntity.triggerContext = null;
                        } else {
                            scheduleEntity.triggerContext = cursorQuery.getString(i16);
                        }
                        i8 = i49;
                        int i410 = columnIndexOrThrow18;
                        scheduleEntity.appState = cursorQuery.getInt(i410);
                        int i411 = columnIndexOrThrow19;
                        columnIndexOrThrow19 = i411;
                        scheduleEntity.screens = Converters.stringArrayFromString(cursorQuery.getString(i411));
                        i7 = i16;
                        i5 = columnIndexOrThrow20;
                        i6 = i410;
                        scheduleEntity.seconds = cursorQuery.getLong(i5);
                        i17 = columnIndexOrThrow21;
                        if (cursorQuery.isNull(i17)) {
                            scheduleEntity.regionId = null;
                        } else {
                            scheduleEntity.regionId = cursorQuery.getString(i17);
                        }
                        i18 = columnIndexOrThrow22;
                        if (cursorQuery.isNull(i18)) {
                            scheduleEntity.audience = null;
                        } else {
                            scheduleEntity.audience = cursorQuery.getString(i18);
                        }
                        columnIndexOrThrow23 = columnIndexOrThrow23;
                        if (cursorQuery.isNull(columnIndexOrThrow23)) {
                            string4 = null;
                        } else {
                            string4 = cursorQuery.getString(columnIndexOrThrow23);
                        }
                        scheduleEntity.campaigns = this.__jsonTypeConverters.jsonValueFromString(string4);
                        columnIndexOrThrow24 = columnIndexOrThrow24;
                        if (cursorQuery.isNull(columnIndexOrThrow24)) {
                            string5 = null;
                        } else {
                            string5 = cursorQuery.getString(columnIndexOrThrow24);
                        }
                        scheduleEntity.reportingContext = this.__jsonTypeConverters.jsonValueFromString(string5);
                        columnIndexOrThrow25 = columnIndexOrThrow25;
                        scheduleEntity.frequencyConstraintIds = Converters.stringArrayFromString(cursorQuery.getString(columnIndexOrThrow25));
                        i14 = columnIndexOrThrow26;
                        if (cursorQuery.isNull(i14)) {
                            scheduleEntity.messageType = null;
                        } else {
                            scheduleEntity.messageType = cursorQuery.getString(i14);
                        }
                        i19 = columnIndexOrThrow27;
                        columnIndexOrThrow27 = i19;
                        if (cursorQuery.getInt(i19) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        scheduleEntity.bypassHoldoutGroups = z;
                        i4 = i17;
                        i15 = columnIndexOrThrow28;
                        i3 = i18;
                        scheduleEntity.newUserEvaluationDate = cursorQuery.getLong(i15);
                        i13 = columnIndexOrThrow29;
                        if (cursorQuery.isNull(i13)) {
                            scheduleEntity.productId = null;
                        } else {
                            scheduleEntity.productId = cursorQuery.getString(i13);
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow2)) {
                            string = null;
                        } else {
                            string = cursorQuery.getString(columnIndexOrThrow2);
                        }
                        if (string != null) {
                            arrayMap2 = arrayMap;
                            arrayList2 = (ArrayList) arrayMap2.get(string);
                        } else {
                            arrayMap2 = arrayMap;
                            arrayList2 = new ArrayList();
                        }
                        ArrayMap arrayMap7 = arrayMap2;
                        FullSchedule fullSchedule4 = new FullSchedule(scheduleEntity, arrayList2);
                        ArrayList arrayList7 = arrayList;
                        arrayList7.add(fullSchedule4);
                        i20 = i10;
                        columnIndexOrThrow = columnIndexOrThrow;
                        columnIndexOrThrow15 = i11;
                        columnIndexOrThrow4 = i9;
                        columnIndexOrThrow16 = i8;
                        columnIndexOrThrow17 = i7;
                        columnIndexOrThrow18 = i6;
                        columnIndexOrThrow20 = i5;
                        columnIndexOrThrow21 = i4;
                        columnIndexOrThrow26 = i14;
                        columnIndexOrThrow11 = columnIndexOrThrow11;
                        columnIndexOrThrow22 = i3;
                        columnIndexOrThrow28 = i15;
                        columnIndexOrThrow29 = i13;
                        arrayList3 = arrayList7;
                        arrayMap3 = arrayMap7;
                        i21 = i12;
                        columnIndexOrThrow3 = columnIndexOrThrow3;
                    }
                    ArrayList arrayList8 = arrayList3;
                    this.__db.setTransactionSuccessful();
                    cursorQuery.close();
                    roomSQLiteQuery.release();
                    this.__db.endTransaction();
                    return arrayList8;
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
        } catch (Throwable th3) {
            this.__db.endTransaction();
            throw th3;
        }
    }

    @NonNull
    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    private void __fetchRelationshiptriggersAscomUrbanairshipAutomationStorageTriggerEntity(ArrayMap arrayMap) {
        ArrayList arrayList;
        Set setKeySet = arrayMap.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (arrayMap.size() > 999) {
            RelationUtil.recursiveFetchArrayMap(arrayMap, true, new Function1() { // from class: com.urbanairship.automation.storage.AutomationDao_Impl$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return this.f$0.lambda$__fetchRelationshiptriggersAscomUrbanairshipAutomationStorageTriggerEntity$0((ArrayMap) obj);
                }
            });
            return;
        }
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("SELECT `id`,`triggerType`,`goal`,`jsonPredicate`,`isCancellation`,`progress`,`parentScheduleId` FROM `triggers` WHERE `parentScheduleId` IN (");
        int size = setKeySet.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size);
        sbNewStringBuilder.append(")");
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), size);
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            roomSQLiteQueryAcquire.bindString(i, (String) it.next());
            i++;
        }
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndex = CursorUtil.getColumnIndex(cursorQuery, "parentScheduleId");
            if (columnIndex == -1) {
                return;
            }
            while (cursorQuery.moveToNext()) {
                String string = cursorQuery.isNull(columnIndex) ? null : cursorQuery.getString(columnIndex);
                if (string != null && (arrayList = (ArrayList) arrayMap.get(string)) != null) {
                    TriggerEntity triggerEntity = new TriggerEntity();
                    triggerEntity.id = cursorQuery.getInt(0);
                    triggerEntity.triggerType = cursorQuery.getInt(1);
                    triggerEntity.goal = cursorQuery.getDouble(2);
                    triggerEntity.jsonPredicate = this.__jsonTypeConverters.jsonPredicateFromString(cursorQuery.isNull(3) ? null : cursorQuery.getString(3));
                    triggerEntity.isCancellation = cursorQuery.getInt(4) != 0;
                    triggerEntity.progress = cursorQuery.getDouble(5);
                    triggerEntity.parentScheduleId = cursorQuery.getString(6);
                    arrayList.add(triggerEntity);
                }
            }
        } finally {
            cursorQuery.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$__fetchRelationshiptriggersAscomUrbanairshipAutomationStorageTriggerEntity$0(ArrayMap arrayMap) {
        __fetchRelationshiptriggersAscomUrbanairshipAutomationStorageTriggerEntity(arrayMap);
        return Unit.INSTANCE;
    }
}
