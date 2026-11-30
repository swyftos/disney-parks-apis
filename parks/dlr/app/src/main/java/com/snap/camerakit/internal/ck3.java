package com.snap.camerakit.internal;

import java.util.Collection;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ck3 implements ik3, gc0 {
    public final ik3 a;
    public gc0 b;
    public Collection c;

    public ck3(ik3 ik3Var, Collection collection) {
        this.a = ik3Var;
        this.c = collection;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        this.c.add(obj);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        if (d04.a(this.b, gc0Var)) {
            this.b = gc0Var;
            this.a.c(this);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.b.o();
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        this.c = null;
        this.a.a(th);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        Collection collection = this.c;
        this.c = null;
        this.a.a(collection);
        this.a.a();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.b.c();
    }
}
