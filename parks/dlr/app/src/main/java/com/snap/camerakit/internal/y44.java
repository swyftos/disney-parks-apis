package com.snap.camerakit.internal;

import java.util.Collection;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class y44 implements ik3, gc0 {
    public final p1 a;
    public Collection b;
    public gc0 c;

    public y44(p1 p1Var, Collection collection) {
        this.a = p1Var;
        this.b = collection;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        this.b.add(obj);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        if (d04.a(this.c, gc0Var)) {
            this.c = gc0Var;
            this.a.c(this);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.c.o();
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        this.b = null;
        this.a.a(th);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        Collection collection = this.b;
        this.b = null;
        this.a.b(collection);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.c.c();
    }
}
