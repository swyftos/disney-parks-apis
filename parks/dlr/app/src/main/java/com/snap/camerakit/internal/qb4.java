package com.snap.camerakit.internal;

import java.io.Closeable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qb4 implements com.snap.camerakit.e, d03 {
    public final dk0.t a;
    public final bd4 b;
    public final boolean c;
    public final a5 d;
    public final AtomicReference e = new AtomicReference();
    public final ReentrantLock f;
    public final Condition g;
    public final et4 h;

    public qb4(dk0.t tVar, bd4 bd4Var, boolean z, a5 a5Var) {
        this.a = tVar;
        this.b = bd4Var;
        this.c = z;
        this.d = a5Var;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f = reentrantLock;
        this.g = reentrantLock.newCondition();
        this.h = new et4(k14.b);
    }

    public static final void d(qb4 qb4Var) {
        vc0.j(qb4Var, "this$0");
        ReentrantLock reentrantLock = qb4Var.f;
        reentrantLock.lock();
        try {
            if (qb4Var.e.get() == null) {
                qb4Var.g.signalAll();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public static final void e(qb4 qb4Var, com.snap.camerakit.e.a aVar) {
        vc0.j(qb4Var, "this$0");
        vc0.j(aVar, "$input");
        ReentrantLock reentrantLock = qb4Var.f;
        reentrantLock.lock();
        try {
            if (!a0.d1.a(qb4Var.e, aVar, (Object) null)) {
                fu0.a.f("DefaultLensMediaProcessor", "Closed already.", new Object[0]);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public static final void f(final qb4 qb4Var, oj5 oj5Var) {
        vc0.j(qb4Var, "this$0");
        vc0.j(oj5Var, "emitter");
        bs3 bs3Var = (bs3) oj5Var;
        d04.b(bs3Var, gc0.i(new jz4() { // from class: com.snap.camerakit.internal.pb4
            @Override // com.snap.camerakit.internal.jz4
            public final void run() {
                qb4.d(this.a);
            }
        }));
        ReentrantLock reentrantLock = qb4Var.f;
        reentrantLock.lock();
        while (!d04.a((gc0) ((bs3) oj5Var).get()) && qb4Var.e.get() == null) {
            try {
                qb4Var.g.await();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        reentrantLock.unlock();
        com.snap.camerakit.e.a aVar = (com.snap.camerakit.e.a) qb4Var.e.get();
        if (aVar != null) {
            bs3Var.a(aVar);
        }
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        return rf2.a(this);
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        return this.b.v0(new pb2(this)).i(oi4.d, oi4.e, oi4.c);
    }

    public final Closeable connectInput(final com.snap.camerakit.e.a aVar) {
        vc0.j(aVar, "input");
        if (!this.c) {
            bd4 bd4Var = this.b;
            x53 x53Var = (x53) this.h.getValue();
            x53Var.getClass();
            return ki1.c(bd4.u(va1.a, new vj5(x53Var), bd4Var).v0(new zv2(aVar)).i(oi4.d, oi4.e, oi4.c));
        }
        ReentrantLock reentrantLock = this.f;
        reentrantLock.lock();
        try {
            if (!a0.d1.a(this.e, (Object) null, aVar)) {
                throw new IllegalStateException("MediaProcessor does not support multiple concurrent inputs.");
            }
            this.g.signalAll();
            reentrantLock.unlock();
            return new Closeable() { // from class: com.snap.camerakit.internal.nb4
                @Override // java.io.Closeable, java.lang.AutoCloseable
                public final void close() {
                    qb4.e(this.a, aVar);
                }
            };
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final bd4 b(sp5 sp5Var) {
        return bd4.r(new u0() { // from class: com.snap.camerakit.internal.ob4
            @Override // com.snap.camerakit.internal.u0
            public final void a(oj5 oj5Var) {
                qb4.f(this.a, oj5Var);
            }
        }).R(this.d.g).v0(new qq3(sp5Var));
    }
}
