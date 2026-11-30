package com.go.disney.disneycruise.chat.data.database.dao;

import android.database.Cursor;
import androidx.lifecycle.LiveData;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.go.disney.disneycruise.chat.data.database.entities.WorkgroupQueue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes5.dex */
public final class WorkgroupQueueDao_Impl implements WorkgroupQueueDao {
    private final RoomDatabase __db;
    private final EntityDeletionOrUpdateAdapter<WorkgroupQueue> __deletionAdapterOfWorkgroupQueue;
    private final EntityInsertionAdapter<WorkgroupQueue> __insertionAdapterOfWorkgroupQueue;
    private final EntityInsertionAdapter<WorkgroupQueue> __insertionAdapterOfWorkgroupQueue_1;
    private final SharedSQLiteStatement __preparedStmtOfDeleteWorkgroupQueue;
    private final EntityDeletionOrUpdateAdapter<WorkgroupQueue> __updateAdapterOfWorkgroupQueue;

    public WorkgroupQueueDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfWorkgroupQueue = new EntityInsertionAdapter<WorkgroupQueue>(__db) { // from class: com.go.disney.disneycruise.chat.data.database.dao.WorkgroupQueueDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR ABORT INTO `WorkgroupQueue` (`workgroup_id`,`workgroup_position`,`workgroup_rejoined`) VALUES (?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, WorkgroupQueue workgroupQueue) {
                supportSQLiteStatement.bindString(1, workgroupQueue.getWorkgroupId());
                supportSQLiteStatement.bindLong(2, workgroupQueue.getPosition());
                supportSQLiteStatement.bindLong(3, workgroupQueue.getRejoined() ? 1L : 0L);
            }
        };
        this.__insertionAdapterOfWorkgroupQueue_1 = new EntityInsertionAdapter<WorkgroupQueue>(__db) { // from class: com.go.disney.disneycruise.chat.data.database.dao.WorkgroupQueueDao_Impl.2
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `WorkgroupQueue` (`workgroup_id`,`workgroup_position`,`workgroup_rejoined`) VALUES (?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, WorkgroupQueue workgroupQueue) {
                supportSQLiteStatement.bindString(1, workgroupQueue.getWorkgroupId());
                supportSQLiteStatement.bindLong(2, workgroupQueue.getPosition());
                supportSQLiteStatement.bindLong(3, workgroupQueue.getRejoined() ? 1L : 0L);
            }
        };
        this.__deletionAdapterOfWorkgroupQueue = new EntityDeletionOrUpdateAdapter<WorkgroupQueue>(__db) { // from class: com.go.disney.disneycruise.chat.data.database.dao.WorkgroupQueueDao_Impl.3
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "DELETE FROM `WorkgroupQueue` WHERE `workgroup_id` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(final SupportSQLiteStatement statement, final WorkgroupQueue entity) {
                statement.bindString(1, entity.getWorkgroupId());
            }
        };
        this.__updateAdapterOfWorkgroupQueue = new EntityDeletionOrUpdateAdapter<WorkgroupQueue>(__db) { // from class: com.go.disney.disneycruise.chat.data.database.dao.WorkgroupQueueDao_Impl.4
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "UPDATE OR ABORT `WorkgroupQueue` SET `workgroup_id` = ?,`workgroup_position` = ?,`workgroup_rejoined` = ? WHERE `workgroup_id` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, WorkgroupQueue workgroupQueue) {
                supportSQLiteStatement.bindString(1, workgroupQueue.getWorkgroupId());
                supportSQLiteStatement.bindLong(2, workgroupQueue.getPosition());
                supportSQLiteStatement.bindLong(3, workgroupQueue.getRejoined() ? 1L : 0L);
                supportSQLiteStatement.bindString(4, workgroupQueue.getWorkgroupId());
            }
        };
        this.__preparedStmtOfDeleteWorkgroupQueue = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.chat.data.database.dao.WorkgroupQueueDao_Impl.5
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM WorkgroupQueue WHERE workgroup_id = ?";
            }
        };
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.WorkgroupQueueDao
    public void insert(final WorkgroupQueue workgroupQueue) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfWorkgroupQueue_1.insert(workgroupQueue);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.WorkgroupQueueDao
    public void deleteWorkgroupQueue(final String workgroupId) {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfDeleteWorkgroupQueue.acquire();
        supportSQLiteStatementAcquire.bindString(1, workgroupId);
        try {
            this.__db.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                this.__db.endTransaction();
                this.__preparedStmtOfDeleteWorkgroupQueue.release(supportSQLiteStatementAcquire);
            } catch (Throwable th) {
                this.__db.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            this.__preparedStmtOfDeleteWorkgroupQueue.release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.database.dao.WorkgroupQueueDao
    public LiveData<List<WorkgroupQueue>> getWorkgroupQueueListLiveData() {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM WorkgroupQueue", 0);
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"WorkgroupQueue"}, false, new Callable<List<WorkgroupQueue>>() { // from class: com.go.disney.disneycruise.chat.data.database.dao.WorkgroupQueueDao_Impl.6
            @Override // java.util.concurrent.Callable
            public List<WorkgroupQueue> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(WorkgroupQueueDao_Impl.this.__db, roomSQLiteQueryAcquire, false, null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "workgroup_id");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "workgroup_position");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "workgroup_rejoined");
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        arrayList.add(new WorkgroupQueue(cursorQuery.getString(columnIndexOrThrow), cursorQuery.getInt(columnIndexOrThrow2), cursorQuery.getInt(columnIndexOrThrow3) != 0));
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

    @Override // com.go.disney.disneycruise.chat.data.database.dao.WorkgroupQueueDao
    public List<WorkgroupQueue> getWorkgroupQueueList() {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM WorkgroupQueue", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "workgroup_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "workgroup_position");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "workgroup_rejoined");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                arrayList.add(new WorkgroupQueue(cursorQuery.getString(columnIndexOrThrow), cursorQuery.getInt(columnIndexOrThrow2), cursorQuery.getInt(columnIndexOrThrow3) != 0));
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

    @Override // com.go.disney.disneycruise.chat.data.database.dao.WorkgroupQueueDao
    public WorkgroupQueue getWorkgroupQueue(final String workgroupId) {
        boolean z = true;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM WorkgroupQueue WHERE workgroup_id = ?", 1);
        roomSQLiteQueryAcquire.bindString(1, workgroupId);
        this.__db.assertNotSuspendingTransaction();
        WorkgroupQueue workgroupQueue = null;
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "workgroup_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "workgroup_position");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "workgroup_rejoined");
            if (cursorQuery.moveToFirst()) {
                String string = cursorQuery.getString(columnIndexOrThrow);
                int i = cursorQuery.getInt(columnIndexOrThrow2);
                if (cursorQuery.getInt(columnIndexOrThrow3) == 0) {
                    z = false;
                }
                workgroupQueue = new WorkgroupQueue(string, i, z);
            }
            return workgroupQueue;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }
}
