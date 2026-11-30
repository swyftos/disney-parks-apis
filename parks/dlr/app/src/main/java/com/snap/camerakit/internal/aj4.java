package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class aj4 extends AtomicLong implements at0, wz0 {
    public final ku3 a;
    public final ys4 b;
    public boolean c;
    public boolean d;
    public u91 e;
    public boolean f;
    public volatile boolean g;
    public long h;

    public aj4(ku3 ku3Var, ys4 ys4Var) {
        this.a = ku3Var;
        this.b = ys4Var;
    }

    @Override // com.snap.camerakit.internal.at0
    public final void a(long j) {
        if (xc1.b(j)) {
            vl3.b(this, j);
        }
    }

    @Override // com.snap.camerakit.internal.at0
    public final void b() {
        if (this.g) {
            return;
        }
        this.g = true;
        this.b.I(this);
    }

    public final void c(Object obj, long j) {
        if (this.g) {
            return;
        }
        if (!this.f) {
            synchronized (this) {
                try {
                    if (this.g) {
                        return;
                    }
                    if (this.h == j) {
                        return;
                    }
                    if (this.d) {
                        u91 u91Var = this.e;
                        if (u91Var == null) {
                            u91Var = new u91();
                            this.e = u91Var;
                        }
                        u91Var.b(obj);
                        return;
                    }
                    this.c = true;
                    this.f = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        b(obj);
    }

    public final void a() {
        u91 u91Var;
        while (!this.g) {
            synchronized (this) {
                try {
                    u91Var = this.e;
                    if (u91Var == null) {
                        this.d = false;
                        return;
                    }
                    this.e = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            u91Var.a(this);
        }
    }

    @Override // com.snap.camerakit.internal.b31
    public final boolean b(Object obj) {
        if (this.g) {
            return true;
        }
        if (obj == l.COMPLETE) {
            this.a.a();
            return true;
        }
        if (obj instanceof ps5) {
            this.a.a(((ps5) obj).a);
            return true;
        }
        long j = get();
        if (j != 0) {
            this.a.a(obj);
            if (j == LongCompanionObject.MAX_VALUE) {
                return false;
            }
            decrementAndGet();
            return false;
        }
        b();
        this.a.a((Throwable) new i16("Could not deliver value due to lack of requests"));
        return true;
    }
}
