package com.disney.wdpro.hawkeye.headless.device_db;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.f0;
import androidx.room.i;
import androidx.room.k;
import androidx.room.r0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import r9.g;

/* JADX INFO: loaded from: classes33.dex */
public final class c implements com.disney.wdpro.hawkeye.headless.device_db.b {
    private final f0 __db;
    private final i<HawkeyeDeviceState> __deletionAdapterOfHawkeyeDeviceState;
    private final k<HawkeyeDeviceState> __insertionAdapterOfHawkeyeDeviceState;
    private final i<HawkeyeDeviceState> __updateAdapterOfHawkeyeDeviceState;

    class a extends k<HawkeyeDeviceState> {
        a(f0 f0Var) {
            super(f0Var);
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(g gVar, HawkeyeDeviceState hawkeyeDeviceState) {
            if (hawkeyeDeviceState.getVid() == null) {
                gVar.h(1);
            } else {
                gVar.P(1, hawkeyeDeviceState.getVid());
            }
            if (hawkeyeDeviceState.getDeviceAddress() == null) {
                gVar.h(2);
            } else {
                gVar.P(2, hawkeyeDeviceState.getDeviceAddress());
            }
            gVar.f(3, hawkeyeDeviceState.getDeviceTokenExpirationTimestamp());
            gVar.f(4, hawkeyeDeviceState.getTokenNeedsRefresh() ? 1L : 0L);
            if (hawkeyeDeviceState.getServerTokenExpirationTimestamp() == null) {
                gVar.h(5);
            } else {
                gVar.f(5, hawkeyeDeviceState.getServerTokenExpirationTimestamp().longValue());
            }
        }

        public String createQuery() {
            return "INSERT OR ABORT INTO `device_state` (`vid`,`address`,`device_token_expiration`,`device_token_needs_refresh`,`server_token_expiration`) VALUES (?,?,?,?,?)";
        }
    }

    class b extends i<HawkeyeDeviceState> {
        b(f0 f0Var) {
            super(f0Var);
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(g gVar, HawkeyeDeviceState hawkeyeDeviceState) {
            if (hawkeyeDeviceState.getVid() == null) {
                gVar.h(1);
            } else {
                gVar.P(1, hawkeyeDeviceState.getVid());
            }
        }

        public String createQuery() {
            return "DELETE FROM `device_state` WHERE `vid` = ?";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.device_db.c$c, reason: collision with other inner class name */
    class C0073c extends i<HawkeyeDeviceState> {
        C0073c(f0 f0Var) {
            super(f0Var);
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(g gVar, HawkeyeDeviceState hawkeyeDeviceState) {
            if (hawkeyeDeviceState.getVid() == null) {
                gVar.h(1);
            } else {
                gVar.P(1, hawkeyeDeviceState.getVid());
            }
            if (hawkeyeDeviceState.getDeviceAddress() == null) {
                gVar.h(2);
            } else {
                gVar.P(2, hawkeyeDeviceState.getDeviceAddress());
            }
            gVar.f(3, hawkeyeDeviceState.getDeviceTokenExpirationTimestamp());
            gVar.f(4, hawkeyeDeviceState.getTokenNeedsRefresh() ? 1L : 0L);
            if (hawkeyeDeviceState.getServerTokenExpirationTimestamp() == null) {
                gVar.h(5);
            } else {
                gVar.f(5, hawkeyeDeviceState.getServerTokenExpirationTimestamp().longValue());
            }
            if (hawkeyeDeviceState.getVid() == null) {
                gVar.h(6);
            } else {
                gVar.P(6, hawkeyeDeviceState.getVid());
            }
        }

        public String createQuery() {
            return "UPDATE OR ABORT `device_state` SET `vid` = ?,`address` = ?,`device_token_expiration` = ?,`device_token_needs_refresh` = ?,`server_token_expiration` = ? WHERE `vid` = ?";
        }
    }

    public c(f0 f0Var) {
        this.__db = f0Var;
        this.__insertionAdapterOfHawkeyeDeviceState = new a(f0Var);
        this.__deletionAdapterOfHawkeyeDeviceState = new b(f0Var);
        this.__updateAdapterOfHawkeyeDeviceState = new C0073c(f0Var);
    }

    public static List<Class<?>> e() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.disney.wdpro.hawkeye.headless.device_db.b
    public List<HawkeyeDeviceState> a(long j) {
        r0 r0VarA = r0.a("select * from device_state where ? >= server_token_expiration or ? >= device_token_expiration", 2);
        r0VarA.f(1, j);
        r0VarA.f(2, j);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorI = m9.c.i(this.__db, r0VarA, false, (CancellationSignal) null);
        try {
            int iD = m9.b.d(cursorI, "vid");
            int iD2 = m9.b.d(cursorI, "address");
            int iD3 = m9.b.d(cursorI, "device_token_expiration");
            int iD4 = m9.b.d(cursorI, "device_token_needs_refresh");
            int iD5 = m9.b.d(cursorI, "server_token_expiration");
            ArrayList arrayList = new ArrayList(cursorI.getCount());
            while (cursorI.moveToNext()) {
                arrayList.add(new HawkeyeDeviceState(cursorI.isNull(iD) ? null : cursorI.getString(iD), cursorI.isNull(iD2) ? null : cursorI.getString(iD2), cursorI.getLong(iD3), cursorI.getInt(iD4) != 0, cursorI.isNull(iD5) ? null : Long.valueOf(cursorI.getLong(iD5))));
            }
            return arrayList;
        } finally {
            cursorI.close();
            r0VarA.release();
        }
    }

    @Override // com.disney.wdpro.hawkeye.headless.device_db.b
    public void b(List<HawkeyeDeviceState> list) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfHawkeyeDeviceState.handleMultiple(list);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.disney.wdpro.hawkeye.headless.device_db.b
    public void c(HawkeyeDeviceState hawkeyeDeviceState) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfHawkeyeDeviceState.handle(hawkeyeDeviceState);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.disney.wdpro.hawkeye.headless.device_db.b
    public void d(HawkeyeDeviceState hawkeyeDeviceState) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfHawkeyeDeviceState.insert(hawkeyeDeviceState);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.disney.wdpro.hawkeye.headless.device_db.b
    public HawkeyeDeviceState get(String str) {
        r0 r0VarA = r0.a("select * from device_state where vid = ?", 1);
        if (str == null) {
            r0VarA.h(1);
        } else {
            r0VarA.P(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        HawkeyeDeviceState hawkeyeDeviceState = null;
        Cursor cursorI = m9.c.i(this.__db, r0VarA, false, (CancellationSignal) null);
        try {
            int iD = m9.b.d(cursorI, "vid");
            int iD2 = m9.b.d(cursorI, "address");
            int iD3 = m9.b.d(cursorI, "device_token_expiration");
            int iD4 = m9.b.d(cursorI, "device_token_needs_refresh");
            int iD5 = m9.b.d(cursorI, "server_token_expiration");
            if (cursorI.moveToFirst()) {
                hawkeyeDeviceState = new HawkeyeDeviceState(cursorI.isNull(iD) ? null : cursorI.getString(iD), cursorI.isNull(iD2) ? null : cursorI.getString(iD2), cursorI.getLong(iD3), cursorI.getInt(iD4) != 0, cursorI.isNull(iD5) ? null : Long.valueOf(cursorI.getLong(iD5)));
            }
            return hawkeyeDeviceState;
        } finally {
            cursorI.close();
            r0VarA.release();
        }
    }

    @Override // com.disney.wdpro.hawkeye.headless.device_db.b
    public List<HawkeyeDeviceState> getAll() {
        r0 r0VarA = r0.a("select * from device_state", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorI = m9.c.i(this.__db, r0VarA, false, (CancellationSignal) null);
        try {
            int iD = m9.b.d(cursorI, "vid");
            int iD2 = m9.b.d(cursorI, "address");
            int iD3 = m9.b.d(cursorI, "device_token_expiration");
            int iD4 = m9.b.d(cursorI, "device_token_needs_refresh");
            int iD5 = m9.b.d(cursorI, "server_token_expiration");
            ArrayList arrayList = new ArrayList(cursorI.getCount());
            while (cursorI.moveToNext()) {
                arrayList.add(new HawkeyeDeviceState(cursorI.isNull(iD) ? null : cursorI.getString(iD), cursorI.isNull(iD2) ? null : cursorI.getString(iD2), cursorI.getLong(iD3), cursorI.getInt(iD4) != 0, cursorI.isNull(iD5) ? null : Long.valueOf(cursorI.getLong(iD5))));
            }
            return arrayList;
        } finally {
            cursorI.close();
            r0VarA.release();
        }
    }
}
