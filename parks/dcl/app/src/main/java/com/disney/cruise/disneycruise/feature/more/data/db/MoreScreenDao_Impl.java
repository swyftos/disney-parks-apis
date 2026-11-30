package com.disney.cruise.disneycruise.feature.more.data.db;

import android.database.Cursor;
import androidx.lifecycle.LiveData;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.go.disney.disneycruise.onboard.model.more.MoreScreenContent;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class MoreScreenDao_Impl implements MoreScreenDao {
    private final RoomDatabase __db;
    private final EntityDeletionOrUpdateAdapter<MoreScreenContent> __deletionAdapterOfMoreScreenContent;
    private final EntityInsertionAdapter<MoreScreenContent> __insertionAdapterOfMoreScreenContent;
    private final EntityInsertionAdapter<MoreScreenContent> __insertionAdapterOfMoreScreenContent_1;
    private final MoreScreenTypeConverter __moreScreenTypeConverter = new MoreScreenTypeConverter();
    private final EntityDeletionOrUpdateAdapter<MoreScreenContent> __updateAdapterOfMoreScreenContent;

    public MoreScreenDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfMoreScreenContent = new EntityInsertionAdapter<MoreScreenContent>(__db) { // from class: com.disney.cruise.disneycruise.feature.more.data.db.MoreScreenDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR ABORT INTO `MoreScreenContent` (`id`,`moreScreen`) VALUES (?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(final SupportSQLiteStatement statement, final MoreScreenContent entity) {
                statement.bindLong(1, entity.getId());
                String strFromJsonElement = MoreScreenDao_Impl.this.__moreScreenTypeConverter.fromJsonElement(entity.getMoreScreen());
                if (strFromJsonElement == null) {
                    statement.bindNull(2);
                } else {
                    statement.bindString(2, strFromJsonElement);
                }
            }
        };
        this.__insertionAdapterOfMoreScreenContent_1 = new EntityInsertionAdapter<MoreScreenContent>(__db) { // from class: com.disney.cruise.disneycruise.feature.more.data.db.MoreScreenDao_Impl.2
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `MoreScreenContent` (`id`,`moreScreen`) VALUES (?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(final SupportSQLiteStatement statement, final MoreScreenContent entity) {
                statement.bindLong(1, entity.getId());
                String strFromJsonElement = MoreScreenDao_Impl.this.__moreScreenTypeConverter.fromJsonElement(entity.getMoreScreen());
                if (strFromJsonElement == null) {
                    statement.bindNull(2);
                } else {
                    statement.bindString(2, strFromJsonElement);
                }
            }
        };
        this.__deletionAdapterOfMoreScreenContent = new EntityDeletionOrUpdateAdapter<MoreScreenContent>(__db) { // from class: com.disney.cruise.disneycruise.feature.more.data.db.MoreScreenDao_Impl.3
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "DELETE FROM `MoreScreenContent` WHERE `id` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(final SupportSQLiteStatement statement, final MoreScreenContent entity) {
                statement.bindLong(1, entity.getId());
            }
        };
        this.__updateAdapterOfMoreScreenContent = new EntityDeletionOrUpdateAdapter<MoreScreenContent>(__db) { // from class: com.disney.cruise.disneycruise.feature.more.data.db.MoreScreenDao_Impl.4
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "UPDATE OR ABORT `MoreScreenContent` SET `id` = ?,`moreScreen` = ? WHERE `id` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(final SupportSQLiteStatement statement, final MoreScreenContent entity) {
                statement.bindLong(1, entity.getId());
                String strFromJsonElement = MoreScreenDao_Impl.this.__moreScreenTypeConverter.fromJsonElement(entity.getMoreScreen());
                if (strFromJsonElement == null) {
                    statement.bindNull(2);
                } else {
                    statement.bindString(2, strFromJsonElement);
                }
                statement.bindLong(3, entity.getId());
            }
        };
    }

    @Override // com.disney.cruise.disneycruise.feature.more.data.db.MoreScreenDao
    public void insert(final MoreScreenContent moreScreen) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfMoreScreenContent_1.insert(moreScreen);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.disney.cruise.disneycruise.feature.more.data.db.MoreScreenDao
    public LiveData<MoreScreenContent> getMoreScreenContentLiveData() {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM MoreScreenContent", 0);
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"MoreScreenContent"}, false, new Callable<MoreScreenContent>() { // from class: com.disney.cruise.disneycruise.feature.more.data.db.MoreScreenDao_Impl.5
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public MoreScreenContent call() throws Exception {
                MoreScreenContent moreScreenContent = null;
                String string = null;
                Cursor cursorQuery = DBUtil.query(MoreScreenDao_Impl.this.__db, roomSQLiteQueryAcquire, false, null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "moreScreen");
                    if (cursorQuery.moveToFirst()) {
                        int i = cursorQuery.getInt(columnIndexOrThrow);
                        if (!cursorQuery.isNull(columnIndexOrThrow2)) {
                            string = cursorQuery.getString(columnIndexOrThrow2);
                        }
                        moreScreenContent = new MoreScreenContent(i, MoreScreenDao_Impl.this.__moreScreenTypeConverter.fromString(string));
                    }
                    return moreScreenContent;
                } finally {
                    cursorQuery.close();
                }
            }

            protected void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.disney.cruise.disneycruise.feature.more.data.db.MoreScreenDao
    public MoreScreenContent getMoreScreenContent() {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM MoreScreenContent", 0);
        this.__db.assertNotSuspendingTransaction();
        MoreScreenContent moreScreenContent = null;
        String string = null;
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "moreScreen");
            if (cursorQuery.moveToFirst()) {
                int i = cursorQuery.getInt(columnIndexOrThrow);
                if (!cursorQuery.isNull(columnIndexOrThrow2)) {
                    string = cursorQuery.getString(columnIndexOrThrow2);
                }
                moreScreenContent = new MoreScreenContent(i, this.__moreScreenTypeConverter.fromString(string));
            }
            return moreScreenContent;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }
}
