package com.disney.wdpro.photopassdownloads.data.db;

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
import com.disney.wdpro.photopassdownloads.data.db.entities.DownloadSession;
import com.disney.wdpro.photopassdownloads.data.db.entities.DownloadState;
import com.disney.wdpro.photopassdownloads.data.db.entities.MediaDownloadInfo;
import com.disney.wdpro.photopassdownloads.data.db.models.OverallState;
import com.disney.wdpro.photopassdownloads.data.db.models.StateCount;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class DownloadDao_Impl implements DownloadDao {
    private final RoomDatabase __db;
    private final EntityInsertionAdapter<MediaDownloadInfo> __insertionAdapterOfMediaDownloadInfo;
    private final SharedSQLiteStatement __preparedStmtOfDeleteAll;
    private final SharedSQLiteStatement __preparedStmtOfDeleteIfStateCompleted;
    private final SharedSQLiteStatement __preparedStmtOfFailPendingDownloads;
    private final SharedSQLiteStatement __preparedStmtOfMarkNotificationDisplayed;
    private final SharedSQLiteStatement __preparedStmtOfResetFailedDownloads;
    private final SharedSQLiteStatement __preparedStmtOfResetSession;
    private final SharedSQLiteStatement __preparedStmtOfSetTerminalState;
    private final SharedSQLiteStatement __preparedStmtOfUpdateProgress;
    private final SharedSQLiteStatement __preparedStmtOfUpdateState;

    public DownloadDao_Impl(RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfMediaDownloadInfo = new EntityInsertionAdapter<MediaDownloadInfo>(__db) { // from class: com.disney.wdpro.photopassdownloads.data.db.DownloadDao_Impl.1
            public String createQuery() {
                return "INSERT OR IGNORE INTO `downloads` (`mediaId`,`mediaName`,`url`,`mimeType`,`fileSize`,`state`,`progress`) VALUES (?,?,?,?,?,?,?)";
            }

            public void bind(SupportSQLiteStatement stmt, MediaDownloadInfo value) {
                if (value.getMediaId() == null) {
                    stmt.bindNull(1);
                } else {
                    stmt.bindString(1, value.getMediaId());
                }
                if (value.getMediaName() == null) {
                    stmt.bindNull(2);
                } else {
                    stmt.bindString(2, value.getMediaName());
                }
                if (value.getUrl() == null) {
                    stmt.bindNull(3);
                } else {
                    stmt.bindString(3, value.getUrl());
                }
                if (value.getMimeType() == null) {
                    stmt.bindNull(4);
                } else {
                    stmt.bindString(4, value.getMimeType());
                }
                stmt.bindLong(5, value.getFileSize());
                if (value.getState() == null) {
                    stmt.bindNull(6);
                } else {
                    stmt.bindString(6, DownloadDao_Impl.this.__DownloadState_enumToString(value.getState()));
                }
                stmt.bindLong(7, value.getProgress());
            }
        };
        this.__preparedStmtOfUpdateProgress = new SharedSQLiteStatement(__db) { // from class: com.disney.wdpro.photopassdownloads.data.db.DownloadDao_Impl.2
            public String createQuery() {
                return "UPDATE downloads SET progress = ? WHERE mediaId = ?";
            }
        };
        this.__preparedStmtOfUpdateState = new SharedSQLiteStatement(__db) { // from class: com.disney.wdpro.photopassdownloads.data.db.DownloadDao_Impl.3
            public String createQuery() {
                return "UPDATE downloads SET state = ? WHERE mediaId = ?";
            }
        };
        this.__preparedStmtOfFailPendingDownloads = new SharedSQLiteStatement(__db) { // from class: com.disney.wdpro.photopassdownloads.data.db.DownloadDao_Impl.4
            public String createQuery() {
                return "UPDATE downloads SET state = 'FAILED' WHERE state = 'PENDING' OR state = 'IN_PROGRESS' OR state IS NULL";
            }
        };
        this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) { // from class: com.disney.wdpro.photopassdownloads.data.db.DownloadDao_Impl.5
            public String createQuery() {
                return "DELETE FROM downloads";
            }
        };
        this.__preparedStmtOfDeleteIfStateCompleted = new SharedSQLiteStatement(__db) { // from class: com.disney.wdpro.photopassdownloads.data.db.DownloadDao_Impl.6
            public String createQuery() {
                return "DELETE FROM downloads WHERE state = 'COMPLETED'";
            }
        };
        this.__preparedStmtOfResetFailedDownloads = new SharedSQLiteStatement(__db) { // from class: com.disney.wdpro.photopassdownloads.data.db.DownloadDao_Impl.7
            public String createQuery() {
                return "UPDATE downloads SET state = null";
            }
        };
        this.__preparedStmtOfResetSession = new SharedSQLiteStatement(__db) { // from class: com.disney.wdpro.photopassdownloads.data.db.DownloadDao_Impl.8
            public String createQuery() {
                return "INSERT OR REPLACE INTO download_session (id, state, notificationDisplayed, retried) VALUES (0, NULL, 0, ?)";
            }
        };
        this.__preparedStmtOfSetTerminalState = new SharedSQLiteStatement(__db) { // from class: com.disney.wdpro.photopassdownloads.data.db.DownloadDao_Impl.9
            public String createQuery() {
                return "UPDATE download_session SET state = ?, notificationDisplayed = 0 WHERE id = 0";
            }
        };
        this.__preparedStmtOfMarkNotificationDisplayed = new SharedSQLiteStatement(__db) { // from class: com.disney.wdpro.photopassdownloads.data.db.DownloadDao_Impl.10
            public String createQuery() {
                return "UPDATE download_session SET notificationDisplayed = 1 WHERE id = 0";
            }
        };
    }

    @Override // com.disney.wdpro.photopassdownloads.data.db.DownloadDao
    public Object insertAllMediaInfo(final List<MediaDownloadInfo> mediaDownloadInfos, final Continuation<? super Unit> continuation) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.disney.wdpro.photopassdownloads.data.db.DownloadDao_Impl.11
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                DownloadDao_Impl.this.__db.beginTransaction();
                try {
                    DownloadDao_Impl.this.__insertionAdapterOfMediaDownloadInfo.insert(mediaDownloadInfos);
                    DownloadDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    DownloadDao_Impl.this.__db.endTransaction();
                }
            }
        }, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$insertAll$0(List list, Continuation continuation) {
        return DownloadDao.DefaultImpls.insertAll(this, list, continuation);
    }

    @Override // com.disney.wdpro.photopassdownloads.data.db.DownloadDao
    public Object insertAll(final List<MediaDownloadInfo> mediaDownloadInfos, final Continuation<? super Unit> continuation) {
        return RoomDatabaseKt.withTransaction(this.__db, new Function1() { // from class: com.disney.wdpro.photopassdownloads.data.db.DownloadDao_Impl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.f$0.lambda$insertAll$0(mediaDownloadInfos, (Continuation) obj);
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.photopassdownloads.data.db.DownloadDao
    public Object updateProgress(final int progress, final String mediaId, final Continuation<? super Unit> continuation) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.disney.wdpro.photopassdownloads.data.db.DownloadDao_Impl.12
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement supportSQLiteStatementAcquire = DownloadDao_Impl.this.__preparedStmtOfUpdateProgress.acquire();
                supportSQLiteStatementAcquire.bindLong(1, progress);
                String str = mediaId;
                if (str == null) {
                    supportSQLiteStatementAcquire.bindNull(2);
                } else {
                    supportSQLiteStatementAcquire.bindString(2, str);
                }
                DownloadDao_Impl.this.__db.beginTransaction();
                try {
                    supportSQLiteStatementAcquire.executeUpdateDelete();
                    DownloadDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    DownloadDao_Impl.this.__db.endTransaction();
                    DownloadDao_Impl.this.__preparedStmtOfUpdateProgress.release(supportSQLiteStatementAcquire);
                }
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.photopassdownloads.data.db.DownloadDao
    public Object updateState(final DownloadState newState, final String mediaId, final Continuation<? super Unit> continuation) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.disney.wdpro.photopassdownloads.data.db.DownloadDao_Impl.13
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement supportSQLiteStatementAcquire = DownloadDao_Impl.this.__preparedStmtOfUpdateState.acquire();
                DownloadState downloadState = newState;
                if (downloadState == null) {
                    supportSQLiteStatementAcquire.bindNull(1);
                } else {
                    supportSQLiteStatementAcquire.bindString(1, DownloadDao_Impl.this.__DownloadState_enumToString(downloadState));
                }
                String str = mediaId;
                if (str == null) {
                    supportSQLiteStatementAcquire.bindNull(2);
                } else {
                    supportSQLiteStatementAcquire.bindString(2, str);
                }
                DownloadDao_Impl.this.__db.beginTransaction();
                try {
                    supportSQLiteStatementAcquire.executeUpdateDelete();
                    DownloadDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    DownloadDao_Impl.this.__db.endTransaction();
                    DownloadDao_Impl.this.__preparedStmtOfUpdateState.release(supportSQLiteStatementAcquire);
                }
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.photopassdownloads.data.db.DownloadDao
    public void failPendingDownloads() {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfFailPendingDownloads.acquire();
        this.__db.beginTransaction();
        try {
            supportSQLiteStatementAcquire.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfFailPendingDownloads.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // com.disney.wdpro.photopassdownloads.data.db.DownloadDao
    public Object deleteAll(final Continuation<? super Unit> continuation) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.disney.wdpro.photopassdownloads.data.db.DownloadDao_Impl.14
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement supportSQLiteStatementAcquire = DownloadDao_Impl.this.__preparedStmtOfDeleteAll.acquire();
                DownloadDao_Impl.this.__db.beginTransaction();
                try {
                    supportSQLiteStatementAcquire.executeUpdateDelete();
                    DownloadDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    DownloadDao_Impl.this.__db.endTransaction();
                    DownloadDao_Impl.this.__preparedStmtOfDeleteAll.release(supportSQLiteStatementAcquire);
                }
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.photopassdownloads.data.db.DownloadDao
    public Object deleteIfStateCompleted(final Continuation<? super Unit> continuation) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.disney.wdpro.photopassdownloads.data.db.DownloadDao_Impl.15
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement supportSQLiteStatementAcquire = DownloadDao_Impl.this.__preparedStmtOfDeleteIfStateCompleted.acquire();
                DownloadDao_Impl.this.__db.beginTransaction();
                try {
                    supportSQLiteStatementAcquire.executeUpdateDelete();
                    DownloadDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    DownloadDao_Impl.this.__db.endTransaction();
                    DownloadDao_Impl.this.__preparedStmtOfDeleteIfStateCompleted.release(supportSQLiteStatementAcquire);
                }
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.photopassdownloads.data.db.DownloadDao
    public void resetFailedDownloads() {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfResetFailedDownloads.acquire();
        this.__db.beginTransaction();
        try {
            supportSQLiteStatementAcquire.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfResetFailedDownloads.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // com.disney.wdpro.photopassdownloads.data.db.DownloadDao
    public Object resetSession(final boolean retried, final Continuation<? super Unit> continuation) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.disney.wdpro.photopassdownloads.data.db.DownloadDao_Impl.16
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement supportSQLiteStatementAcquire = DownloadDao_Impl.this.__preparedStmtOfResetSession.acquire();
                supportSQLiteStatementAcquire.bindLong(1, retried ? 1L : 0L);
                DownloadDao_Impl.this.__db.beginTransaction();
                try {
                    supportSQLiteStatementAcquire.executeInsert();
                    DownloadDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    DownloadDao_Impl.this.__db.endTransaction();
                    DownloadDao_Impl.this.__preparedStmtOfResetSession.release(supportSQLiteStatementAcquire);
                }
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.photopassdownloads.data.db.DownloadDao
    public Object setTerminalState(final OverallState state, final Continuation<? super Unit> continuation) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.disney.wdpro.photopassdownloads.data.db.DownloadDao_Impl.17
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement supportSQLiteStatementAcquire = DownloadDao_Impl.this.__preparedStmtOfSetTerminalState.acquire();
                OverallState overallState = state;
                if (overallState == null) {
                    supportSQLiteStatementAcquire.bindNull(1);
                } else {
                    supportSQLiteStatementAcquire.bindString(1, DownloadDao_Impl.this.__OverallState_enumToString(overallState));
                }
                DownloadDao_Impl.this.__db.beginTransaction();
                try {
                    supportSQLiteStatementAcquire.executeUpdateDelete();
                    DownloadDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    DownloadDao_Impl.this.__db.endTransaction();
                    DownloadDao_Impl.this.__preparedStmtOfSetTerminalState.release(supportSQLiteStatementAcquire);
                }
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.photopassdownloads.data.db.DownloadDao
    public Object markNotificationDisplayed(final Continuation<? super Unit> continuation) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.disney.wdpro.photopassdownloads.data.db.DownloadDao_Impl.18
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement supportSQLiteStatementAcquire = DownloadDao_Impl.this.__preparedStmtOfMarkNotificationDisplayed.acquire();
                DownloadDao_Impl.this.__db.beginTransaction();
                try {
                    supportSQLiteStatementAcquire.executeUpdateDelete();
                    DownloadDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    DownloadDao_Impl.this.__db.endTransaction();
                    DownloadDao_Impl.this.__preparedStmtOfMarkNotificationDisplayed.release(supportSQLiteStatementAcquire);
                }
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.photopassdownloads.data.db.DownloadDao
    public Object getAllDownloadInfo(final Continuation<? super List<MediaDownloadInfo>> continuation) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM downloads", 0);
        return CoroutinesRoom.execute(this.__db, false, DBUtil.createCancellationSignal(), new Callable<List<MediaDownloadInfo>>() { // from class: com.disney.wdpro.photopassdownloads.data.db.DownloadDao_Impl.19
            @Override // java.util.concurrent.Callable
            public List<MediaDownloadInfo> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(DownloadDao_Impl.this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "mediaId");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "mediaName");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "url");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "mimeType");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "fileSize");
                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "state");
                    int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "progress");
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        arrayList.add(new MediaDownloadInfo(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow), cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2), cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3), cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4), cursorQuery.getLong(columnIndexOrThrow5), DownloadDao_Impl.this.__DownloadState_stringToEnum(cursorQuery.getString(columnIndexOrThrow6)), cursorQuery.getInt(columnIndexOrThrow7)));
                    }
                    return arrayList;
                } finally {
                    cursorQuery.close();
                    roomSQLiteQueryAcquire.release();
                }
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.photopassdownloads.data.db.DownloadDao
    public Flow<List<StateCount>> getDownloadCountsByStateAsFlow() {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT state, COUNT(*) as count FROM downloads GROUP BY state", 0);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"downloads"}, new Callable<List<StateCount>>() { // from class: com.disney.wdpro.photopassdownloads.data.db.DownloadDao_Impl.20
            @Override // java.util.concurrent.Callable
            public List<StateCount> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(DownloadDao_Impl.this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        arrayList.add(new StateCount(DownloadDao_Impl.this.__DownloadState_stringToEnum(cursorQuery.getString(0)), cursorQuery.getInt(1)));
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

    @Override // com.disney.wdpro.photopassdownloads.data.db.DownloadDao
    public List<StateCount> getDownloadCountsByState() {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT state, COUNT(*) as count FROM downloads GROUP BY state", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
        try {
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                arrayList.add(new StateCount(__DownloadState_stringToEnum(cursorQuery.getString(0)), cursorQuery.getInt(1)));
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

    @Override // com.disney.wdpro.photopassdownloads.data.db.DownloadDao
    public Object getDownloadSession(final Continuation<? super DownloadSession> continuation) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM download_session WHERE id = 0", 0);
        return CoroutinesRoom.execute(this.__db, false, DBUtil.createCancellationSignal(), new Callable<DownloadSession>() { // from class: com.disney.wdpro.photopassdownloads.data.db.DownloadDao_Impl.21
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public DownloadSession call() throws Exception {
                DownloadSession downloadSession = null;
                Cursor cursorQuery = DBUtil.query(DownloadDao_Impl.this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "state");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "notificationDisplayed");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "retried");
                    if (cursorQuery.moveToFirst()) {
                        downloadSession = new DownloadSession(cursorQuery.getInt(columnIndexOrThrow), DownloadDao_Impl.this.__OverallState_stringToEnum(cursorQuery.getString(columnIndexOrThrow2)), cursorQuery.getInt(columnIndexOrThrow3) != 0, cursorQuery.getInt(columnIndexOrThrow4) != 0);
                    }
                    return downloadSession;
                } finally {
                    cursorQuery.close();
                    roomSQLiteQueryAcquire.release();
                }
            }
        }, continuation);
    }

    @Override // com.disney.wdpro.photopassdownloads.data.db.DownloadDao
    public Flow<DownloadSession> getDownloadSessionAsFlow() {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM download_session WHERE id = 0", 0);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"download_session"}, new Callable<DownloadSession>() { // from class: com.disney.wdpro.photopassdownloads.data.db.DownloadDao_Impl.22
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public DownloadSession call() throws Exception {
                DownloadSession downloadSession = null;
                Cursor cursorQuery = DBUtil.query(DownloadDao_Impl.this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "state");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "notificationDisplayed");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "retried");
                    if (cursorQuery.moveToFirst()) {
                        downloadSession = new DownloadSession(cursorQuery.getInt(columnIndexOrThrow), DownloadDao_Impl.this.__OverallState_stringToEnum(cursorQuery.getString(columnIndexOrThrow2)), cursorQuery.getInt(columnIndexOrThrow3) != 0, cursorQuery.getInt(columnIndexOrThrow4) != 0);
                    }
                    return downloadSession;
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

    /* JADX INFO: Access modifiers changed from: private */
    public String __DownloadState_enumToString(final DownloadState _value) {
        if (_value == null) {
            return null;
        }
        int i = AnonymousClass23.$SwitchMap$com$disney$wdpro$photopassdownloads$data$db$entities$DownloadState[_value.ordinal()];
        if (i == 1) {
            return "PENDING";
        }
        if (i == 2) {
            return "IN_PROGRESS";
        }
        if (i == 3) {
            return "COMPLETED";
        }
        if (i == 4) {
            return "FAILED";
        }
        throw new IllegalArgumentException("Can't convert enum to string, unknown enum value: " + _value);
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopassdownloads.data.db.DownloadDao_Impl$23, reason: invalid class name */
    static /* synthetic */ class AnonymousClass23 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$photopassdownloads$data$db$entities$DownloadState;
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$photopassdownloads$data$db$models$OverallState;

        static {
            int[] iArr = new int[OverallState.values().length];
            $SwitchMap$com$disney$wdpro$photopassdownloads$data$db$models$OverallState = iArr;
            try {
                iArr[OverallState.ALL_COMPLETED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$photopassdownloads$data$db$models$OverallState[OverallState.PARTIAL_FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$photopassdownloads$data$db$models$OverallState[OverallState.ALL_FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$disney$wdpro$photopassdownloads$data$db$models$OverallState[OverallState.LOW_STORAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[DownloadState.values().length];
            $SwitchMap$com$disney$wdpro$photopassdownloads$data$db$entities$DownloadState = iArr2;
            try {
                iArr2[DownloadState.PENDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$disney$wdpro$photopassdownloads$data$db$entities$DownloadState[DownloadState.IN_PROGRESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$disney$wdpro$photopassdownloads$data$db$entities$DownloadState[DownloadState.COMPLETED.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$disney$wdpro$photopassdownloads$data$db$entities$DownloadState[DownloadState.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String __OverallState_enumToString(final OverallState _value) {
        if (_value == null) {
            return null;
        }
        int i = AnonymousClass23.$SwitchMap$com$disney$wdpro$photopassdownloads$data$db$models$OverallState[_value.ordinal()];
        if (i == 1) {
            return "ALL_COMPLETED";
        }
        if (i == 2) {
            return "PARTIAL_FAILED";
        }
        if (i == 3) {
            return "ALL_FAILED";
        }
        if (i == 4) {
            return "LOW_STORAGE";
        }
        throw new IllegalArgumentException("Can't convert enum to string, unknown enum value: " + _value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DownloadState __DownloadState_stringToEnum(final String _value) {
        if (_value == null) {
            return null;
        }
        switch (_value) {
            case "IN_PROGRESS":
                return DownloadState.IN_PROGRESS;
            case "PENDING":
                return DownloadState.PENDING;
            case "COMPLETED":
                return DownloadState.COMPLETED;
            case "FAILED":
                return DownloadState.FAILED;
            default:
                throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public OverallState __OverallState_stringToEnum(final String _value) {
        if (_value == null) {
            return null;
        }
        switch (_value) {
            case "PARTIAL_FAILED":
                return OverallState.PARTIAL_FAILED;
            case "ALL_FAILED":
                return OverallState.ALL_FAILED;
            case "ALL_COMPLETED":
                return OverallState.ALL_COMPLETED;
            case "LOW_STORAGE":
                return OverallState.LOW_STORAGE;
            default:
                throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
        }
    }
}
