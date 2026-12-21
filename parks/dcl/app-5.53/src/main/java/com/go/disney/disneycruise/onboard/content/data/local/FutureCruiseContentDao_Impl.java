package com.go.disney.disneycruise.onboard.content.data.local;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseContent;
import com.go.disney.disneycruise.onboard.data.futurecruisecontent.model.Template;
import com.go.disney.disneycruise.onboard.util.SectionConverter;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class FutureCruiseContentDao_Impl extends FutureCruiseContentDao {
    private final RoomDatabase __db;
    private final EntityInsertionAdapter<Template> __insertionAdapterOfTemplate;
    private final SharedSQLiteStatement __preparedStmtOfDeleteTemplates;

    public FutureCruiseContentDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfTemplate = new EntityInsertionAdapter<Template>(__db) { // from class: com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseContentDao_Impl.1
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `Template` (`id`,`code`,`title`,`sections`,`pages`,`name`) VALUES (nullif(?, 0),?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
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
        this.__preparedStmtOfDeleteTemplates = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseContentDao_Impl.2
            public String createQuery() {
                return "DELETE FROM template";
            }
        };
    }

    @Override // com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseContentDao
    void insertTemplate(final Template template) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfTemplate.insert(template);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseContentDao
    public void update(final FutureCruiseContent futureCruiseContent) {
        this.__db.beginTransaction();
        try {
            super.update(futureCruiseContent);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseContentDao
    void deleteTemplates() {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfDeleteTemplates.acquire();
        try {
            this.__db.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                this.__db.endTransaction();
                this.__preparedStmtOfDeleteTemplates.release(supportSQLiteStatementAcquire);
            } catch (Throwable th) {
                this.__db.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            this.__preparedStmtOfDeleteTemplates.release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    @Override // com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseContentDao
    public Template loadTemplate(String str) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM template WHERE name = ?", 1);
        roomSQLiteQueryAcquire.bindString(1, str);
        this.__db.assertNotSuspendingTransaction();
        Template template = null;
        String string = null;
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, AnalyticsConstants.EVENT_ID);
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "code");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "title");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, OnBoardMetricsAnalyticsConstants.SECTIONS);
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pages");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, AppMeasurementSdk.ConditionalUserProperty.NAME);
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

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }
}
