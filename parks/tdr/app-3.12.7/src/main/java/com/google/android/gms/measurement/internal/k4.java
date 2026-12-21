package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.internal.measurement.C2798u1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class k4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    com.google.android.gms.internal.measurement.F1 f30109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    List f30110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    List f30111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    long f30112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ m4 f30113e;

    /* synthetic */ k4(m4 m4Var, S4.y yVar) {
        this.f30113e = m4Var;
    }

    private static final long b(C2798u1 c2798u1) {
        return ((c2798u1.z() / 1000) / 60) / 60;
    }

    public final boolean a(long j10, C2798u1 c2798u1) {
        C2608m.l(c2798u1);
        if (this.f30111c == null) {
            this.f30111c = new ArrayList();
        }
        if (this.f30110b == null) {
            this.f30110b = new ArrayList();
        }
        if (!this.f30111c.isEmpty() && b((C2798u1) this.f30111c.get(0)) != b(c2798u1)) {
            return false;
        }
        long j11 = this.f30112d + ((long) c2798u1.j());
        this.f30113e.U();
        if (j11 >= Math.max(0, ((Integer) C3155j1.f30045j.a(null)).intValue())) {
            return false;
        }
        this.f30112d = j11;
        this.f30111c.add(c2798u1);
        this.f30110b.add(Long.valueOf(j10));
        int size = this.f30111c.size();
        this.f30113e.U();
        return size < Math.max(1, ((Integer) C3155j1.f30047k.a(null)).intValue());
    }
}
