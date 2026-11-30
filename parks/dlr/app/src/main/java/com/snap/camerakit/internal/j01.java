package com.snap.camerakit.internal;

import java.io.File;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class j01 extends k70 {
    public y56 b;
    public final /* synthetic */ nk1 c;
    public final /* synthetic */ ha1 d;
    public final /* synthetic */ rp3 e;
    public final /* synthetic */ jg1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j01(nk1 nk1Var, p30 p30Var, ha1 ha1Var, rp3 rp3Var, jg1 jg1Var) {
        super(p30Var);
        this.c = nk1Var;
        this.d = ha1Var;
        this.e = rp3Var;
        this.f = jg1Var;
        this.b = new y56(Long.valueOf(nk1Var.d.toMillis(nk1Var.c)), Boolean.FALSE);
    }

    @Override // com.snap.camerakit.internal.k70, com.snap.camerakit.internal.p30
    public final void b(jg1 jg1Var) {
        vc0.j(jg1Var, "headers");
        mr mrVar = mz3.h;
        String str = (String) jg1Var.d(mrVar);
        if (str != null) {
            int i = we5.n;
            String str2 = mrVar.a;
            vc0.i(str2, "HEADER_CACHE_CONTROL.name()");
            int i2 = z45.a(o86.a(str2, str)).c;
            if (i2 > 0) {
                this.b = new y56(Long.valueOf(TimeUnit.SECONDS.toMillis(i2)), Boolean.TRUE);
            }
        }
        this.a.b(jg1Var);
    }

    @Override // com.snap.camerakit.internal.k70, com.snap.camerakit.internal.p30
    public final void c(lg2 lg2Var, jg1 jg1Var) {
        vc0.j(lg2Var, "status");
        vc0.j(jg1Var, "trailers");
        Object obj = this.d.b;
        boolean z = lg2Var.a == lg2.i.a;
        if (z || lg2Var.f()) {
            Object obj2 = this.d.c;
            y56 y56Var = this.b;
            long jLongValue = ((Number) y56Var.a).longValue();
            boolean zBooleanValue = ((Boolean) y56Var.b).booleanValue();
            if (jLongValue > 0 && obj != null && (!z || zBooleanValue)) {
                String strB = nk1.b(this.c, this.e, obj, this.f);
                File file = new File((File) this.c.l.getValue(), strB);
                wf1 wf1Var = this.c.a;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                long jLongValue2 = ((Number) wf1Var.a(timeUnit)).longValue();
                mz3.i(this.e, file, obj2, new lq0(this.c, jLongValue));
                long jLongValue3 = ((Number) this.c.a.a(timeUnit)).longValue() - jLongValue2;
                fu0.a.a("RemoteServices", "Cache store for key [" + strB + "] took [" + jLongValue3 + "ms] with response TTL [" + jLongValue + "ms]", new Object[0]);
            }
        } else if (lg2Var.a == lg2.j.a && obj != null) {
            File file2 = new File((File) this.c.l.getValue(), nk1.b(this.c, this.e, obj, this.f));
            if (file2.exists() && !file2.delete()) {
                r90 r90Var = fu0.a;
                StringBuilder sb = new StringBuilder("Failed to delete cache response in [");
                sb.append(file2);
                sb.append("] for unauthorized [");
                r90Var.c("RemoteServices", ej1.a(sb, this.e.b, "] call"), new Object[0]);
            }
        }
        this.a.c(lg2Var, jg1Var);
    }

    @Override // com.snap.camerakit.internal.k70, com.snap.camerakit.internal.p30
    public final void d(Object obj) {
        vc0.j(obj, "message");
        this.d.c = obj;
        super.d(obj);
    }
}
