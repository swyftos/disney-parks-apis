package com.disney.wdpro.hawkeye.headless.device_db.handshake;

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
public final class HawkeyeDeviceHandshakeInformationDAO_Impl implements HawkeyeDeviceHandshakeInformationDAO {
    private final RoomDatabase __db;
    private final EntityDeletionOrUpdateAdapter<HawkeyeDeviceHandshakeInformation> __deletionAdapterOfHawkeyeDeviceHandshakeInformation;
    private final EntityInsertionAdapter<HawkeyeDeviceHandshakeInformation> __insertionAdapterOfHawkeyeDeviceHandshakeInformation;

    public HawkeyeDeviceHandshakeInformationDAO_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
        this.__insertionAdapterOfHawkeyeDeviceHandshakeInformation = new EntityInsertionAdapter<HawkeyeDeviceHandshakeInformation>(roomDatabase) { // from class: com.disney.wdpro.hawkeye.headless.device_db.handshake.HawkeyeDeviceHandshakeInformationDAO_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR REPLACE INTO `handshake_info` (`address`,`vid`,`endpoint_id`,`mtu`,`max_transaction_size`) VALUES (?,?,?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, HawkeyeDeviceHandshakeInformation hawkeyeDeviceHandshakeInformation) {
                if (hawkeyeDeviceHandshakeInformation.getPhysicalAddress() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, hawkeyeDeviceHandshakeInformation.getPhysicalAddress());
                }
                if (hawkeyeDeviceHandshakeInformation.getVid() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, hawkeyeDeviceHandshakeInformation.getVid());
                }
                if (hawkeyeDeviceHandshakeInformation.getEndpointId() == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, hawkeyeDeviceHandshakeInformation.getEndpointId());
                }
                supportSQLiteStatement.bindLong(4, hawkeyeDeviceHandshakeInformation.getMtu());
                supportSQLiteStatement.bindLong(5, hawkeyeDeviceHandshakeInformation.getMaxTransactionalSize());
            }
        };
        this.__deletionAdapterOfHawkeyeDeviceHandshakeInformation = new EntityDeletionOrUpdateAdapter<HawkeyeDeviceHandshakeInformation>(roomDatabase) { // from class: com.disney.wdpro.hawkeye.headless.device_db.handshake.HawkeyeDeviceHandshakeInformationDAO_Impl.2
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM `handshake_info` WHERE `vid` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, HawkeyeDeviceHandshakeInformation hawkeyeDeviceHandshakeInformation) {
                if (hawkeyeDeviceHandshakeInformation.getVid() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, hawkeyeDeviceHandshakeInformation.getVid());
                }
            }
        };
    }

    @Override // com.disney.wdpro.hawkeye.headless.device_db.handshake.HawkeyeDeviceHandshakeInformationDAO
    public void insert(HawkeyeDeviceHandshakeInformation hawkeyeDeviceHandshakeInformation) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfHawkeyeDeviceHandshakeInformation.insert(hawkeyeDeviceHandshakeInformation);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.disney.wdpro.hawkeye.headless.device_db.handshake.HawkeyeDeviceHandshakeInformationDAO
    public List<HawkeyeDeviceHandshakeInformation> getWithLast4OfVid(String str) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from handshake_info where vid like '%' || ?", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, MultipleAddresses.Address.ELEMENT);
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "vid");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "endpoint_id");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "mtu");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "max_transaction_size");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                arrayList.add(new HawkeyeDeviceHandshakeInformation(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow), cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2), cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3), cursorQuery.getInt(columnIndexOrThrow4), cursorQuery.getInt(columnIndexOrThrow5)));
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }
}
