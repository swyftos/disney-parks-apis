package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class d96 extends xz3 {
    public final transient wf d;
    public final transient u5 e;

    public d96(wf wfVar, u5 u5Var) {
        this.d = wfVar;
        this.e = u5Var;
    }

    @Override // com.snap.camerakit.internal.lq1
    public final int a(int i, Object[] objArr) {
        return this.e.a(i, objArr);
    }

    @Override // com.snap.camerakit.internal.lq1, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.d.get(obj) != null;
    }

    @Override // com.snap.camerakit.internal.xz3, com.snap.camerakit.internal.lq1
    public final u43 d() {
        return this.e;
    }

    @Override // com.snap.camerakit.internal.lq1
    public final boolean e() {
        return true;
    }

    @Override // com.snap.camerakit.internal.xz3
    /* JADX INFO: renamed from: k */
    public final ee3 iterator() {
        return this.e.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.d.f;
    }
}
