package com.google.android.play.integrity.internal;

import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class u extends s {
    static final s e = new u(new Object[0], 0);
    final transient Object[] d;

    u(Object[] objArr, int i) {
        this.d = objArr;
    }

    @Override // com.google.android.play.integrity.internal.s, com.google.android.play.integrity.internal.p
    final int a(Object[] objArr, int i) {
        System.arraycopy(this.d, 0, objArr, 0, 0);
        return 0;
    }

    @Override // com.google.android.play.integrity.internal.p
    final int c() {
        return 0;
    }

    @Override // com.google.android.play.integrity.internal.p
    final int d() {
        return 0;
    }

    @Override // com.google.android.play.integrity.internal.p
    final Object[] e() {
        return this.d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        m.a(i, 0, "index");
        Object obj = this.d[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return 0;
    }
}
