package com.disney.wdpro.locationservices.location_core.geofence.storage.room.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.f0;
import androidx.room.i;
import androidx.room.k;
import androidx.room.r0;
import androidx.room.v0;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.wdpro.locationservices.location_core.common.room.LocationCommonTypeConverters;
import com.disney.wdpro.locationservices.location_core.geofence.storage.room.entity.DisneyGeofenceEntity;
import f9.b;
import f9.c;
import f9.s;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import k9.g;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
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
                    gVar.p(1);
                } else {
                    gVar.L(1, disneyGeofenceEntity.getId());
                }
                gVar.I0(2, disneyGeofenceEntity.getLatitude());
                gVar.I0(3, disneyGeofenceEntity.getLongitude());
                gVar.I0(4, disneyGeofenceEntity.getRadius());
                String strFromListOfInt = DisneyGeofenceDao_Impl.this.__locationCommonTypeConverters.fromListOfInt(disneyGeofenceEntity.getTransitionTypes());
                if (strFromListOfInt == null) {
                    gVar.p(5);
                } else {
                    gVar.L(5, strFromListOfInt);
                }
            }
        };
        this.__deletionAdapterOfDisneyGeofenceEntity = new i<DisneyGeofenceEntity>(f0Var) { // from class: com.disney.wdpro.locationservices.location_core.geofence.storage.room.dao.DisneyGeofenceDao_Impl.2
            public String createQuery() {
                return "DELETE FROM `geofence_table` WHERE `id` = ?";
            }

            public void bind(g gVar, DisneyGeofenceEntity disneyGeofenceEntity) {
                if (disneyGeofenceEntity.getId() == null) {
                    gVar.p(1);
                } else {
                    gVar.L(1, disneyGeofenceEntity.getId());
                }
            }
        };
        this.__updateAdapterOfDisneyGeofenceEntity = new i<DisneyGeofenceEntity>(f0Var) { // from class: com.disney.wdpro.locationservices.location_core.geofence.storage.room.dao.DisneyGeofenceDao_Impl.3
            public String createQuery() {
                return "UPDATE OR ABORT `geofence_table` SET `id` = ?,`latitude` = ?,`longitude` = ?,`radius` = ?,`transition_types` = ? WHERE `id` = ?";
            }

            public void bind(g gVar, DisneyGeofenceEntity disneyGeofenceEntity) {
                if (disneyGeofenceEntity.getId() == null) {
                    gVar.p(1);
                } else {
                    gVar.L(1, disneyGeofenceEntity.getId());
                }
                gVar.I0(2, disneyGeofenceEntity.getLatitude());
                gVar.I0(3, disneyGeofenceEntity.getLongitude());
                gVar.I0(4, disneyGeofenceEntity.getRadius());
                String strFromListOfInt = DisneyGeofenceDao_Impl.this.__locationCommonTypeConverters.fromListOfInt(disneyGeofenceEntity.getTransitionTypes());
                if (strFromListOfInt == null) {
                    gVar.p(5);
                } else {
                    gVar.L(5, strFromListOfInt);
                }
                if (disneyGeofenceEntity.getId() == null) {
                    gVar.p(6);
                } else {
                    gVar.L(6, disneyGeofenceEntity.getId());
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

    @Override // com.disney.wdpro.locationservices.location_core.geofence.storage.room.dao.DisneyGeofenceDao
    public List<DisneyGeofenceEntity> getAll() {
        r0 r0VarF = r0.f("SELECT * FROM geofence_table", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorG = c.g(this.__db, r0VarF, false, (CancellationSignal) null);
        try {
            int iD = b.d(cursorG, MethodChannelParams.ID);
            int iD2 = b.d(cursorG, "latitude");
            int iD3 = b.d(cursorG, "longitude");
            int iD4 = b.d(cursorG, "radius");
            int iD5 = b.d(cursorG, "transition_types");
            ArrayList arrayList = new ArrayList(cursorG.getCount());
            while (cursorG.moveToNext()) {
                arrayList.add(new DisneyGeofenceEntity(cursorG.isNull(iD) ? null : cursorG.getString(iD), cursorG.getDouble(iD2), cursorG.getDouble(iD3), cursorG.getFloat(iD4), this.__locationCommonTypeConverters.toListOfInt(cursorG.isNull(iD5) ? null : cursorG.getString(iD5))));
            }
            return arrayList;
        } finally {
            cursorG.close();
            r0VarF.release();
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
            gVarAcquire.r();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteAll.release(gVarAcquire);
        }
    }
}
