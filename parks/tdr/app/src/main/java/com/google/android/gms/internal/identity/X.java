package com.google.android.gms.internal.identity;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class X extends W {
    static final W e = new X(new Object[0], 0);
    final transient Object[] c;
    private final transient int d;

    X(Object[] objArr, int i) {
        this.c = objArr;
        this.d = i;
    }

    @Override // com.google.android.gms.internal.identity.T
    final Object[] d() {
        return this.c;
    }

    @Override // com.google.android.gms.internal.identity.T
    final int g() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i) {
        P.c(i, this.d, "index");
        Object obj = this.c[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // com.google.android.gms.internal.identity.T
    final int h() {
        return this.d;
    }

    @Override // com.google.android.gms.internal.identity.T
    final boolean j() {
        return false;
    }

    @Override // com.google.android.gms.internal.identity.W, com.google.android.gms.internal.identity.T
    final int k(Object[] objArr, int i) {
        System.arraycopy(this.c, 0, objArr, 0, this.d);
        return this.d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
