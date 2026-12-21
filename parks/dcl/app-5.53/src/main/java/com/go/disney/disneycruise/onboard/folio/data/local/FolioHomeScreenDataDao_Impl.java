package com.go.disney.disneycruise.onboard.folio.data.local;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomDatabaseKt;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.common.model.ContentCTA;
import com.go.disney.disneycruise.common.model.MobileAnalytics;
import com.go.disney.disneycruise.common.model.MobileAnalyticsData;
import com.go.disney.disneycruise.onboard.folio.data.model.FolioHomeScreenData;
import com.go.disney.disneycruise.onboard.model.folio.recent.transactions.Content;
import com.go.disney.disneycruise.onboard.model.folio.recent.transactions.ContentAccessibility;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class FolioHomeScreenDataDao_Impl extends FolioHomeScreenDataDao {
    private final RoomDatabase __db;
    private final EntityInsertionAdapter<FolioHomeScreenData> __insertionAdapterOfFolioHomeScreenData;
    private final SharedSQLiteStatement __preparedStmtOfDelete;

    public FolioHomeScreenDataDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfFolioHomeScreenData = new EntityInsertionAdapter<FolioHomeScreenData>(__db) { // from class: com.go.disney.disneycruise.onboard.folio.data.local.FolioHomeScreenDataDao_Impl.1
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `FolioHomeScreenData` (`id`,`content_title`,`content_subTitle`,`contentAccessibility_title`,`contentAccessibility_subTitle`,`ctaButton_id`,`ctaButton_label`,`ctaButton_alt`,`ctaButton_action`,`ctaButton_type`,`ctaButton_mobileAnalytics_value`,`ctaButton_mobileAnalytics_type`,`ctaButton_mobileAnalytics_data_key`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(final SupportSQLiteStatement statement, final FolioHomeScreenData entity) {
                statement.bindLong(1, entity.getId());
                Content content = entity.getContent();
                if (content != null) {
                    if (content.getTitle() == null) {
                        statement.bindNull(2);
                    } else {
                        statement.bindString(2, content.getTitle());
                    }
                    if (content.getSubTitle() == null) {
                        statement.bindNull(3);
                    } else {
                        statement.bindString(3, content.getSubTitle());
                    }
                } else {
                    statement.bindNull(2);
                    statement.bindNull(3);
                }
                ContentAccessibility contentAccessibility = entity.getContentAccessibility();
                if (contentAccessibility != null) {
                    if (contentAccessibility.getTitle() == null) {
                        statement.bindNull(4);
                    } else {
                        statement.bindString(4, contentAccessibility.getTitle());
                    }
                    if (contentAccessibility.getSubTitle() == null) {
                        statement.bindNull(5);
                    } else {
                        statement.bindString(5, contentAccessibility.getSubTitle());
                    }
                } else {
                    statement.bindNull(4);
                    statement.bindNull(5);
                }
                ContentCTA ctaButton = entity.getCtaButton();
                if (ctaButton != null) {
                    if (ctaButton.getId() == null) {
                        statement.bindNull(6);
                    } else {
                        statement.bindString(6, ctaButton.getId());
                    }
                    if (ctaButton.getLabel() == null) {
                        statement.bindNull(7);
                    } else {
                        statement.bindString(7, ctaButton.getLabel());
                    }
                    if (ctaButton.getAlt() == null) {
                        statement.bindNull(8);
                    } else {
                        statement.bindString(8, ctaButton.getAlt());
                    }
                    if (ctaButton.getAction() == null) {
                        statement.bindNull(9);
                    } else {
                        statement.bindString(9, ctaButton.getAction());
                    }
                    if (ctaButton.getType() == null) {
                        statement.bindNull(10);
                    } else {
                        statement.bindString(10, ctaButton.getType());
                    }
                    MobileAnalytics mobileAnalytics = ctaButton.getMobileAnalytics();
                    if (mobileAnalytics != null) {
                        if (mobileAnalytics.getValue() == null) {
                            statement.bindNull(11);
                        } else {
                            statement.bindString(11, mobileAnalytics.getValue());
                        }
                        if (mobileAnalytics.getType() == null) {
                            statement.bindNull(12);
                        } else {
                            statement.bindString(12, mobileAnalytics.getType());
                        }
                        MobileAnalyticsData data = mobileAnalytics.getData();
                        if (data != null) {
                            if (data.getKey() == null) {
                                statement.bindNull(13);
                                return;
                            } else {
                                statement.bindString(13, data.getKey());
                                return;
                            }
                        }
                        statement.bindNull(13);
                        return;
                    }
                    statement.bindNull(11);
                    statement.bindNull(12);
                    statement.bindNull(13);
                    return;
                }
                statement.bindNull(6);
                statement.bindNull(7);
                statement.bindNull(8);
                statement.bindNull(9);
                statement.bindNull(10);
                statement.bindNull(11);
                statement.bindNull(12);
                statement.bindNull(13);
            }
        };
        this.__preparedStmtOfDelete = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.onboard.folio.data.local.FolioHomeScreenDataDao_Impl.2
            public String createQuery() {
                return "DELETE FROM FolioHomeScreenData";
            }
        };
    }

    @Override // com.go.disney.disneycruise.onboard.folio.data.local.FolioHomeScreenDataDao
    public Object insert(final FolioHomeScreenData folioHomeScreenData, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.go.disney.disneycruise.onboard.folio.data.local.FolioHomeScreenDataDao_Impl.3
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                FolioHomeScreenDataDao_Impl.this.__db.beginTransaction();
                try {
                    FolioHomeScreenDataDao_Impl.this.__insertionAdapterOfFolioHomeScreenData.insert(folioHomeScreenData);
                    FolioHomeScreenDataDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    FolioHomeScreenDataDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$setFolioHomeScreenData$0(FolioHomeScreenData folioHomeScreenData, Continuation continuation) {
        return super.setFolioHomeScreenData(folioHomeScreenData, continuation);
    }

    @Override // com.go.disney.disneycruise.onboard.folio.data.local.FolioHomeScreenDataDao
    public Object setFolioHomeScreenData(final FolioHomeScreenData folioHomeScreenData, final Continuation<? super Unit> $completion) {
        return RoomDatabaseKt.withTransaction(this.__db, new Function1() { // from class: com.go.disney.disneycruise.onboard.folio.data.local.FolioHomeScreenDataDao_Impl$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return this.f$0.lambda$setFolioHomeScreenData$0(folioHomeScreenData, (Continuation) obj);
            }
        }, $completion);
    }

    @Override // com.go.disney.disneycruise.onboard.folio.data.local.FolioHomeScreenDataDao
    public Object delete(final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.go.disney.disneycruise.onboard.folio.data.local.FolioHomeScreenDataDao_Impl.4
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement supportSQLiteStatementAcquire = FolioHomeScreenDataDao_Impl.this.__preparedStmtOfDelete.acquire();
                try {
                    FolioHomeScreenDataDao_Impl.this.__db.beginTransaction();
                    try {
                        supportSQLiteStatementAcquire.executeUpdateDelete();
                        FolioHomeScreenDataDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        FolioHomeScreenDataDao_Impl.this.__db.endTransaction();
                        FolioHomeScreenDataDao_Impl.this.__preparedStmtOfDelete.release(supportSQLiteStatementAcquire);
                        return unit;
                    } catch (Throwable th) {
                        FolioHomeScreenDataDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    FolioHomeScreenDataDao_Impl.this.__preparedStmtOfDelete.release(supportSQLiteStatementAcquire);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.go.disney.disneycruise.onboard.folio.data.local.FolioHomeScreenDataDao
    public Flow<FolioHomeScreenData> get() {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM FolioHomeScreenData", 0);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"FolioHomeScreenData"}, new Callable<FolioHomeScreenData>() { // from class: com.go.disney.disneycruise.onboard.folio.data.local.FolioHomeScreenDataDao_Impl.5
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public FolioHomeScreenData call() throws Exception {
                Content content;
                ContentAccessibility contentAccessibility;
                MobileAnalytics mobileAnalytics;
                FolioHomeScreenData folioHomeScreenData = null;
                ContentCTA contentCTA = null;
                String string = null;
                MobileAnalyticsData mobileAnalyticsData = null;
                Cursor cursorQuery = DBUtil.query(FolioHomeScreenDataDao_Impl.this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, AnalyticsConstants.EVENT_ID);
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "content_title");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "content_subTitle");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contentAccessibility_title");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contentAccessibility_subTitle");
                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "ctaButton_id");
                    int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "ctaButton_label");
                    int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "ctaButton_alt");
                    int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "ctaButton_action");
                    int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "ctaButton_type");
                    int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "ctaButton_mobileAnalytics_value");
                    int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "ctaButton_mobileAnalytics_type");
                    int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "ctaButton_mobileAnalytics_data_key");
                    if (cursorQuery.moveToFirst()) {
                        if (cursorQuery.isNull(columnIndexOrThrow2) && cursorQuery.isNull(columnIndexOrThrow3)) {
                            content = null;
                        } else {
                            content = new Content(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2), cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                        }
                        if (cursorQuery.isNull(columnIndexOrThrow4) && cursorQuery.isNull(columnIndexOrThrow5)) {
                            contentAccessibility = null;
                        } else {
                            contentAccessibility = new ContentAccessibility(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4), cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                        }
                        if (!cursorQuery.isNull(columnIndexOrThrow6) || !cursorQuery.isNull(columnIndexOrThrow7) || !cursorQuery.isNull(columnIndexOrThrow8) || !cursorQuery.isNull(columnIndexOrThrow9) || !cursorQuery.isNull(columnIndexOrThrow10) || !cursorQuery.isNull(columnIndexOrThrow11) || !cursorQuery.isNull(columnIndexOrThrow12) || !cursorQuery.isNull(columnIndexOrThrow13)) {
                            String string2 = cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6);
                            String string3 = cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7);
                            String string4 = cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8);
                            String string5 = cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9);
                            String string6 = cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10);
                            if (cursorQuery.isNull(columnIndexOrThrow11) && cursorQuery.isNull(columnIndexOrThrow12) && cursorQuery.isNull(columnIndexOrThrow13)) {
                                mobileAnalytics = null;
                            } else {
                                String string7 = cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11);
                                String string8 = cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12);
                                if (!cursorQuery.isNull(columnIndexOrThrow13)) {
                                    if (!cursorQuery.isNull(columnIndexOrThrow13)) {
                                        string = cursorQuery.getString(columnIndexOrThrow13);
                                    }
                                    mobileAnalyticsData = new MobileAnalyticsData(string);
                                }
                                mobileAnalytics = new MobileAnalytics(string7, string8, mobileAnalyticsData);
                            }
                            contentCTA = new ContentCTA(string2, string3, string4, string5, string6, mobileAnalytics);
                        }
                        FolioHomeScreenData folioHomeScreenData2 = new FolioHomeScreenData();
                        folioHomeScreenData2.setId(cursorQuery.getInt(columnIndexOrThrow));
                        folioHomeScreenData2.setContent(content);
                        folioHomeScreenData2.setContentAccessibility(contentAccessibility);
                        folioHomeScreenData2.setCtaButton(contentCTA);
                        folioHomeScreenData = folioHomeScreenData2;
                    }
                    return folioHomeScreenData;
                } finally {
                    cursorQuery.close();
                }
            }

            protected void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }
}
