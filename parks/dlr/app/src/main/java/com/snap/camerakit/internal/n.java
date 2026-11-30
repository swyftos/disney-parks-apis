package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class n extends vy4 {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public n(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // com.snap.camerakit.internal.vy4
    public final void a(m40 m40Var, m40 m40Var2) {
        this.b.lazySet(m40Var, m40Var2);
    }

    @Override // com.snap.camerakit.internal.vy4
    public final void b(m40 m40Var, Thread thread) {
        this.a.lazySet(m40Var, thread);
    }

    @Override // com.snap.camerakit.internal.vy4
    public final boolean c(je0 je0Var, m40 m40Var, m40 m40Var2) {
        return androidx.concurrent.futures.b.a(this.c, je0Var, m40Var, m40Var2);
    }

    @Override // com.snap.camerakit.internal.vy4
    public final boolean d(je0 je0Var, s26 s26Var) {
        return androidx.concurrent.futures.b.a(this.d, je0Var, s26Var, s26.b);
    }

    @Override // com.snap.camerakit.internal.vy4
    public final boolean e(je0 je0Var, Object obj, Object obj2) {
        return androidx.concurrent.futures.b.a(this.e, je0Var, obj, obj2);
    }
}
