package com.disney.wdpro.hawkeye.headless.device_db.handshake;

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
public final class c implements com.disney.wdpro.hawkeye.headless.device_db.handshake.b {
    private final f0 __db;
    private final i<HawkeyeDeviceHandshakeInformation> __deletionAdapterOfHawkeyeDeviceHandshakeInformation;
    private final k<HawkeyeDeviceHandshakeInformation> __insertionAdapterOfHawkeyeDeviceHandshakeInformation;

    class a extends k<HawkeyeDeviceHandshakeInformation> {
        a(f0 f0Var) {
            super(f0Var);
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(g gVar, HawkeyeDeviceHandshakeInformation hawkeyeDeviceHandshakeInformation) {
            if (hawkeyeDeviceHandshakeInformation.getPhysicalAddress() == null) {
                gVar.h(1);
            } else {
                gVar.N(1, hawkeyeDeviceHandshakeInformation.getPhysicalAddress());
            }
            if (hawkeyeDeviceHandshakeInformation.getVid() == null) {
                gVar.h(2);
            } else {
                gVar.N(2, hawkeyeDeviceHandshakeInformation.getVid());
            }
            if (hawkeyeDeviceHandshakeInformation.getEndpointId() == null) {
                gVar.h(3);
            } else {
                gVar.N(3, hawkeyeDeviceHandshakeInformation.getEndpointId());
            }
            gVar.f(4, hawkeyeDeviceHandshakeInformation.getMtu());
            gVar.f(5, hawkeyeDeviceHandshakeInformation.getMaxTransactionalSize());
        }

        public String createQuery() {
            return "INSERT OR REPLACE INTO `handshake_info` (`address`,`vid`,`endpoint_id`,`mtu`,`max_transaction_size`) VALUES (?,?,?,?,?)";
        }
    }

    class b extends i<HawkeyeDeviceHandshakeInformation> {
        b(f0 f0Var) {
            super(f0Var);
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(g gVar, HawkeyeDeviceHandshakeInformation hawkeyeDeviceHandshakeInformation) {
            if (hawkeyeDeviceHandshakeInformation.getVid() == null) {
                gVar.h(1);
            } else {
                gVar.N(1, hawkeyeDeviceHandshakeInformation.getVid());
            }
        }

        public String createQuery() {
            return "DELETE FROM `handshake_info` WHERE `vid` = ?";
        }
    }

    public c(f0 f0Var) {
        this.__db = f0Var;
        this.__insertionAdapterOfHawkeyeDeviceHandshakeInformation = new a(f0Var);
        this.__deletionAdapterOfHawkeyeDeviceHandshakeInformation = new b(f0Var);
    }

    public static List<Class<?>> c() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.disney.wdpro.hawkeye.headless.device_db.handshake.b
    public List<HawkeyeDeviceHandshakeInformation> a(String str) {
        r0 r0VarA = r0.a("select * from handshake_info where vid like '%' || ?", 1);
        if (str == null) {
            r0VarA.h(1);
        } else {
            r0VarA.N(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorH = m9.c.h(this.__db, r0VarA, false, (CancellationSignal) null);
        try {
            int iD = m9.b.d(cursorH, "address");
            int iD2 = m9.b.d(cursorH, "vid");
            int iD3 = m9.b.d(cursorH, "endpoint_id");
            int iD4 = m9.b.d(cursorH, "mtu");
            int iD5 = m9.b.d(cursorH, "max_transaction_size");
            ArrayList arrayList = new ArrayList(cursorH.getCount());
            while (cursorH.moveToNext()) {
                arrayList.add(new HawkeyeDeviceHandshakeInformation(cursorH.isNull(iD) ? null : cursorH.getString(iD), cursorH.isNull(iD2) ? null : cursorH.getString(iD2), cursorH.isNull(iD3) ? null : cursorH.getString(iD3), cursorH.getInt(iD4), cursorH.getInt(iD5)));
            }
            return arrayList;
        } finally {
            cursorH.close();
            r0VarA.release();
        }
    }

    @Override // com.disney.wdpro.hawkeye.headless.device_db.handshake.b
    public void b(HawkeyeDeviceHandshakeInformation hawkeyeDeviceHandshakeInformation) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfHawkeyeDeviceHandshakeInformation.insert(hawkeyeDeviceHandshakeInformation);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }
}
