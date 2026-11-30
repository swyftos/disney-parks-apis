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

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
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
                gVar.N(1, hawkeyeDeviceState.getVid());
            }
            if (hawkeyeDeviceState.getDeviceAddress() == null) {
                gVar.h(2);
            } else {
                gVar.N(2, hawkeyeDeviceState.getDeviceAddress());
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
                gVar.N(1, hawkeyeDeviceState.getVid());
            }
        }

        public String createQuery() {
            return "DELETE FROM `device_state` WHERE `vid` = ?";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.device_db.c$c, reason: collision with other inner class name */
    class C0062c extends i<HawkeyeDeviceState> {
        C0062c(f0 f0Var) {
            super(f0Var);
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(g gVar, HawkeyeDeviceState hawkeyeDeviceState) {
            if (hawkeyeDeviceState.getVid() == null) {
                gVar.h(1);
            } else {
                gVar.N(1, hawkeyeDeviceState.getVid());
            }
            if (hawkeyeDeviceState.getDeviceAddress() == null) {
                gVar.h(2);
            } else {
                gVar.N(2, hawkeyeDeviceState.getDeviceAddress());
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
                gVar.N(6, hawkeyeDeviceState.getVid());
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
        this.__updateAdapterOfHawkeyeDeviceState = new C0062c(f0Var);
    }

    public static List<Class<?>> d() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.disney.wdpro.hawkeye.headless.device_db.b
    public void a(List<HawkeyeDeviceState> list) {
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
    public void b(HawkeyeDeviceState hawkeyeDeviceState) {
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
    public void c(HawkeyeDeviceState hawkeyeDeviceState) {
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
            r0VarA.N(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        HawkeyeDeviceState hawkeyeDeviceState = null;
        Cursor cursorH = m9.c.h(this.__db, r0VarA, false, (CancellationSignal) null);
        try {
            int iD = m9.b.d(cursorH, "vid");
            int iD2 = m9.b.d(cursorH, "address");
            int iD3 = m9.b.d(cursorH, "device_token_expiration");
            int iD4 = m9.b.d(cursorH, "device_token_needs_refresh");
            int iD5 = m9.b.d(cursorH, "server_token_expiration");
            if (cursorH.moveToFirst()) {
                hawkeyeDeviceState = new HawkeyeDeviceState(cursorH.isNull(iD) ? null : cursorH.getString(iD), cursorH.isNull(iD2) ? null : cursorH.getString(iD2), cursorH.getLong(iD3), cursorH.getInt(iD4) != 0, cursorH.isNull(iD5) ? null : Long.valueOf(cursorH.getLong(iD5)));
            }
            return hawkeyeDeviceState;
        } finally {
            cursorH.close();
            r0VarA.release();
        }
    }

    @Override // com.disney.wdpro.hawkeye.headless.device_db.b
    public List<HawkeyeDeviceState> getAll() {
        r0 r0VarA = r0.a("select * from device_state", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorH = m9.c.h(this.__db, r0VarA, false, (CancellationSignal) null);
        try {
            int iD = m9.b.d(cursorH, "vid");
            int iD2 = m9.b.d(cursorH, "address");
            int iD3 = m9.b.d(cursorH, "device_token_expiration");
            int iD4 = m9.b.d(cursorH, "device_token_needs_refresh");
            int iD5 = m9.b.d(cursorH, "server_token_expiration");
            ArrayList arrayList = new ArrayList(cursorH.getCount());
            while (cursorH.moveToNext()) {
                arrayList.add(new HawkeyeDeviceState(cursorH.isNull(iD) ? null : cursorH.getString(iD), cursorH.isNull(iD2) ? null : cursorH.getString(iD2), cursorH.getLong(iD3), cursorH.getInt(iD4) != 0, cursorH.isNull(iD5) ? null : Long.valueOf(cursorH.getLong(iD5))));
            }
            return arrayList;
        } finally {
            cursorH.close();
            r0VarA.release();
        }
    }
}
