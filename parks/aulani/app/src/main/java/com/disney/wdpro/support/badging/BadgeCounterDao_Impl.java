package com.disney.wdpro.support.badging;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.lifecycle.LiveData;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class BadgeCounterDao_Impl implements BadgeCounterDao {
    private final RoomDatabase __db;
    private final EntityInsertionAdapter<BadgeCounterEntity> __insertionAdapterOfBadgeCounterEntity;

    public BadgeCounterDao_Impl(RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfBadgeCounterEntity = new EntityInsertionAdapter<BadgeCounterEntity>(__db) { // from class: com.disney.wdpro.support.badging.BadgeCounterDao_Impl.1
            public String createQuery() {
                return "INSERT OR REPLACE INTO `badge_counter` (`subscriber`,`messages`,`badgeMessageString`) VALUES (?,?,?)";
            }

            public void bind(SupportSQLiteStatement stmt, BadgeCounterEntity value) {
                if (value.getSubscriber() == null) {
                    stmt.bindNull(1);
                } else {
                    stmt.bindString(1, value.getSubscriber());
                }
                stmt.bindLong(2, value.getMessages());
                if (value.getBadgeMessageString() == null) {
                    stmt.bindNull(3);
                } else {
                    stmt.bindString(3, value.getBadgeMessageString());
                }
            }
        };
    }

    @Override // com.disney.wdpro.support.badging.BadgeCounterDao
    public void insertBadgeCounter(final BadgeCounterEntity badgeCounterEntity) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfBadgeCounterEntity.insert(badgeCounterEntity);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.disney.wdpro.support.badging.BadgeCounterDao
    public LiveData<BadgeCounterEntity> getBadgeCounterById(final String subscriber) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM badge_counter WHERE subscriber = ?", 1);
        if (subscriber == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, subscriber);
        }
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"badge_counter"}, false, new Callable<BadgeCounterEntity>() { // from class: com.disney.wdpro.support.badging.BadgeCounterDao_Impl.2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public BadgeCounterEntity call() throws Exception {
                BadgeCounterEntity badgeCounterEntity = null;
                String string = null;
                Cursor cursorQuery = DBUtil.query(BadgeCounterDao_Impl.this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "subscriber");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "messages");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "badgeMessageString");
                    if (cursorQuery.moveToFirst()) {
                        String string2 = cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow);
                        int i = cursorQuery.getInt(columnIndexOrThrow2);
                        if (!cursorQuery.isNull(columnIndexOrThrow3)) {
                            string = cursorQuery.getString(columnIndexOrThrow3);
                        }
                        badgeCounterEntity = new BadgeCounterEntity(string2, i, string);
                    }
                    return badgeCounterEntity;
                } finally {
                    cursorQuery.close();
                }
            }

            protected void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }

    @Override // com.disney.wdpro.support.badging.BadgeCounterDao
    public BadgeCounterEntity getBadgeCounter(String str) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM badge_counter WHERE subscriber = ?", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        BadgeCounterEntity badgeCounterEntity = null;
        String string = null;
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "subscriber");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "messages");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "badgeMessageString");
            if (cursorQuery.moveToFirst()) {
                String string2 = cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow);
                int i = cursorQuery.getInt(columnIndexOrThrow2);
                if (!cursorQuery.isNull(columnIndexOrThrow3)) {
                    string = cursorQuery.getString(columnIndexOrThrow3);
                }
                badgeCounterEntity = new BadgeCounterEntity(string2, i, string);
            }
            return badgeCounterEntity;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }
}
