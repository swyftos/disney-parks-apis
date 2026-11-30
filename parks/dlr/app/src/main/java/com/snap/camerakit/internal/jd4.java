package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jd4 extends ah5 {
    public final ip4 b;
    public final long c;
    public final Object d;
    public boolean e;
    public final AtomicBoolean f = new AtomicBoolean();

    public jd4(ip4 ip4Var, long j, Object obj) {
        this.b = ip4Var;
        this.c = j;
        this.d = obj;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        if (this.e) {
            return;
        }
        this.e = true;
        d04.a(this.a);
        b();
    }

    public final void b() {
        if (this.f.compareAndSet(false, true)) {
            ip4 ip4Var = this.b;
            long j = this.c;
            Object obj = this.d;
            if (j == ip4Var.e) {
                ip4Var.a.a(obj);
            }
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        if (this.e) {
            ud0.g(th);
            return;
        }
        this.e = true;
        ip4 ip4Var = this.b;
        d04.a(ip4Var.d);
        ip4Var.a.a(th);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        if (this.e) {
            return;
        }
        this.e = true;
        b();
    }
}
