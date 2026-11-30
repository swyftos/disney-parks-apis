package com.disney.wdpro.mblecore.data.storage;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.f0;
import androidx.room.i;
import androidx.room.k;
import androidx.room.r0;
import androidx.room.v0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import m9.b;
import m9.c;
import r9.g;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class TokenDao_Impl implements TokenDao {
    private final f0 __db;
    private final i<MbleTokenEntity> __deletionAdapterOfMbleTokenEntity;
    private final k<MbleTokenEntity> __insertionAdapterOfMbleTokenEntity;
    private final v0 __preparedStmtOfDeleteAll;
    private final i<MbleTokenEntity> __updateAdapterOfMbleTokenEntity;

    public TokenDao_Impl(f0 f0Var) {
        this.__db = f0Var;
        this.__insertionAdapterOfMbleTokenEntity = new k<MbleTokenEntity>(f0Var) { // from class: com.disney.wdpro.mblecore.data.storage.TokenDao_Impl.1
            public String createQuery() {
                return "INSERT OR REPLACE INTO `MbleTokenEntity` (`token_id`,`is_used`,`expirationTTL`,`dropTTL`) VALUES (?,?,?,?)";
            }

            public void bind(g gVar, MbleTokenEntity mbleTokenEntity) {
                if (mbleTokenEntity.getToken() == null) {
                    gVar.h(1);
                } else {
                    gVar.N(1, mbleTokenEntity.getToken());
                }
                gVar.f(2, mbleTokenEntity.isUsed() ? 1L : 0L);
                gVar.f(3, mbleTokenEntity.getExpirationTTL());
                gVar.f(4, mbleTokenEntity.getDropTTL());
            }
        };
        this.__deletionAdapterOfMbleTokenEntity = new i<MbleTokenEntity>(f0Var) { // from class: com.disney.wdpro.mblecore.data.storage.TokenDao_Impl.2
            public String createQuery() {
                return "DELETE FROM `MbleTokenEntity` WHERE `token_id` = ?";
            }

            public void bind(g gVar, MbleTokenEntity mbleTokenEntity) {
                if (mbleTokenEntity.getToken() == null) {
                    gVar.h(1);
                } else {
                    gVar.N(1, mbleTokenEntity.getToken());
                }
            }
        };
        this.__updateAdapterOfMbleTokenEntity = new i<MbleTokenEntity>(f0Var) { // from class: com.disney.wdpro.mblecore.data.storage.TokenDao_Impl.3
            public String createQuery() {
                return "UPDATE OR ABORT `MbleTokenEntity` SET `token_id` = ?,`is_used` = ?,`expirationTTL` = ?,`dropTTL` = ? WHERE `token_id` = ?";
            }

            public void bind(g gVar, MbleTokenEntity mbleTokenEntity) {
                if (mbleTokenEntity.getToken() == null) {
                    gVar.h(1);
                } else {
                    gVar.N(1, mbleTokenEntity.getToken());
                }
                gVar.f(2, mbleTokenEntity.isUsed() ? 1L : 0L);
                gVar.f(3, mbleTokenEntity.getExpirationTTL());
                gVar.f(4, mbleTokenEntity.getDropTTL());
                if (mbleTokenEntity.getToken() == null) {
                    gVar.h(5);
                } else {
                    gVar.N(5, mbleTokenEntity.getToken());
                }
            }
        };
        this.__preparedStmtOfDeleteAll = new v0(f0Var) { // from class: com.disney.wdpro.mblecore.data.storage.TokenDao_Impl.4
            public String createQuery() {
                return "DELETE FROM MbleTokenEntity";
            }
        };
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.disney.wdpro.mblecore.data.storage.TokenDao
    public void deleteAll(MbleTokenEntity... mbleTokenEntityArr) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfMbleTokenEntity.handleMultiple(mbleTokenEntityArr);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.disney.wdpro.mblecore.data.storage.TokenDao
    public void deleteOne(MbleTokenEntity mbleTokenEntity) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfMbleTokenEntity.handle(mbleTokenEntity);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.disney.wdpro.mblecore.data.storage.TokenDao
    public List<MbleTokenEntity> getAll() {
        r0 r0VarA = r0.a("SELECT * FROM MbleTokenEntity", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorH = c.h(this.__db, r0VarA, false, (CancellationSignal) null);
        try {
            int iD = b.d(cursorH, "token_id");
            int iD2 = b.d(cursorH, "is_used");
            int iD3 = b.d(cursorH, "expirationTTL");
            int iD4 = b.d(cursorH, "dropTTL");
            ArrayList arrayList = new ArrayList(cursorH.getCount());
            while (cursorH.moveToNext()) {
                arrayList.add(new MbleTokenEntity(cursorH.isNull(iD) ? null : cursorH.getString(iD), cursorH.getInt(iD2) != 0, cursorH.getLong(iD3), cursorH.getLong(iD4)));
            }
            return arrayList;
        } finally {
            cursorH.close();
            r0VarA.release();
        }
    }

    @Override // com.disney.wdpro.mblecore.data.storage.TokenDao
    public void insertAll(List<MbleTokenEntity> list) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfMbleTokenEntity.insert(list);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.disney.wdpro.mblecore.data.storage.TokenDao
    public List<MbleTokenEntity> loadAllUnusedIds() {
        r0 r0VarA = r0.a("SELECT * FROM MbleTokenEntity WHERE is_used = 0", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorH = c.h(this.__db, r0VarA, false, (CancellationSignal) null);
        try {
            int iD = b.d(cursorH, "token_id");
            int iD2 = b.d(cursorH, "is_used");
            int iD3 = b.d(cursorH, "expirationTTL");
            int iD4 = b.d(cursorH, "dropTTL");
            ArrayList arrayList = new ArrayList(cursorH.getCount());
            while (cursorH.moveToNext()) {
                arrayList.add(new MbleTokenEntity(cursorH.isNull(iD) ? null : cursorH.getString(iD), cursorH.getInt(iD2) != 0, cursorH.getLong(iD3), cursorH.getLong(iD4)));
            }
            return arrayList;
        } finally {
            cursorH.close();
            r0VarA.release();
        }
    }

    @Override // com.disney.wdpro.mblecore.data.storage.TokenDao
    public void update(MbleTokenEntity mbleTokenEntity) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfMbleTokenEntity.handle(mbleTokenEntity);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.disney.wdpro.mblecore.data.storage.TokenDao
    public void updateAll(List<MbleTokenEntity> list) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfMbleTokenEntity.handleMultiple(list);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.disney.wdpro.mblecore.data.storage.TokenDao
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
