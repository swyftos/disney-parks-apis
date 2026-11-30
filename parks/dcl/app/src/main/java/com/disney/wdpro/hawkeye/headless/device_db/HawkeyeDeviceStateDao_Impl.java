package com.disney.wdpro.hawkeye.headless.device_db;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.jivesoftware.smackx.address.packet.MultipleAddresses;

/* JADX INFO: loaded from: classes4.dex */
public final class HawkeyeDeviceStateDao_Impl implements HawkeyeDeviceStateDao {
    private final RoomDatabase __db;
    private final EntityDeletionOrUpdateAdapter<HawkeyeDeviceState> __deletionAdapterOfHawkeyeDeviceState;
    private final EntityInsertionAdapter<HawkeyeDeviceState> __insertionAdapterOfHawkeyeDeviceState;
    private final EntityDeletionOrUpdateAdapter<HawkeyeDeviceState> __updateAdapterOfHawkeyeDeviceState;

    public HawkeyeDeviceStateDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
        this.__insertionAdapterOfHawkeyeDeviceState = new EntityInsertionAdapter<HawkeyeDeviceState>(roomDatabase) { // from class: com.disney.wdpro.hawkeye.headless.device_db.HawkeyeDeviceStateDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR ABORT INTO `device_state` (`vid`,`address`,`device_token_expiration`,`device_token_needs_refresh`,`server_token_expiration`) VALUES (?,?,?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, HawkeyeDeviceState hawkeyeDeviceState) {
                if (hawkeyeDeviceState.getVid() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, hawkeyeDeviceState.getVid());
                }
                if (hawkeyeDeviceState.getDeviceAddress() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, hawkeyeDeviceState.getDeviceAddress());
                }
                supportSQLiteStatement.bindLong(3, hawkeyeDeviceState.getDeviceTokenExpirationTimestamp());
                supportSQLiteStatement.bindLong(4, hawkeyeDeviceState.getTokenNeedsRefresh() ? 1L : 0L);
                if (hawkeyeDeviceState.getServerTokenExpirationTimestamp() == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindLong(5, hawkeyeDeviceState.getServerTokenExpirationTimestamp().longValue());
                }
            }
        };
        this.__deletionAdapterOfHawkeyeDeviceState = new EntityDeletionOrUpdateAdapter<HawkeyeDeviceState>(roomDatabase) { // from class: com.disney.wdpro.hawkeye.headless.device_db.HawkeyeDeviceStateDao_Impl.2
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM `device_state` WHERE `vid` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, HawkeyeDeviceState hawkeyeDeviceState) {
                if (hawkeyeDeviceState.getVid() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, hawkeyeDeviceState.getVid());
                }
            }
        };
        this.__updateAdapterOfHawkeyeDeviceState = new EntityDeletionOrUpdateAdapter<HawkeyeDeviceState>(roomDatabase) { // from class: com.disney.wdpro.hawkeye.headless.device_db.HawkeyeDeviceStateDao_Impl.3
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE OR ABORT `device_state` SET `vid` = ?,`address` = ?,`device_token_expiration` = ?,`device_token_needs_refresh` = ?,`server_token_expiration` = ? WHERE `vid` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, HawkeyeDeviceState hawkeyeDeviceState) {
                if (hawkeyeDeviceState.getVid() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, hawkeyeDeviceState.getVid());
                }
                if (hawkeyeDeviceState.getDeviceAddress() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, hawkeyeDeviceState.getDeviceAddress());
                }
                supportSQLiteStatement.bindLong(3, hawkeyeDeviceState.getDeviceTokenExpirationTimestamp());
                supportSQLiteStatement.bindLong(4, hawkeyeDeviceState.getTokenNeedsRefresh() ? 1L : 0L);
                if (hawkeyeDeviceState.getServerTokenExpirationTimestamp() == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindLong(5, hawkeyeDeviceState.getServerTokenExpirationTimestamp().longValue());
                }
                if (hawkeyeDeviceState.getVid() == null) {
                    supportSQLiteStatement.bindNull(6);
                } else {
                    supportSQLiteStatement.bindString(6, hawkeyeDeviceState.getVid());
                }
            }
        };
    }

    @Override // com.disney.wdpro.hawkeye.headless.device_db.HawkeyeDeviceStateDao
    public void insert(HawkeyeDeviceState hawkeyeDeviceState) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfHawkeyeDeviceState.insert(hawkeyeDeviceState);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.disney.wdpro.hawkeye.headless.device_db.HawkeyeDeviceStateDao
    public void deleteList(List<HawkeyeDeviceState> list) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfHawkeyeDeviceState.handleMultiple(list);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.disney.wdpro.hawkeye.headless.device_db.HawkeyeDeviceStateDao
    public void update(HawkeyeDeviceState hawkeyeDeviceState) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfHawkeyeDeviceState.handle(hawkeyeDeviceState);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.disney.wdpro.hawkeye.headless.device_db.HawkeyeDeviceStateDao
    public List<HawkeyeDeviceState> getAll() {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from device_state", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "vid");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, MultipleAddresses.Address.ELEMENT);
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "device_token_expiration");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "device_token_needs_refresh");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "server_token_expiration");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                arrayList.add(new HawkeyeDeviceState(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow), cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2), cursorQuery.getLong(columnIndexOrThrow3), cursorQuery.getInt(columnIndexOrThrow4) != 0, cursorQuery.isNull(columnIndexOrThrow5) ? null : Long.valueOf(cursorQuery.getLong(columnIndexOrThrow5))));
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // com.disney.wdpro.hawkeye.headless.device_db.HawkeyeDeviceStateDao
    public HawkeyeDeviceState get(String str) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from device_state where vid = ?", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        HawkeyeDeviceState hawkeyeDeviceState = null;
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "vid");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, MultipleAddresses.Address.ELEMENT);
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "device_token_expiration");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "device_token_needs_refresh");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "server_token_expiration");
            if (cursorQuery.moveToFirst()) {
                hawkeyeDeviceState = new HawkeyeDeviceState(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow), cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2), cursorQuery.getLong(columnIndexOrThrow3), cursorQuery.getInt(columnIndexOrThrow4) != 0, cursorQuery.isNull(columnIndexOrThrow5) ? null : Long.valueOf(cursorQuery.getLong(columnIndexOrThrow5)));
            }
            return hawkeyeDeviceState;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }
}
