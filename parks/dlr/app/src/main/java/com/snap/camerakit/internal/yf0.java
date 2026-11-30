package com.snap.camerakit.internal;

import java.io.File;
import java.io.IOException;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yf0 extends nd0 {
    public p30 a;
    public jg1 b;
    public int c;
    public boolean d;
    public final /* synthetic */ nk1 e;
    public final /* synthetic */ rp3 f;
    public final /* synthetic */ ha1 g;

    public yf0(nk1 nk1Var, rp3 rp3Var, ha1 ha1Var) {
        this.e = nk1Var;
        this.f = rp3Var;
        this.g = ha1Var;
    }

    @Override // com.snap.camerakit.internal.nd0
    public final void a() {
        if (this.d) {
            this.g.a.a();
        }
    }

    @Override // com.snap.camerakit.internal.nd0
    public final void b(int i) {
        if (this.d) {
            this.g.f().b(i);
        } else {
            this.c = i;
        }
    }

    @Override // com.snap.camerakit.internal.nd0
    public final void c(p30 p30Var, jg1 jg1Var) {
        this.a = p30Var;
        this.b = jg1Var;
    }

    @Override // com.snap.camerakit.internal.nd0
    public final void d(Object obj) {
        vc0.j(obj, "message");
        boolean zBooleanValue = ((Boolean) this.e.j.a()).booleanValue();
        if (zBooleanValue && this.e.g.contains(this.f)) {
            nk1 nk1Var = this.e;
            Set set = nk1Var.h;
            rp3 rp3Var = this.f;
            jg1 jg1Var = this.b;
            if (jg1Var == null) {
                vc0.h("headers");
                throw null;
            }
            if (set.add(nk1.b(nk1Var, rp3Var, obj, jg1Var))) {
                fu0.a.a("RemoteServices", "Attempting to invalidate cached response to request method [" + this.f.b + "] with message [" + obj + ']', new Object[0]);
                this.d = true;
                ha1 ha1Var = this.g;
                p30 p30Var = this.a;
                if (p30Var == null) {
                    vc0.h("responseListener");
                    throw null;
                }
                a60 a60Var = new a60(this, this.f, obj, zBooleanValue, p30Var);
                jg1 jg1Var2 = this.b;
                if (jg1Var2 == null) {
                    vc0.h("headers");
                    throw null;
                }
                ha1Var.f().c(new j01(ha1Var.d, a60Var, ha1Var, ha1Var.e, jg1Var2), jg1Var2);
                this.g.a.b(this.c);
                ha1 ha1Var2 = this.g;
                ha1Var2.b = obj;
                ha1Var2.a.d(obj);
                return;
            }
        }
        if (f(this.f, obj, zBooleanValue)) {
            return;
        }
        this.d = true;
        ha1 ha1Var3 = this.g;
        p30 p30Var2 = this.a;
        if (p30Var2 == null) {
            vc0.h("responseListener");
            throw null;
        }
        jg1 jg1Var3 = this.b;
        if (jg1Var3 == null) {
            vc0.h("headers");
            throw null;
        }
        ha1Var3.f().c(new j01(ha1Var3.d, p30Var2, ha1Var3, ha1Var3.e, jg1Var3), jg1Var3);
        this.g.a.b(this.c);
        ha1 ha1Var4 = this.g;
        ha1Var4.b = obj;
        ha1Var4.a.d(obj);
    }

    @Override // com.snap.camerakit.internal.nd0
    public final void e(String str, Throwable th) {
        if (this.d) {
            this.g.a.e(str, th);
        }
    }

    public final boolean f(rp3 rp3Var, Object obj, boolean z) {
        y56 y56Var;
        wf1 wf1Var = this.e.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long jLongValue = ((Number) wf1Var.a(timeUnit)).longValue();
        nk1 nk1Var = this.e;
        jg1 jg1Var = this.b;
        if (jg1Var == null) {
            vc0.h("headers");
            throw null;
        }
        String strB = nk1.b(nk1Var, rp3Var, obj, jg1Var);
        File file = new File((File) this.e.l.getValue(), strB);
        if (file.exists()) {
            if (((Number) this.e.b.a(timeUnit)).longValue() < file.lastModified() || !z) {
                try {
                    Object objH = mz3.h(rp3Var, file);
                    y56Var = objH == null ? new y56(null, lg2.i) : new y56(objH, lg2.e);
                } catch (rv3 e) {
                    fu0.a.b("RemoteServices", e, "Failure while parsing cached response from [" + file + "] for request [" + rp3Var.b + "] with body [" + obj + ']', new Object[0]);
                    y56Var = null;
                } catch (IOException e2) {
                    fu0.a.b("RemoteServices", e2, "Failure while reading cached response from [" + file + ']', new Object[0]);
                    y56Var = null;
                }
            } else if (!file.delete()) {
                fu0.a.c("RemoteServices", "Failed to delete cache response in [" + file + "], ignoring it", new Object[0]);
            }
            y56Var = null;
        } else {
            y56Var = null;
        }
        long jLongValue2 = ((Number) this.e.a.a(TimeUnit.MILLISECONDS)).longValue() - jLongValue;
        boolean z2 = y56Var != null;
        fu0.a.a("RemoteServices", "Cache lookup for key [" + strB + "] took [" + jLongValue2 + "ms] with response hit: " + z2, new Object[0]);
        if (y56Var == null) {
            return false;
        }
        p30 p30Var = this.a;
        if (p30Var == null) {
            vc0.h("responseListener");
            throw null;
        }
        jg1 jg1Var2 = mz3.i;
        p30Var.b(jg1Var2);
        Object obj2 = y56Var.a;
        lg2 lg2Var = (lg2) y56Var.b;
        if (obj2 != null) {
            p30 p30Var2 = this.a;
            if (p30Var2 == null) {
                vc0.h("responseListener");
                throw null;
            }
            p30Var2.d(obj2);
        }
        p30 p30Var3 = this.a;
        if (p30Var3 != null) {
            p30Var3.c(lg2Var, jg1Var2);
            return true;
        }
        vc0.h("responseListener");
        throw null;
    }
}
