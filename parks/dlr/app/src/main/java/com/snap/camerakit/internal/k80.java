package com.snap.camerakit.internal;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.ErrorType;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public abstract class k80 implements dd5 {
    public final int a;
    public km4 c;
    public int d;
    public int e;
    public tg3 f;
    public th4[] g;
    public long h;
    public boolean j;
    public boolean k;
    public final sr4 b = new sr4();
    public long i = Long.MIN_VALUE;

    public k80(int i) {
        this.a = i;
    }

    public final int b(sr4 sr4Var, fs0 fs0Var, int i) {
        tg3 tg3Var = this.f;
        tg3Var.getClass();
        int iA = tg3Var.a(sr4Var, fs0Var, i);
        if (iA == -4) {
            if (fs0Var.a(4)) {
                this.i = Long.MIN_VALUE;
                return this.j ? -4 : -3;
            }
            long j = fs0Var.e + this.h;
            fs0Var.e = j;
            this.i = Math.max(this.i, j);
            return iA;
        }
        if (iA == -5) {
            th4 th4Var = sr4Var.b;
            th4Var.getClass();
            if (th4Var.p != LongCompanionObject.MAX_VALUE) {
                s54 s54Var = new s54(th4Var);
                s54Var.o = th4Var.p + this.h;
                sr4Var.b = new th4(s54Var);
            }
        }
        return iA;
    }

    public final mi1 c(xo5 xo5Var, th4 th4Var) {
        return d(xo5Var, th4Var, false, ErrorType.STATUS_CODE);
    }

    public final mi1 d(Exception exc, th4 th4Var, boolean z, int i) {
        int iU;
        if (th4Var == null || this.k) {
            iU = 4;
        } else {
            this.k = true;
            try {
                a94 a94Var = (a94) this;
                try {
                    iU = a94Var.u(a94Var.m, th4Var) & 7;
                    this.k = false;
                } catch (xo5 e) {
                    throw a94Var.c(e, th4Var);
                }
            } catch (mi1 unused) {
                this.k = false;
                iU = 4;
            } catch (Throwable th) {
                this.k = false;
                throw th;
            }
        }
        return new mi1(1, exc, i, k(), this.d, th4Var, th4Var == null ? 4 : iU, z);
    }

    public abstract void e(float f, float f2);

    public abstract void f(long j, long j2);

    public abstract void g(long j, boolean z);

    public abstract void h(boolean z);

    public final void i(th4[] th4VarArr, tg3 tg3Var, long j, long j2) {
        if (this.j) {
            throw new IllegalStateException();
        }
        this.f = tg3Var;
        if (this.i == Long.MIN_VALUE) {
            this.i = j;
        }
        this.g = th4VarArr;
        this.h = j2;
        a94 a94Var = (a94) this;
        if (a94Var.A0 == -9223372036854775807L) {
            if (a94Var.z0 != -9223372036854775807L) {
                throw new IllegalStateException();
            }
            a94Var.z0 = j;
            a94Var.A0 = j2;
            return;
        }
        int i = a94Var.B0;
        if (i == a94Var.w.length) {
            LogInstrumentation.w("MediaCodecRenderer", "Too many stream changes, so dropping offset: " + a94Var.w[a94Var.B0 - 1]);
        } else {
            a94Var.B0 = i + 1;
        }
        long[] jArr = a94Var.v;
        int i2 = a94Var.B0 - 1;
        jArr[i2] = j;
        a94Var.w[i2] = j2;
        a94Var.x[i2] = a94Var.r0;
    }

    public se1 j() {
        return null;
    }

    public abstract String k();

    public final boolean l() {
        return this.i == Long.MIN_VALUE;
    }

    public abstract boolean n();

    public abstract boolean o();

    public abstract void p();

    public abstract void q();

    public abstract void r();

    public abstract void s();
}
