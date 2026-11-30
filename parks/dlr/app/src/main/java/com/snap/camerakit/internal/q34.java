package com.snap.camerakit.internal;

import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class q34 implements gs4 {
    public final /* synthetic */ st1 a;

    public q34(st1 st1Var) {
        this.a = st1Var;
    }

    @Override // com.snap.camerakit.internal.gs4
    public final Object b(Object obj, Object obj2, Object obj3) {
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = (byte[]) obj2;
        com.snap.camerakit.h.a.b bVar = (com.snap.camerakit.h.a.b) obj3;
        vc0.j(bArr, "persistentStoreData");
        vc0.j(bArr2, "launchParamsData");
        vc0.j(bVar, "user");
        st1 st1Var = this.a;
        SimpleDateFormat simpleDateFormat = tz4.a;
        h26 h26VarX = u8.x();
        d dVar = d.LIVE_CAMERA;
        h26VarX.c();
        u8.s((u8) h26VarX.b, dVar);
        gc1 gc1VarU = nm1.u();
        int length = bArr.length;
        cy3.a(0, length, bArr.length);
        u82 u82Var = cy3.c;
        a33 a33Var = new a33(u82Var.a(bArr, 0, length));
        gc1VarU.c();
        nm1.s((nm1) gc1VarU.b, a33Var);
        h26VarX.c();
        u8.u((u8) h26VarX.b, (nm1) gc1VarU.a());
        mc4 mc4VarU = mo4.u();
        int length2 = bArr2.length;
        cy3.a(0, length2, bArr2.length);
        a33 a33Var2 = new a33(u82Var.a(bArr2, 0, length2));
        mc4VarU.c();
        mo4.s((mo4) mc4VarU.b, a33Var2);
        h26VarX.c();
        u8.v((u8) h26VarX.b, (mo4) mc4VarU.a());
        if (!bVar.equals(dr3.a)) {
            b20 b20VarV = dc0.v();
            String strC = bVar.c();
            b20VarV.c();
            dc0.s((dc0) b20VarV.b, strC);
            Date dateA = bVar.a();
            if (dateA != null) {
                String str = tz4.a.format(dateA);
                b20VarV.c();
                dc0.t((dc0) b20VarV.b, str);
            }
            bVar.b();
            h26VarX.c();
            u8.t((u8) h26VarX.b, (dc0) b20VarV.a());
        }
        return st1.a(st1Var, null, null, ((u8) h26VarX.a()).e(), null, 3967);
    }
}
