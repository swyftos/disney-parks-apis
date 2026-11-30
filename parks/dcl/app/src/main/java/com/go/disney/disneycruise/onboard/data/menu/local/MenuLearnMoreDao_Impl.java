package com.go.disney.disneycruise.onboard.data.menu.local;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.go.disney.disneycruise.onboard.model.DockedFooter;
import com.go.disney.disneycruise.onboard.model.LearnMore;
import com.go.disney.disneycruise.onboard.model.PageContent;
import com.go.disney.disneycruise.onboard.util.LearnMoreSectionConverter;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class MenuLearnMoreDao_Impl implements MenuLearnMoreDao {
    private final RoomDatabase __db;
    private final EntityDeletionOrUpdateAdapter<LearnMore> __deletionAdapterOfLearnMore;
    private final EntityInsertionAdapter<LearnMore> __insertionAdapterOfLearnMore;
    private final EntityInsertionAdapter<LearnMore> __insertionAdapterOfLearnMore_1;
    private final LearnMoreSectionConverter __learnMoreSectionConverter = new LearnMoreSectionConverter();
    private final EntityDeletionOrUpdateAdapter<LearnMore> __updateAdapterOfLearnMore;

    public MenuLearnMoreDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfLearnMore = new EntityInsertionAdapter<LearnMore>(__db) { // from class: com.go.disney.disneycruise.onboard.data.menu.local.MenuLearnMoreDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR ABORT INTO `LearnMore` (`id`,`dockedFooter_action`,`dockedFooter_code`,`dockedFooter_label`,`dockedFooter_type`,`pageContent_code`,`pageContent_sections`) VALUES (?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(final SupportSQLiteStatement statement, final LearnMore entity) {
                statement.bindLong(1, entity.getId());
                DockedFooter dockedFooter = entity.getDockedFooter();
                if (dockedFooter != null) {
                    if (dockedFooter.getAction() == null) {
                        statement.bindNull(2);
                    } else {
                        statement.bindString(2, dockedFooter.getAction());
                    }
                    if (dockedFooter.getCode() == null) {
                        statement.bindNull(3);
                    } else {
                        statement.bindString(3, dockedFooter.getCode());
                    }
                    if (dockedFooter.getLabel() == null) {
                        statement.bindNull(4);
                    } else {
                        statement.bindString(4, dockedFooter.getLabel());
                    }
                    if (dockedFooter.getType() == null) {
                        statement.bindNull(5);
                    } else {
                        statement.bindString(5, dockedFooter.getType());
                    }
                } else {
                    statement.bindNull(2);
                    statement.bindNull(3);
                    statement.bindNull(4);
                    statement.bindNull(5);
                }
                PageContent pageContent = entity.getPageContent();
                if (pageContent != null) {
                    if (pageContent.getCode() == null) {
                        statement.bindNull(6);
                    } else {
                        statement.bindString(6, pageContent.getCode());
                    }
                    String strFromArrayList = MenuLearnMoreDao_Impl.this.__learnMoreSectionConverter.fromArrayList(pageContent.getSections());
                    if (strFromArrayList == null) {
                        statement.bindNull(7);
                        return;
                    } else {
                        statement.bindString(7, strFromArrayList);
                        return;
                    }
                }
                statement.bindNull(6);
                statement.bindNull(7);
            }
        };
        this.__insertionAdapterOfLearnMore_1 = new EntityInsertionAdapter<LearnMore>(__db) { // from class: com.go.disney.disneycruise.onboard.data.menu.local.MenuLearnMoreDao_Impl.2
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `LearnMore` (`id`,`dockedFooter_action`,`dockedFooter_code`,`dockedFooter_label`,`dockedFooter_type`,`pageContent_code`,`pageContent_sections`) VALUES (?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(final SupportSQLiteStatement statement, final LearnMore entity) {
                statement.bindLong(1, entity.getId());
                DockedFooter dockedFooter = entity.getDockedFooter();
                if (dockedFooter != null) {
                    if (dockedFooter.getAction() == null) {
                        statement.bindNull(2);
                    } else {
                        statement.bindString(2, dockedFooter.getAction());
                    }
                    if (dockedFooter.getCode() == null) {
                        statement.bindNull(3);
                    } else {
                        statement.bindString(3, dockedFooter.getCode());
                    }
                    if (dockedFooter.getLabel() == null) {
                        statement.bindNull(4);
                    } else {
                        statement.bindString(4, dockedFooter.getLabel());
                    }
                    if (dockedFooter.getType() == null) {
                        statement.bindNull(5);
                    } else {
                        statement.bindString(5, dockedFooter.getType());
                    }
                } else {
                    statement.bindNull(2);
                    statement.bindNull(3);
                    statement.bindNull(4);
                    statement.bindNull(5);
                }
                PageContent pageContent = entity.getPageContent();
                if (pageContent != null) {
                    if (pageContent.getCode() == null) {
                        statement.bindNull(6);
                    } else {
                        statement.bindString(6, pageContent.getCode());
                    }
                    String strFromArrayList = MenuLearnMoreDao_Impl.this.__learnMoreSectionConverter.fromArrayList(pageContent.getSections());
                    if (strFromArrayList == null) {
                        statement.bindNull(7);
                        return;
                    } else {
                        statement.bindString(7, strFromArrayList);
                        return;
                    }
                }
                statement.bindNull(6);
                statement.bindNull(7);
            }
        };
        this.__deletionAdapterOfLearnMore = new EntityDeletionOrUpdateAdapter<LearnMore>(__db) { // from class: com.go.disney.disneycruise.onboard.data.menu.local.MenuLearnMoreDao_Impl.3
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "DELETE FROM `LearnMore` WHERE `id` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(final SupportSQLiteStatement statement, final LearnMore entity) {
                statement.bindLong(1, entity.getId());
            }
        };
        this.__updateAdapterOfLearnMore = new EntityDeletionOrUpdateAdapter<LearnMore>(__db) { // from class: com.go.disney.disneycruise.onboard.data.menu.local.MenuLearnMoreDao_Impl.4
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "UPDATE OR ABORT `LearnMore` SET `id` = ?,`dockedFooter_action` = ?,`dockedFooter_code` = ?,`dockedFooter_label` = ?,`dockedFooter_type` = ?,`pageContent_code` = ?,`pageContent_sections` = ? WHERE `id` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(final SupportSQLiteStatement statement, final LearnMore entity) {
                statement.bindLong(1, entity.getId());
                DockedFooter dockedFooter = entity.getDockedFooter();
                if (dockedFooter != null) {
                    if (dockedFooter.getAction() == null) {
                        statement.bindNull(2);
                    } else {
                        statement.bindString(2, dockedFooter.getAction());
                    }
                    if (dockedFooter.getCode() == null) {
                        statement.bindNull(3);
                    } else {
                        statement.bindString(3, dockedFooter.getCode());
                    }
                    if (dockedFooter.getLabel() == null) {
                        statement.bindNull(4);
                    } else {
                        statement.bindString(4, dockedFooter.getLabel());
                    }
                    if (dockedFooter.getType() == null) {
                        statement.bindNull(5);
                    } else {
                        statement.bindString(5, dockedFooter.getType());
                    }
                } else {
                    statement.bindNull(2);
                    statement.bindNull(3);
                    statement.bindNull(4);
                    statement.bindNull(5);
                }
                PageContent pageContent = entity.getPageContent();
                if (pageContent != null) {
                    if (pageContent.getCode() == null) {
                        statement.bindNull(6);
                    } else {
                        statement.bindString(6, pageContent.getCode());
                    }
                    String strFromArrayList = MenuLearnMoreDao_Impl.this.__learnMoreSectionConverter.fromArrayList(pageContent.getSections());
                    if (strFromArrayList == null) {
                        statement.bindNull(7);
                    } else {
                        statement.bindString(7, strFromArrayList);
                    }
                } else {
                    statement.bindNull(6);
                    statement.bindNull(7);
                }
                statement.bindLong(8, entity.getId());
            }
        };
    }

    @Override // com.go.disney.disneycruise.onboard.data.menu.local.MenuLearnMoreDao, com.go.disney.disneycruise.db.dao.BaseDao
    public void insert(final LearnMore... p0) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfLearnMore.insert(p0);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.go.disney.disneycruise.onboard.data.menu.local.MenuLearnMoreDao
    public void insert(final LearnMore learnMore) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfLearnMore_1.insert(learnMore);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.go.disney.disneycruise.onboard.data.menu.local.MenuLearnMoreDao, com.go.disney.disneycruise.db.dao.BaseDao
    public void insertAll(final List<LearnMore> p0) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfLearnMore.insert(p0);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.go.disney.disneycruise.onboard.data.menu.local.MenuLearnMoreDao
    public void insertAll(final LearnMore[] p0) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfLearnMore.insert(p0);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.go.disney.disneycruise.onboard.data.menu.local.MenuLearnMoreDao, com.go.disney.disneycruise.db.dao.BaseDao
    public void delete(final LearnMore p0) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfLearnMore.handle(p0);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.go.disney.disneycruise.onboard.data.menu.local.MenuLearnMoreDao
    public void delete(final List<LearnMore> p0) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfLearnMore.handleMultiple(p0);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.go.disney.disneycruise.onboard.data.menu.local.MenuLearnMoreDao
    public void delete(final LearnMore[] p0) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfLearnMore.handleMultiple(p0);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.go.disney.disneycruise.onboard.data.menu.local.MenuLearnMoreDao
    public void update(final LearnMore... p0) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfLearnMore.handleMultiple(p0);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.go.disney.disneycruise.onboard.data.menu.local.MenuLearnMoreDao
    public void updateAll(final List<LearnMore> p0) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfLearnMore.handleMultiple(p0);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.go.disney.disneycruise.onboard.data.menu.local.MenuLearnMoreDao
    public void updateAll(final LearnMore[] p0) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfLearnMore.handleMultiple(p0);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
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
    @Override // com.go.disney.disneycruise.onboard.data.menu.local.MenuLearnMoreDao
    public LearnMore get() {
        DockedFooter dockedFooter;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM LearnMore", 0);
        this.__db.assertNotSuspendingTransaction();
        LearnMore learnMore = null;
        PageContent pageContent = null;
        String string = null;
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "dockedFooter_action");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "dockedFooter_code");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "dockedFooter_label");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "dockedFooter_type");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pageContent_code");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pageContent_sections");
            if (cursorQuery.moveToFirst()) {
                int i = cursorQuery.getInt(columnIndexOrThrow);
                if (cursorQuery.isNull(columnIndexOrThrow2) && cursorQuery.isNull(columnIndexOrThrow3) && cursorQuery.isNull(columnIndexOrThrow4) && cursorQuery.isNull(columnIndexOrThrow5)) {
                    dockedFooter = null;
                } else {
                    dockedFooter = new DockedFooter(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2), cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3), cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4), cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                }
                if (!cursorQuery.isNull(columnIndexOrThrow6) || !cursorQuery.isNull(columnIndexOrThrow7)) {
                    String string2 = cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6);
                    if (!cursorQuery.isNull(columnIndexOrThrow7)) {
                        string = cursorQuery.getString(columnIndexOrThrow7);
                    }
                    pageContent = new PageContent(string2, this.__learnMoreSectionConverter.fromString(string));
                }
                learnMore = new LearnMore(i, dockedFooter, pageContent);
            }
            return learnMore;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }
}
