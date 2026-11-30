package com.snap.camerakit.internal;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class f90 extends fj0 {
    public final gr b;
    public final zy c;
    public int d;
    public final ReentrantLock e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f90(gr grVar, zy zyVar) {
        super(zyVar);
        vc0.j(grVar, "uri");
        this.b = grVar;
        this.c = zyVar;
        this.d = 1;
        this.e = new ReentrantLock();
    }

    @Override // com.snap.camerakit.internal.fj0
    public final void b() {
        ReentrantLock reentrantLock = this.e;
        reentrantLock.lock();
        try {
            this.d++;
            r90 r90Var = fu0.a;
            r90Var.a("DefaultCoreResourceManager", "restore, uri=" + this.b + ", refCount=" + this.d, new Object[0]);
            if (this.d == 1 && this.c != null) {
                r90Var.a("DefaultCoreResourceManager", "restore, openerRestore, uri=" + this.b + ", refCount=" + this.d, new Object[0]);
                this.c.b();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        ReentrantLock reentrantLock = this.e;
        reentrantLock.lock();
        try {
            this.d--;
            r90 r90Var = fu0.a;
            r90Var.a("DefaultCoreResourceManager", "dispose, uri=" + this.b + ", refCount=" + this.d, new Object[0]);
            if (this.d <= 0) {
                r90Var.a("DefaultCoreResourceManager", "dispose, openerDispose, uri=" + this.b + ", refCount=" + this.d, new Object[0]);
                this.c.c();
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
