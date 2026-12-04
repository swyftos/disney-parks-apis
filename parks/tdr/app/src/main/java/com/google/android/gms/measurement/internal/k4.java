package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.internal.measurement.C1009u1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class k4 {
    com.google.android.gms.internal.measurement.F1 a;
    List b;
    List c;
    long d;
    final /* synthetic */ m4 e;

    /* synthetic */ k4(m4 m4Var, T4.y yVar) {
        this.e = m4Var;
    }

    private static final long b(C1009u1 c1009u1) {
        return ((c1009u1.z() / 1000) / 60) / 60;
    }

    public final boolean a(long j, C1009u1 c1009u1) {
        C0819m.l(c1009u1);
        if (this.c == null) {
            this.c = new ArrayList();
        }
        if (this.b == null) {
            this.b = new ArrayList();
        }
        if (!this.c.isEmpty() && b((C1009u1) this.c.get(0)) != b(c1009u1)) {
            return false;
        }
        long j2 = this.d + ((long) c1009u1.j());
        this.e.U();
        if (j2 >= Math.max(0, ((Integer) C1366j1.j.a(null)).intValue())) {
            return false;
        }
        this.d = j2;
        this.c.add(c1009u1);
        this.b.add(Long.valueOf(j));
        int size = this.c.size();
        this.e.U();
        return size < Math.max(1, ((Integer) C1366j1.k.a(null)).intValue());
    }
}
