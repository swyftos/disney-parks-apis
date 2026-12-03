package com.android.billingclient.api;

import android.content.Context;
import com.google.android.gms.internal.play_billing.C3;
import com.google.android.gms.internal.play_billing.E3;
import com.google.android.gms.internal.play_billing.K3;
import com.google.android.gms.internal.play_billing.O3;
import com.google.android.gms.internal.play_billing.P2;
import com.google.android.gms.internal.play_billing.R2;
import com.google.android.gms.internal.play_billing.T2;
import com.google.android.gms.internal.play_billing.W2;
import com.google.android.gms.internal.play_billing.e3;
import com.google.android.gms.internal.play_billing.l3;
import com.google.android.gms.internal.play_billing.n3;
import com.google.android.gms.internal.play_billing.w3;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class e0 implements a0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private n3 f14088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g0 f14089c;

    e0(Context context, n3 n3Var) {
        this.f14089c = new g0(context);
        this.f14088b = n3Var;
    }

    private final void l(R2 r5, n3 n3Var) {
        if (r5 == null) {
            return;
        }
        try {
            C3 c3K = E3.K();
            c3K.t(n3Var);
            c3K.q(r5);
            this.f14089c.a(c3K.m());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingLogger", "Unable to log.", th);
        }
    }

    private final void m(W2 w4, n3 n3Var) {
        if (w4 == null) {
            return;
        }
        try {
            C3 c3K = E3.K();
            c3K.t(n3Var);
            c3K.r(w4);
            this.f14089c.a((E3) c3K.m());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.a0
    public final void a(R2 r5, int i5, long j5, boolean z4) {
        n3 n3Var;
        try {
            l3 l3VarQ = this.f14088b.q();
            l3VarQ.s(i5);
            this.f14088b = l3VarQ.m();
            P2 p2Q = r5.q();
            w3 w3VarQ = r5.F().q();
            w3VarQ.q(z4);
            p2Q.s(w3VarQ);
            R2 r6 = (R2) p2Q.m();
            if (j5 == 0) {
                n3Var = this.f14088b;
            } else {
                l3 l3VarQ2 = this.f14088b.q();
                l3VarQ2.u(j5);
                n3Var = (n3) l3VarQ2.m();
            }
            l(r6, n3Var);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.a0
    public final void b(R2 r5) {
        try {
            l(r5, this.f14088b);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.a0
    public final void c(R2 r5, long j5, boolean z4) {
        n3 n3Var;
        try {
            P2 p2Q = r5.q();
            w3 w3VarQ = r5.F().q();
            w3VarQ.q(z4);
            p2Q.s(w3VarQ);
            R2 r6 = (R2) p2Q.m();
            if (j5 == 0) {
                n3Var = this.f14088b;
            } else {
                l3 l3VarQ = this.f14088b.q();
                l3VarQ.u(j5);
                n3Var = (n3) l3VarQ.m();
            }
            l(r6, n3Var);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.a0
    public final void d(R2 r5, int i5, long j5) {
        try {
            l3 l3VarQ = this.f14088b.q();
            l3VarQ.s(i5);
            n3 n3Var = (n3) l3VarQ.m();
            this.f14088b = n3Var;
            if (j5 != 0) {
                l3 l3VarQ2 = n3Var.q();
                l3VarQ2.u(j5);
                n3Var = (n3) l3VarQ2.m();
            }
            l(r5, n3Var);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.a0
    public final void e(e3 e3Var) {
        try {
            C3 c3K = E3.K();
            c3K.t(this.f14088b);
            c3K.s(e3Var);
            this.f14089c.a(c3K.m());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.a0
    public final void f(W2 w4, int i5) {
        try {
            l3 l3VarQ = this.f14088b.q();
            l3VarQ.s(i5);
            this.f14088b = l3VarQ.m();
            i(w4);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.a0
    public final void g(K3 k5) {
        try {
            g0 g0Var = this.f14089c;
            C3 c3K = E3.K();
            c3K.t(this.f14088b);
            c3K.u(k5);
            g0Var.a((E3) c3K.m());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.a0
    public final void h(W2 w4, long j5, boolean z4) {
        n3 n3Var;
        try {
            T2 t2Q = w4.q();
            w3 w3VarQ = w4.E().q();
            w3VarQ.q(z4);
            t2Q.r(w3VarQ);
            W2 w5 = (W2) t2Q.m();
            if (j5 == 0) {
                n3Var = this.f14088b;
            } else {
                l3 l3VarQ = this.f14088b.q();
                l3VarQ.u(j5);
                n3Var = (n3) l3VarQ.m();
            }
            m(w5, n3Var);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.a0
    public final void i(W2 w4) {
        try {
            m(w4, this.f14088b);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.a0
    public final void j(O3 o5) {
        if (o5 == null) {
            return;
        }
        try {
            C3 c3K = E3.K();
            c3K.t(this.f14088b);
            c3K.v(o5);
            this.f14089c.a((E3) c3K.m());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.a0
    public final void k(R2 r5, int i5) {
        try {
            l3 l3VarQ = this.f14088b.q();
            l3VarQ.s(i5);
            this.f14088b = l3VarQ.m();
            b(r5);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingLogger", "Unable to log.", th);
        }
    }
}
