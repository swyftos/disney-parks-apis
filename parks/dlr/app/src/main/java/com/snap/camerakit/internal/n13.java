package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class n13 implements pq2 {
    public final /* synthetic */ wb0 a;
    public final /* synthetic */ nw3 b;

    public n13(nw3 nw3Var, wb0 wb0Var) {
        this.a = wb0Var;
        this.b = nw3Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        Object wsVar;
        byte[] bytes;
        dj0 dj0Var = (dj0) obj;
        vc0.j(dj0Var, "it");
        wb0 wb0Var = this.a;
        tb0 tb0Var = wb0Var.a;
        String str = wb0Var.c;
        ou4 ou4Var = this.b.b;
        if (dj0Var instanceof wy) {
            wsVar = new ji(((wy) dj0Var).a);
        } else {
            if (!(dj0Var instanceof d90)) {
                throw new vh3();
            }
            d90 d90Var = (d90) dj0Var;
            wsVar = new ws(d90Var.a, d90Var.b, d90Var.c, d90Var.d, d90Var.e);
        }
        String strB = ou4Var.b(wsVar);
        if (strB != null) {
            bytes = strB.getBytes(hn0.a);
            vc0.i(bytes, "this as java.lang.String).getBytes(charset)");
        } else {
            bytes = new byte[0];
        }
        return new g02(tb0Var, str, Utils.Str.EMPTY_STRING, bytes, this.a.f, null, 96, 0);
    }
}
