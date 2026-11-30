package com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.f0;
import androidx.room.i;
import androidx.room.k;
import androidx.room.r0;
import androidx.room.v0;
import com.disney.wdpro.locationservices.location_core.common.room.LocationCommonTypeConverters;
import f9.b;
import f9.c;
import f9.s;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Set;
import k9.g;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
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
                    gVar.p(1);
                } else {
                    gVar.L(1, guestLocationEntity.getUuid());
                }
                if (guestLocationEntity.getGuestId() == null) {
                    gVar.p(2);
                } else {
                    gVar.L(2, guestLocationEntity.getGuestId());
                }
                String strFromGuestIDTypeData = GuestLocationsDao_Impl.this.__guestLocationTypeConverters.fromGuestIDTypeData(guestLocationEntity.getGuestIDType());
                if (strFromGuestIDTypeData == null) {
                    gVar.p(3);
                } else {
                    gVar.L(3, strFromGuestIDTypeData);
                }
                gVar.I0(4, guestLocationEntity.getAccuracyInMeters());
                gVar.I0(5, guestLocationEntity.getAltitudeInMeters());
                if (guestLocationEntity.getEncryptedCoordinates() == null) {
                    gVar.p(6);
                } else {
                    gVar.L(6, guestLocationEntity.getEncryptedCoordinates());
                }
                gVar.I0(7, guestLocationEntity.getCourseInDegreesFromNorth());
                gVar.d(8, GuestLocationsDao_Impl.this.__locationCommonTypeConverters.toTimestamp(guestLocationEntity.getEventTimestamp()));
                gVar.I0(9, guestLocationEntity.getSpeedInMetersPerSecond());
                String strFromGPSPointTypeData = GuestLocationsDao_Impl.this.__guestLocationTypeConverters.fromGPSPointTypeData(guestLocationEntity.getGpsPointType());
                if (strFromGPSPointTypeData == null) {
                    gVar.p(10);
                } else {
                    gVar.L(10, strFromGPSPointTypeData);
                }
                gVar.d(11, guestLocationEntity.getVerticalAccuracyInMeters());
                if (guestLocationEntity.getUser() == null) {
                    gVar.p(12);
                } else {
                    gVar.L(12, guestLocationEntity.getUser());
                }
                String strFromUserTypeData = GuestLocationsDao_Impl.this.__guestLocationTypeConverters.fromUserTypeData(guestLocationEntity.getUserType());
                if (strFromUserTypeData == null) {
                    gVar.p(13);
                } else {
                    gVar.L(13, strFromUserTypeData);
                }
            }
        };
        this.__deletionAdapterOfGuestLocationEntity = new i<GuestLocationEntity>(f0Var) { // from class: com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room.GuestLocationsDao_Impl.2
            public String createQuery() {
                return "DELETE FROM `guest_location_table` WHERE `uuid` = ?";
            }

            public void bind(g gVar, GuestLocationEntity guestLocationEntity) {
                if (guestLocationEntity.getUuid() == null) {
                    gVar.p(1);
                } else {
                    gVar.L(1, guestLocationEntity.getUuid());
                }
            }
        };
        this.__updateAdapterOfGuestLocationEntity = new i<GuestLocationEntity>(f0Var) { // from class: com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room.GuestLocationsDao_Impl.3
            public String createQuery() {
                return "UPDATE OR ABORT `guest_location_table` SET `uuid` = ?,`guest_id` = ?,`guest_id_type` = ?,`accuracy_in_meters` = ?,`altitude_in_meters` = ?,`encrypted_coordinates` = ?,`course_in_degrees_from_north` = ?,`event_timestamp` = ?,`speed_in_meters_per_second` = ?,`gps_point_type` = ?,`vertical_accuracy_in_meters` = ?,`user` = ?,`user_type` = ? WHERE `uuid` = ?";
            }

            public void bind(g gVar, GuestLocationEntity guestLocationEntity) {
                if (guestLocationEntity.getUuid() == null) {
                    gVar.p(1);
                } else {
                    gVar.L(1, guestLocationEntity.getUuid());
                }
                if (guestLocationEntity.getGuestId() == null) {
                    gVar.p(2);
                } else {
                    gVar.L(2, guestLocationEntity.getGuestId());
                }
                String strFromGuestIDTypeData = GuestLocationsDao_Impl.this.__guestLocationTypeConverters.fromGuestIDTypeData(guestLocationEntity.getGuestIDType());
                if (strFromGuestIDTypeData == null) {
                    gVar.p(3);
                } else {
                    gVar.L(3, strFromGuestIDTypeData);
                }
                gVar.I0(4, guestLocationEntity.getAccuracyInMeters());
                gVar.I0(5, guestLocationEntity.getAltitudeInMeters());
                if (guestLocationEntity.getEncryptedCoordinates() == null) {
                    gVar.p(6);
                } else {
                    gVar.L(6, guestLocationEntity.getEncryptedCoordinates());
                }
                gVar.I0(7, guestLocationEntity.getCourseInDegreesFromNorth());
                gVar.d(8, GuestLocationsDao_Impl.this.__locationCommonTypeConverters.toTimestamp(guestLocationEntity.getEventTimestamp()));
                gVar.I0(9, guestLocationEntity.getSpeedInMetersPerSecond());
                String strFromGPSPointTypeData = GuestLocationsDao_Impl.this.__guestLocationTypeConverters.fromGPSPointTypeData(guestLocationEntity.getGpsPointType());
                if (strFromGPSPointTypeData == null) {
                    gVar.p(10);
                } else {
                    gVar.L(10, strFromGPSPointTypeData);
                }
                gVar.d(11, guestLocationEntity.getVerticalAccuracyInMeters());
                if (guestLocationEntity.getUser() == null) {
                    gVar.p(12);
                } else {
                    gVar.L(12, guestLocationEntity.getUser());
                }
                String strFromUserTypeData = GuestLocationsDao_Impl.this.__guestLocationTypeConverters.fromUserTypeData(guestLocationEntity.getUserType());
                if (strFromUserTypeData == null) {
                    gVar.p(13);
                } else {
                    gVar.L(13, strFromUserTypeData);
                }
                if (guestLocationEntity.getUuid() == null) {
                    gVar.p(14);
                } else {
                    gVar.L(14, guestLocationEntity.getUuid());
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
            gVarAcquire.r();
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
        gVarAcquire.d(1, this.__locationCommonTypeConverters.toTimestamp(date));
        this.__db.beginTransaction();
        try {
            gVarAcquire.r();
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
                gVarCompileStatement.p(i);
            } else {
                gVarCompileStatement.L(i, str);
            }
            i++;
        }
        this.__db.beginTransaction();
        try {
            gVarCompileStatement.r();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room.GuestLocationsDao
    public void deleteOldestItemsThatExceedRowLimit(int i) {
        this.__db.assertNotSuspendingTransaction();
        g gVarAcquire = this.__preparedStmtOfDeleteOldestItemsThatExceedRowLimit.acquire();
        gVarAcquire.d(1, i);
        this.__db.beginTransaction();
        try {
            gVarAcquire.r();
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
        r0 r0VarF = r0.f("SELECT * FROM guest_location_table ORDER by event_timestamp", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorG = c.g(this.__db, r0VarF, false, (CancellationSignal) null);
        try {
            int iD = b.d(cursorG, "uuid");
            int iD2 = b.d(cursorG, "guest_id");
            int iD3 = b.d(cursorG, "guest_id_type");
            int iD4 = b.d(cursorG, "accuracy_in_meters");
            int iD5 = b.d(cursorG, "altitude_in_meters");
            int iD6 = b.d(cursorG, "encrypted_coordinates");
            int iD7 = b.d(cursorG, "course_in_degrees_from_north");
            int iD8 = b.d(cursorG, "event_timestamp");
            int iD9 = b.d(cursorG, "speed_in_meters_per_second");
            int iD10 = b.d(cursorG, "gps_point_type");
            int iD11 = b.d(cursorG, "vertical_accuracy_in_meters");
            int iD12 = b.d(cursorG, "user");
            r0Var = r0VarF;
            try {
                int iD13 = b.d(cursorG, "user_type");
                ArrayList arrayList = new ArrayList(cursorG.getCount());
                while (cursorG.moveToNext()) {
                    String string = cursorG.isNull(iD) ? null : cursorG.getString(iD);
                    int i = iD;
                    int i2 = iD13;
                    cursor = cursorG;
                    try {
                        arrayList.add(new GuestLocationEntity(string, cursorG.isNull(iD2) ? null : cursorG.getString(iD2), this.__guestLocationTypeConverters.toGuestIDTypeData(cursorG.isNull(iD3) ? null : cursorG.getString(iD3)), cursorG.getFloat(iD4), cursorG.getFloat(iD5), cursorG.isNull(iD6) ? null : cursorG.getString(iD6), cursorG.getFloat(iD7), this.__locationCommonTypeConverters.fromTimestamp(Long.valueOf(cursorG.getLong(iD8))), cursorG.getFloat(iD9), this.__guestLocationTypeConverters.toGPSPointTypeData(cursorG.isNull(iD10) ? null : cursorG.getString(iD10)), cursorG.getInt(iD11), cursorG.isNull(iD12) ? null : cursorG.getString(iD12), this.__guestLocationTypeConverters.toUserTypeData(cursorG.isNull(i2) ? null : cursorG.getString(i2))));
                        cursorG = cursor;
                        iD13 = i2;
                        iD = i;
                    } catch (Throwable th) {
                        th = th;
                        cursor.close();
                        r0Var.release();
                        throw th;
                    }
                }
                cursorG.close();
                r0Var.release();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursor = cursorG;
                cursor.close();
                r0Var.release();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            r0Var = r0VarF;
        }
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room.GuestLocationsDao
    public List<GuestLocationEntity> getAllGuestLocationsLimitBy(int i) throws Throwable {
        r0 r0Var;
        Cursor cursor;
        r0 r0VarF = r0.f("SELECT * FROM guest_location_table ORDER by event_timestamp LIMIT ?", 1);
        r0VarF.d(1, i);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorG = c.g(this.__db, r0VarF, false, (CancellationSignal) null);
        try {
            int iD = b.d(cursorG, "uuid");
            int iD2 = b.d(cursorG, "guest_id");
            int iD3 = b.d(cursorG, "guest_id_type");
            int iD4 = b.d(cursorG, "accuracy_in_meters");
            int iD5 = b.d(cursorG, "altitude_in_meters");
            int iD6 = b.d(cursorG, "encrypted_coordinates");
            int iD7 = b.d(cursorG, "course_in_degrees_from_north");
            int iD8 = b.d(cursorG, "event_timestamp");
            int iD9 = b.d(cursorG, "speed_in_meters_per_second");
            int iD10 = b.d(cursorG, "gps_point_type");
            int iD11 = b.d(cursorG, "vertical_accuracy_in_meters");
            int iD12 = b.d(cursorG, "user");
            r0Var = r0VarF;
            try {
                int iD13 = b.d(cursorG, "user_type");
                ArrayList arrayList = new ArrayList(cursorG.getCount());
                while (cursorG.moveToNext()) {
                    String string = cursorG.isNull(iD) ? null : cursorG.getString(iD);
                    int i2 = iD;
                    int i3 = iD13;
                    cursor = cursorG;
                    try {
                        arrayList.add(new GuestLocationEntity(string, cursorG.isNull(iD2) ? null : cursorG.getString(iD2), this.__guestLocationTypeConverters.toGuestIDTypeData(cursorG.isNull(iD3) ? null : cursorG.getString(iD3)), cursorG.getFloat(iD4), cursorG.getFloat(iD5), cursorG.isNull(iD6) ? null : cursorG.getString(iD6), cursorG.getFloat(iD7), this.__locationCommonTypeConverters.fromTimestamp(Long.valueOf(cursorG.getLong(iD8))), cursorG.getFloat(iD9), this.__guestLocationTypeConverters.toGPSPointTypeData(cursorG.isNull(iD10) ? null : cursorG.getString(iD10)), cursorG.getInt(iD11), cursorG.isNull(iD12) ? null : cursorG.getString(iD12), this.__guestLocationTypeConverters.toUserTypeData(cursorG.isNull(i3) ? null : cursorG.getString(i3))));
                        cursorG = cursor;
                        iD13 = i3;
                        iD = i2;
                    } catch (Throwable th) {
                        th = th;
                        cursor.close();
                        r0Var.release();
                        throw th;
                    }
                }
                cursorG.close();
                r0Var.release();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursor = cursorG;
                cursor.close();
                r0Var.release();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            r0Var = r0VarF;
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
