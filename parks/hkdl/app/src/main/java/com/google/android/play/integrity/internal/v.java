package com.google.android.play.integrity.internal;

import java.util.Iterator;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class v extends t {
    private static final Object[] e;
    static final v f;
    final transient Object[] c;
    final transient Object[] d;

    static {
        Object[] objArr = new Object[0];
        e = objArr;
        f = new v(objArr, 0, objArr, 0, 0);
    }

    v(Object[] objArr, int i, Object[] objArr2, int i2, int i3) {
        this.c = objArr;
        this.d = objArr2;
    }

    @Override // com.google.android.play.integrity.internal.p
    final int a(Object[] objArr, int i) {
        System.arraycopy(this.c, 0, objArr, 0, 0);
        return 0;
    }

    @Override // com.google.android.play.integrity.internal.p
    final int c() {
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        int length = this.d.length;
        return false;
    }

    @Override // com.google.android.play.integrity.internal.p
    final int d() {
        return 0;
    }

    @Override // com.google.android.play.integrity.internal.p
    final Object[] e() {
        return this.c;
    }

    @Override // com.google.android.play.integrity.internal.t
    final s g() {
        int i = s.c;
        return u.e;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return 0;
    }

    @Override // com.google.android.play.integrity.internal.t
    final boolean i() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return f().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 0;
    }
}
