package com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.f0;
import androidx.room.i;
import androidx.room.k;
import androidx.room.r0;
import androidx.room.v0;
import com.disney.wdpro.locationservices.location_core.common.room.LocationCommonTypeConverters;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Set;
import m9.b;
import m9.c;
import m9.s;
import r9.g;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class GuestLocationsDao_Impl implements GuestLocationsDao {
    private final f0 __db;
    private final i<GuestLocationEntity> __deletionAdapterOfGuestLocationEntity;
    private final k<GuestLocationEntity> __insertionAdapterOfGuestLocationEntity;
    private final v0 __preparedStmtOfDeleteAllGuestLocations;
    private final v0 __preparedStmtOfDeleteAllLocationsOlderThanDate;
    private final v0 __preparedStmtOfDeleteOldestItemsThatExceedRowLimit;
    private final i<GuestLocationEntity> __updateAdapterOfGuestLocationEntity;
    private final GuestLocationTypeConverters __guestLocationTypeConverters = new GuestLocationTypeConverters();
    private final LocationCommonTypeConverters __locationCommonTypeConverters = new LocationCommonTypeConverters();

    public GuestLocationsDao_Impl(f0 f0Var) {
        this.__db = f0Var;
        this.__insertionAdapterOfGuestLocationEntity = new k<GuestLocationEntity>(f0Var) { // from class: com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room.GuestLocationsDao_Impl.1
            public String createQuery() {
                return "INSERT OR REPLACE INTO `guest_location_table` (`uuid`,`guest_id`,`guest_id_type`,`accuracy_in_meters`,`altitude_in_meters`,`encrypted_coordinates`,`course_in_degrees_from_north`,`event_timestamp`,`speed_in_meters_per_second`,`gps_point_type`,`vertical_accuracy_in_meters`,`user`,`user_type`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            public void bind(g gVar, GuestLocationEntity guestLocationEntity) {
                if (guestLocationEntity.getUuid() == null) {
                    gVar.h(1);
                } else {
                    gVar.N(1, guestLocationEntity.getUuid());
                }
                if (guestLocationEntity.getGuestId() == null) {
                    gVar.h(2);
                } else {
                    gVar.N(2, guestLocationEntity.getGuestId());
                }
                String strFromGuestIDTypeData = GuestLocationsDao_Impl.this.__guestLocationTypeConverters.fromGuestIDTypeData(guestLocationEntity.getGuestIDType());
                if (strFromGuestIDTypeData == null) {
                    gVar.h(3);
                } else {
                    gVar.N(3, strFromGuestIDTypeData);
                }
                gVar.i(4, guestLocationEntity.getAccuracyInMeters());
                gVar.i(5, guestLocationEntity.getAltitudeInMeters());
                if (guestLocationEntity.getEncryptedCoordinates() == null) {
                    gVar.h(6);
                } else {
                    gVar.N(6, guestLocationEntity.getEncryptedCoordinates());
                }
                gVar.i(7, guestLocationEntity.getCourseInDegreesFromNorth());
                gVar.f(8, GuestLocationsDao_Impl.this.__locationCommonTypeConverters.toTimestamp(guestLocationEntity.getEventTimestamp()));
                gVar.i(9, guestLocationEntity.getSpeedInMetersPerSecond());
                String strFromGPSPointTypeData = GuestLocationsDao_Impl.this.__guestLocationTypeConverters.fromGPSPointTypeData(guestLocationEntity.getGpsPointType());
                if (strFromGPSPointTypeData == null) {
                    gVar.h(10);
                } else {
                    gVar.N(10, strFromGPSPointTypeData);
                }
                gVar.f(11, guestLocationEntity.getVerticalAccuracyInMeters());
                if (guestLocationEntity.getUser() == null) {
                    gVar.h(12);
                } else {
                    gVar.N(12, guestLocationEntity.getUser());
                }
                String strFromUserTypeData = GuestLocationsDao_Impl.this.__guestLocationTypeConverters.fromUserTypeData(guestLocationEntity.getUserType());
                if (strFromUserTypeData == null) {
                    gVar.h(13);
                } else {
                    gVar.N(13, strFromUserTypeData);
                }
            }
        };
        this.__deletionAdapterOfGuestLocationEntity = new i<GuestLocationEntity>(f0Var) { // from class: com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room.GuestLocationsDao_Impl.2
            public String createQuery() {
                return "DELETE FROM `guest_location_table` WHERE `uuid` = ?";
            }

            public void bind(g gVar, GuestLocationEntity guestLocationEntity) {
                if (guestLocationEntity.getUuid() == null) {
                    gVar.h(1);
                } else {
                    gVar.N(1, guestLocationEntity.getUuid());
                }
            }
        };
        this.__updateAdapterOfGuestLocationEntity = new i<GuestLocationEntity>(f0Var) { // from class: com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room.GuestLocationsDao_Impl.3
            public String createQuery() {
                return "UPDATE OR ABORT `guest_location_table` SET `uuid` = ?,`guest_id` = ?,`guest_id_type` = ?,`accuracy_in_meters` = ?,`altitude_in_meters` = ?,`encrypted_coordinates` = ?,`course_in_degrees_from_north` = ?,`event_timestamp` = ?,`speed_in_meters_per_second` = ?,`gps_point_type` = ?,`vertical_accuracy_in_meters` = ?,`user` = ?,`user_type` = ? WHERE `uuid` = ?";
            }

            public void bind(g gVar, GuestLocationEntity guestLocationEntity) {
                if (guestLocationEntity.getUuid() == null) {
                    gVar.h(1);
                } else {
                    gVar.N(1, guestLocationEntity.getUuid());
                }
                if (guestLocationEntity.getGuestId() == null) {
                    gVar.h(2);
                } else {
                    gVar.N(2, guestLocationEntity.getGuestId());
                }
                String strFromGuestIDTypeData = GuestLocationsDao_Impl.this.__guestLocationTypeConverters.fromGuestIDTypeData(guestLocationEntity.getGuestIDType());
                if (strFromGuestIDTypeData == null) {
                    gVar.h(3);
                } else {
                    gVar.N(3, strFromGuestIDTypeData);
                }
                gVar.i(4, guestLocationEntity.getAccuracyInMeters());
                gVar.i(5, guestLocationEntity.getAltitudeInMeters());
                if (guestLocationEntity.getEncryptedCoordinates() == null) {
                    gVar.h(6);
                } else {
                    gVar.N(6, guestLocationEntity.getEncryptedCoordinates());
                }
                gVar.i(7, guestLocationEntity.getCourseInDegreesFromNorth());
                gVar.f(8, GuestLocationsDao_Impl.this.__locationCommonTypeConverters.toTimestamp(guestLocationEntity.getEventTimestamp()));
                gVar.i(9, guestLocationEntity.getSpeedInMetersPerSecond());
                String strFromGPSPointTypeData = GuestLocationsDao_Impl.this.__guestLocationTypeConverters.fromGPSPointTypeData(guestLocationEntity.getGpsPointType());
                if (strFromGPSPointTypeData == null) {
                    gVar.h(10);
                } else {
                    gVar.N(10, strFromGPSPointTypeData);
                }
                gVar.f(11, guestLocationEntity.getVerticalAccuracyInMeters());
                if (guestLocationEntity.getUser() == null) {
                    gVar.h(12);
                } else {
                    gVar.N(12, guestLocationEntity.getUser());
                }
                String strFromUserTypeData = GuestLocationsDao_Impl.this.__guestLocationTypeConverters.fromUserTypeData(guestLocationEntity.getUserType());
                if (strFromUserTypeData == null) {
                    gVar.h(13);
                } else {
                    gVar.N(13, strFromUserTypeData);
                }
                if (guestLocationEntity.getUuid() == null) {
                    gVar.h(14);
                } else {
                    gVar.N(14, guestLocationEntity.getUuid());
                }
            }
        };
        this.__preparedStmtOfDeleteAllGuestLocations = new v0(f0Var) { // from class: com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room.GuestLocationsDao_Impl.4
            public String createQuery() {
                return "DELETE FROM guest_location_table";
            }
        };
        this.__preparedStmtOfDeleteAllLocationsOlderThanDate = new v0(f0Var) { // from class: com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room.GuestLocationsDao_Impl.5
            public String createQuery() {
                return "DELETE FROM guest_location_table where event_timestamp < ?";
            }
        };
        this.__preparedStmtOfDeleteOldestItemsThatExceedRowLimit = new v0(f0Var) { // from class: com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room.GuestLocationsDao_Impl.6
            public String createQuery() {
                return "DELETE FROM guest_location_table where uuid NOT IN (SELECT uuid FROM guest_location_table ORDER by event_timestamp DESC LIMIT ?)";
            }
        };
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room.GuestLocationsDao
    public void deleteAllGuestLocations() {
        this.__db.assertNotSuspendingTransaction();
        g gVarAcquire = this.__preparedStmtOfDeleteAllGuestLocations.acquire();
        this.__db.beginTransaction();
        try {
            gVarAcquire.v();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteAllGuestLocations.release(gVarAcquire);
        }
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room.GuestLocationsDao
    public void deleteAllLocationsOlderThanDate(Date date) {
        this.__db.assertNotSuspendingTransaction();
        g gVarAcquire = this.__preparedStmtOfDeleteAllLocationsOlderThanDate.acquire();
        gVarAcquire.f(1, this.__locationCommonTypeConverters.toTimestamp(date));
        this.__db.beginTransaction();
        try {
            gVarAcquire.v();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteAllLocationsOlderThanDate.release(gVarAcquire);
        }
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room.GuestLocationsDao
    public void deleteGuestLocation(GuestLocationEntity guestLocationEntity) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfGuestLocationEntity.handle(guestLocationEntity);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room.GuestLocationsDao
    public void deleteLocationsByIds(Set<String> set) {
        this.__db.assertNotSuspendingTransaction();
        StringBuilder sbB = s.b();
        sbB.append("DELETE FROM guest_location_table where uuid in (");
        s.a(sbB, set.size());
        sbB.append(")");
        g gVarCompileStatement = this.__db.compileStatement(sbB.toString());
        int i = 1;
        for (String str : set) {
            if (str == null) {
                gVarCompileStatement.h(i);
            } else {
                gVarCompileStatement.N(i, str);
            }
            i++;
        }
        this.__db.beginTransaction();
        try {
            gVarCompileStatement.v();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room.GuestLocationsDao
    public void deleteOldestItemsThatExceedRowLimit(int i) {
        this.__db.assertNotSuspendingTransaction();
        g gVarAcquire = this.__preparedStmtOfDeleteOldestItemsThatExceedRowLimit.acquire();
        gVarAcquire.f(1, i);
        this.__db.beginTransaction();
        try {
            gVarAcquire.v();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteOldestItemsThatExceedRowLimit.release(gVarAcquire);
        }
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room.GuestLocationsDao
    public List<GuestLocationEntity> getAllGuestLocations() throws Throwable {
        r0 r0Var;
        Cursor cursor;
        r0 r0VarA = r0.a("SELECT * FROM guest_location_table ORDER by event_timestamp", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorH = c.h(this.__db, r0VarA, false, (CancellationSignal) null);
        try {
            int iD = b.d(cursorH, "uuid");
            int iD2 = b.d(cursorH, "guest_id");
            int iD3 = b.d(cursorH, "guest_id_type");
            int iD4 = b.d(cursorH, "accuracy_in_meters");
            int iD5 = b.d(cursorH, "altitude_in_meters");
            int iD6 = b.d(cursorH, "encrypted_coordinates");
            int iD7 = b.d(cursorH, "course_in_degrees_from_north");
            int iD8 = b.d(cursorH, "event_timestamp");
            int iD9 = b.d(cursorH, "speed_in_meters_per_second");
            int iD10 = b.d(cursorH, "gps_point_type");
            int iD11 = b.d(cursorH, "vertical_accuracy_in_meters");
            int iD12 = b.d(cursorH, "user");
            r0Var = r0VarA;
            try {
                int iD13 = b.d(cursorH, "user_type");
                ArrayList arrayList = new ArrayList(cursorH.getCount());
                while (cursorH.moveToNext()) {
                    String string = cursorH.isNull(iD) ? null : cursorH.getString(iD);
                    int i = iD;
                    int i2 = iD13;
                    cursor = cursorH;
                    try {
                        arrayList.add(new GuestLocationEntity(string, cursorH.isNull(iD2) ? null : cursorH.getString(iD2), this.__guestLocationTypeConverters.toGuestIDTypeData(cursorH.isNull(iD3) ? null : cursorH.getString(iD3)), cursorH.getFloat(iD4), cursorH.getFloat(iD5), cursorH.isNull(iD6) ? null : cursorH.getString(iD6), cursorH.getFloat(iD7), this.__locationCommonTypeConverters.fromTimestamp(Long.valueOf(cursorH.getLong(iD8))), cursorH.getFloat(iD9), this.__guestLocationTypeConverters.toGPSPointTypeData(cursorH.isNull(iD10) ? null : cursorH.getString(iD10)), cursorH.getInt(iD11), cursorH.isNull(iD12) ? null : cursorH.getString(iD12), this.__guestLocationTypeConverters.toUserTypeData(cursorH.isNull(i2) ? null : cursorH.getString(i2))));
                        cursorH = cursor;
                        iD13 = i2;
                        iD = i;
                    } catch (Throwable th) {
                        th = th;
                        cursor.close();
                        r0Var.release();
                        throw th;
                    }
                }
                cursorH.close();
                r0Var.release();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursor = cursorH;
                cursor.close();
                r0Var.release();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            r0Var = r0VarA;
        }
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room.GuestLocationsDao
    public List<GuestLocationEntity> getAllGuestLocationsLimitBy(int i) throws Throwable {
        r0 r0Var;
        Cursor cursor;
        r0 r0VarA = r0.a("SELECT * FROM guest_location_table ORDER by event_timestamp LIMIT ?", 1);
        r0VarA.f(1, i);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorH = c.h(this.__db, r0VarA, false, (CancellationSignal) null);
        try {
            int iD = b.d(cursorH, "uuid");
            int iD2 = b.d(cursorH, "guest_id");
            int iD3 = b.d(cursorH, "guest_id_type");
            int iD4 = b.d(cursorH, "accuracy_in_meters");
            int iD5 = b.d(cursorH, "altitude_in_meters");
            int iD6 = b.d(cursorH, "encrypted_coordinates");
            int iD7 = b.d(cursorH, "course_in_degrees_from_north");
            int iD8 = b.d(cursorH, "event_timestamp");
            int iD9 = b.d(cursorH, "speed_in_meters_per_second");
            int iD10 = b.d(cursorH, "gps_point_type");
            int iD11 = b.d(cursorH, "vertical_accuracy_in_meters");
            int iD12 = b.d(cursorH, "user");
            r0Var = r0VarA;
            try {
                int iD13 = b.d(cursorH, "user_type");
                ArrayList arrayList = new ArrayList(cursorH.getCount());
                while (cursorH.moveToNext()) {
                    String string = cursorH.isNull(iD) ? null : cursorH.getString(iD);
                    int i2 = iD;
                    int i3 = iD13;
                    cursor = cursorH;
                    try {
                        arrayList.add(new GuestLocationEntity(string, cursorH.isNull(iD2) ? null : cursorH.getString(iD2), this.__guestLocationTypeConverters.toGuestIDTypeData(cursorH.isNull(iD3) ? null : cursorH.getString(iD3)), cursorH.getFloat(iD4), cursorH.getFloat(iD5), cursorH.isNull(iD6) ? null : cursorH.getString(iD6), cursorH.getFloat(iD7), this.__locationCommonTypeConverters.fromTimestamp(Long.valueOf(cursorH.getLong(iD8))), cursorH.getFloat(iD9), this.__guestLocationTypeConverters.toGPSPointTypeData(cursorH.isNull(iD10) ? null : cursorH.getString(iD10)), cursorH.getInt(iD11), cursorH.isNull(iD12) ? null : cursorH.getString(iD12), this.__guestLocationTypeConverters.toUserTypeData(cursorH.isNull(i3) ? null : cursorH.getString(i3))));
                        cursorH = cursor;
                        iD13 = i3;
                        iD = i2;
                    } catch (Throwable th) {
                        th = th;
                        cursor.close();
                        r0Var.release();
                        throw th;
                    }
                }
                cursorH.close();
                r0Var.release();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursor = cursorH;
                cursor.close();
                r0Var.release();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            r0Var = r0VarA;
        }
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room.GuestLocationsDao
    public void insertAllGuestLocations(List<GuestLocationEntity> list) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfGuestLocationEntity.insert(list);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room.GuestLocationsDao
    public void updateAllGuestLocations(List<GuestLocationEntity> list) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfGuestLocationEntity.handleMultiple(list);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room.GuestLocationsDao
    public void updateGuestLocation(GuestLocationEntity guestLocationEntity) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfGuestLocationEntity.handle(guestLocationEntity);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }
}
