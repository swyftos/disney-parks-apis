package com.disney.wdpro.locationservices.location_core.geofence.storage.room.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.f0;
import androidx.room.i;
import androidx.room.k;
import androidx.room.r0;
import androidx.room.v0;
import com.disney.wdpro.locationservices.location_core.common.room.LocationCommonTypeConverters;
import com.disney.wdpro.locationservices.location_core.geofence.storage.room.entity.DisneyGeofenceEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import m9.b;
import m9.c;
import m9.s;
import r9.g;

/* JADX INFO: loaded from: classes5.dex */
public final class DisneyGeofenceDao_Impl implements DisneyGeofenceDao {
    private final f0 __db;
    private final i<DisneyGeofenceEntity> __deletionAdapterOfDisneyGeofenceEntity;
    private final k<DisneyGeofenceEntity> __insertionAdapterOfDisneyGeofenceEntity;
    private final LocationCommonTypeConverters __locationCommonTypeConverters = new LocationCommonTypeConverters();
    private final v0 __preparedStmtOfDeleteAll;
    private final i<DisneyGeofenceEntity> __updateAdapterOfDisneyGeofenceEntity;

    public DisneyGeofenceDao_Impl(f0 f0Var) {
        this.__db = f0Var;
        this.__insertionAdapterOfDisneyGeofenceEntity = new k<DisneyGeofenceEntity>(f0Var) { // from class: com.disney.wdpro.locationservices.location_core.geofence.storage.room.dao.DisneyGeofenceDao_Impl.1
            public String createQuery() {
                return "INSERT OR REPLACE INTO `geofence_table` (`id`,`latitude`,`longitude`,`radius`,`transition_types`) VALUES (?,?,?,?,?)";
            }

            public void bind(g gVar, DisneyGeofenceEntity disneyGeofenceEntity) {
                if (disneyGeofenceEntity.getId() == null) {
                    gVar.h(1);
                } else {
                    gVar.P(1, disneyGeofenceEntity.getId());
                }
                gVar.i(2, disneyGeofenceEntity.getLatitude());
                gVar.i(3, disneyGeofenceEntity.getLongitude());
                gVar.i(4, disneyGeofenceEntity.getRadius());
                String strFromListOfInt = DisneyGeofenceDao_Impl.this.__locationCommonTypeConverters.fromListOfInt(disneyGeofenceEntity.getTransitionTypes());
                if (strFromListOfInt == null) {
                    gVar.h(5);
                } else {
                    gVar.P(5, strFromListOfInt);
                }
            }
        };
        this.__deletionAdapterOfDisneyGeofenceEntity = new i<DisneyGeofenceEntity>(f0Var) { // from class: com.disney.wdpro.locationservices.location_core.geofence.storage.room.dao.DisneyGeofenceDao_Impl.2
            public String createQuery() {
                return "DELETE FROM `geofence_table` WHERE `id` = ?";
            }

            public void bind(g gVar, DisneyGeofenceEntity disneyGeofenceEntity) {
                if (disneyGeofenceEntity.getId() == null) {
                    gVar.h(1);
                } else {
                    gVar.P(1, disneyGeofenceEntity.getId());
                }
            }
        };
        this.__updateAdapterOfDisneyGeofenceEntity = new i<DisneyGeofenceEntity>(f0Var) { // from class: com.disney.wdpro.locationservices.location_core.geofence.storage.room.dao.DisneyGeofenceDao_Impl.3
            public String createQuery() {
                return "UPDATE OR ABORT `geofence_table` SET `id` = ?,`latitude` = ?,`longitude` = ?,`radius` = ?,`transition_types` = ? WHERE `id` = ?";
            }

            public void bind(g gVar, DisneyGeofenceEntity disneyGeofenceEntity) {
                if (disneyGeofenceEntity.getId() == null) {
                    gVar.h(1);
                } else {
                    gVar.P(1, disneyGeofenceEntity.getId());
                }
                gVar.i(2, disneyGeofenceEntity.getLatitude());
                gVar.i(3, disneyGeofenceEntity.getLongitude());
                gVar.i(4, disneyGeofenceEntity.getRadius());
                String strFromListOfInt = DisneyGeofenceDao_Impl.this.__locationCommonTypeConverters.fromListOfInt(disneyGeofenceEntity.getTransitionTypes());
                if (strFromListOfInt == null) {
                    gVar.h(5);
                } else {
                    gVar.P(5, strFromListOfInt);
                }
                if (disneyGeofenceEntity.getId() == null) {
                    gVar.h(6);
                } else {
                    gVar.P(6, disneyGeofenceEntity.getId());
                }
            }
        };
        this.__preparedStmtOfDeleteAll = new v0(f0Var) { // from class: com.disney.wdpro.locationservices.location_core.geofence.storage.room.dao.DisneyGeofenceDao_Impl.4
            public String createQuery() {
                return "DELETE FROM geofence_table";
            }
        };
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.disney.wdpro.locationservices.location_core.geofence.storage.room.dao.DisneyGeofenceDao
    public void delete(DisneyGeofenceEntity disneyGeofenceEntity) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfDisneyGeofenceEntity.handle(disneyGeofenceEntity);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.disney.wdpro.locationservices.location_core.geofence.storage.room.dao.DisneyGeofenceDao
    public void deleteAll(List<DisneyGeofenceEntity> list) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfDisneyGeofenceEntity.handleMultiple(list);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.disney.wdpro.locationservices.location_core.geofence.storage.room.dao.DisneyGeofenceDao
    public void deleteByIds(List<String> list) {
        this.__db.assertNotSuspendingTransaction();
        StringBuilder sbB = s.b();
        sbB.append("DELETE FROM geofence_table where id in (");
        s.a(sbB, list.size());
        sbB.append(")");
        g gVarCompileStatement = this.__db.compileStatement(sbB.toString());
        int i = 1;
        for (String str : list) {
            if (str == null) {
                gVarCompileStatement.h(i);
            } else {
                gVarCompileStatement.P(i, str);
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

    @Override // com.disney.wdpro.locationservices.location_core.geofence.storage.room.dao.DisneyGeofenceDao
    public List<DisneyGeofenceEntity> getAll() {
        r0 r0VarA = r0.a("SELECT * FROM geofence_table", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorI = c.i(this.__db, r0VarA, false, (CancellationSignal) null);
        try {
            int iD = b.d(cursorI, "id");
            int iD2 = b.d(cursorI, "latitude");
            int iD3 = b.d(cursorI, "longitude");
            int iD4 = b.d(cursorI, "radius");
            int iD5 = b.d(cursorI, "transition_types");
            ArrayList arrayList = new ArrayList(cursorI.getCount());
            while (cursorI.moveToNext()) {
                arrayList.add(new DisneyGeofenceEntity(cursorI.isNull(iD) ? null : cursorI.getString(iD), cursorI.getDouble(iD2), cursorI.getDouble(iD3), cursorI.getFloat(iD4), this.__locationCommonTypeConverters.toListOfInt(cursorI.isNull(iD5) ? null : cursorI.getString(iD5))));
            }
            return arrayList;
        } finally {
            cursorI.close();
            r0VarA.release();
        }
    }

    @Override // com.disney.wdpro.locationservices.location_core.geofence.storage.room.dao.DisneyGeofenceDao
    public void insertAll(List<DisneyGeofenceEntity> list) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfDisneyGeofenceEntity.insert(list);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.disney.wdpro.locationservices.location_core.geofence.storage.room.dao.DisneyGeofenceDao
    public void update(DisneyGeofenceEntity disneyGeofenceEntity) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfDisneyGeofenceEntity.handle(disneyGeofenceEntity);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.disney.wdpro.locationservices.location_core.geofence.storage.room.dao.DisneyGeofenceDao
    public void updateAll(List<DisneyGeofenceEntity> list) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfDisneyGeofenceEntity.handleMultiple(list);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.disney.wdpro.locationservices.location_core.geofence.storage.room.dao.DisneyGeofenceDao
    public void upsert(List<DisneyGeofenceEntity> list) {
        this.__db.beginTransaction();
        try {
            super.upsert(list);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.disney.wdpro.locationservices.location_core.geofence.storage.room.dao.DisneyGeofenceDao
    public void deleteAll() {
        this.__db.assertNotSuspendingTransaction();
        g gVarAcquire = this.__preparedStmtOfDeleteAll.acquire();
        this.__db.beginTransaction();
        try {
            gVarAcquire.v();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteAll.release(gVarAcquire);
        }
    }
}
