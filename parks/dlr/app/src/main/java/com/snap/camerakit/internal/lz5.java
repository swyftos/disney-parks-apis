package com.snap.camerakit.internal;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lz5 extends xz3 {
    public final transient wf d;
    public final transient Object[] e;
    public final transient int f;

    public lz5(wf wfVar, Object[] objArr, int i) {
        this.d = wfVar;
        this.e = objArr;
        this.f = i;
    }

    @Override // com.snap.camerakit.internal.lq1
    public final int a(int i, Object[] objArr) {
        return d().a(i, objArr);
    }

    @Override // com.snap.camerakit.internal.lq1, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.d.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.snap.camerakit.internal.lq1
    public final boolean e() {
        return true;
    }

    @Override // com.snap.camerakit.internal.xz3
    public final u43 i() {
        return new fp5(this);
    }

    @Override // com.snap.camerakit.internal.xz3
    /* JADX INFO: renamed from: k */
    public final ee3 iterator() {
        return d().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f;
    }
}
