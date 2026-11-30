package com.disney.cruise.disneycruise.db.dao;

import android.database.Cursor;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.onboard.data.futurecruisecontent.model.Template;
import com.go.disney.disneycruise.onboard.util.SectionConverter;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
public final class HomeScreenContentDao_MagicBandGuideDatabase_Impl implements HomeScreenContentDao {
    private final RoomDatabase __db;
    private final EntityInsertionAdapter<Template> __insertionAdapterOfTemplate;
    private final SharedSQLiteStatement __preparedStmtOfDeleteTemplateByName;
    private final SharedSQLiteStatement __preparedStmtOfDeleteTemplates;

    public HomeScreenContentDao_MagicBandGuideDatabase_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfTemplate = new EntityInsertionAdapter<Template>(__db) { // from class: com.disney.cruise.disneycruise.db.dao.HomeScreenContentDao_MagicBandGuideDatabase_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `Template` (`id`,`code`,`title`,`sections`,`pages`,`name`) VALUES (nullif(?, 0),?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(final SupportSQLiteStatement statement, final Template entity) {
                statement.bindLong(1, entity.getId());
                if (entity.getCode() == null) {
                    statement.bindNull(2);
                } else {
                    statement.bindString(2, entity.getCode());
                }
                if (entity.getTitle() == null) {
                    statement.bindNull(3);
                } else {
                    statement.bindString(3, entity.getTitle());
                }
                statement.bindString(4, SectionConverter.fromArrayList(entity.getSections()));
                statement.bindString(5, SectionConverter.fromArrayList(entity.getPages()));
                if (entity.getName() == null) {
                    statement.bindNull(6);
                } else {
                    statement.bindString(6, entity.getName());
                }
            }
        };
        this.__preparedStmtOfDeleteTemplates = new SharedSQLiteStatement(__db) { // from class: com.disney.cruise.disneycruise.db.dao.HomeScreenContentDao_MagicBandGuideDatabase_Impl.2
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM template";
            }
        };
        this.__preparedStmtOfDeleteTemplateByName = new SharedSQLiteStatement(__db) { // from class: com.disney.cruise.disneycruise.db.dao.HomeScreenContentDao_MagicBandGuideDatabase_Impl.3
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM template WHERE name = ?";
            }
        };
    }

    @Override // com.disney.cruise.disneycruise.db.dao.HomeScreenContentDao
    public Object insertTemplate(final Template template, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.disney.cruise.disneycruise.db.dao.HomeScreenContentDao_MagicBandGuideDatabase_Impl.4
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                HomeScreenContentDao_MagicBandGuideDatabase_Impl.this.__db.beginTransaction();
                try {
                    HomeScreenContentDao_MagicBandGuideDatabase_Impl.this.__insertionAdapterOfTemplate.insert(template);
                    HomeScreenContentDao_MagicBandGuideDatabase_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    HomeScreenContentDao_MagicBandGuideDatabase_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.disney.cruise.disneycruise.db.dao.HomeScreenContentDao
    public Object deleteTemplateByName(final String name, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.disney.cruise.disneycruise.db.dao.HomeScreenContentDao_MagicBandGuideDatabase_Impl.6
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement supportSQLiteStatementAcquire = HomeScreenContentDao_MagicBandGuideDatabase_Impl.this.__preparedStmtOfDeleteTemplateByName.acquire();
                supportSQLiteStatementAcquire.bindString(1, name);
                try {
                    HomeScreenContentDao_MagicBandGuideDatabase_Impl.this.__db.beginTransaction();
                    try {
                        supportSQLiteStatementAcquire.executeUpdateDelete();
                        HomeScreenContentDao_MagicBandGuideDatabase_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        HomeScreenContentDao_MagicBandGuideDatabase_Impl.this.__db.endTransaction();
                        HomeScreenContentDao_MagicBandGuideDatabase_Impl.this.__preparedStmtOfDeleteTemplateByName.release(supportSQLiteStatementAcquire);
                        return unit;
                    } catch (Throwable th) {
                        HomeScreenContentDao_MagicBandGuideDatabase_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    HomeScreenContentDao_MagicBandGuideDatabase_Impl.this.__preparedStmtOfDeleteTemplateByName.release(supportSQLiteStatementAcquire);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.disney.cruise.disneycruise.db.dao.HomeScreenContentDao
    public Object getTemplateByName(final String name, final Continuation<? super Template> $completion) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM template WHERE name = ?", 1);
        roomSQLiteQueryAcquire.bindString(1, name);
        return CoroutinesRoom.execute(this.__db, false, DBUtil.createCancellationSignal(), new Callable<Template>() { // from class: com.disney.cruise.disneycruise.db.dao.HomeScreenContentDao_MagicBandGuideDatabase_Impl.7
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Template call() throws Exception {
                Template template = null;
                String string = null;
                Cursor cursorQuery = DBUtil.query(HomeScreenContentDao_MagicBandGuideDatabase_Impl.this.__db, roomSQLiteQueryAcquire, false, null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "code");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "title");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, OnBoardMetricsAnalyticsConstants.SECTIONS);
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pages");
                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "name");
                    if (cursorQuery.moveToFirst()) {
                        Template template2 = new Template();
                        template2.setId(cursorQuery.getInt(columnIndexOrThrow));
                        template2.setCode(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                        template2.setTitle(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                        template2.setSections(SectionConverter.fromString(cursorQuery.getString(columnIndexOrThrow4)));
                        template2.setPages(SectionConverter.fromString(cursorQuery.getString(columnIndexOrThrow5)));
                        if (!cursorQuery.isNull(columnIndexOrThrow6)) {
                            string = cursorQuery.getString(columnIndexOrThrow6);
                        }
                        template2.setName(string);
                        template = template2;
                    }
                    return template;
                } finally {
                    cursorQuery.close();
                    roomSQLiteQueryAcquire.release();
                }
            }
        }, $completion);
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }
}
