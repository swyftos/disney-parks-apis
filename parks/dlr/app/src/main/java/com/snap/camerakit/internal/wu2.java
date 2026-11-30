package com.snap.camerakit.internal;

import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wu2 extends u43 {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ u43 e;

    public wu2(u43 u43Var, int i, int i2) {
        this.e = u43Var;
        this.c = i;
        this.d = i2;
    }

    @Override // com.snap.camerakit.internal.lq1
    public final boolean e() {
        return true;
    }

    @Override // com.snap.camerakit.internal.u43, java.util.List
    /* JADX INFO: renamed from: f */
    public final u43 subList(int i, int i2) {
        gt0.d(i, i2, this.d);
        u43 u43Var = this.e;
        int i3 = this.c;
        return u43Var.subList(i + i3, i2 + i3);
    }

    @Override // java.util.List
    public final Object get(int i) {
        gt0.c(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // com.snap.camerakit.internal.u43, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // com.snap.camerakit.internal.u43, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }

    @Override // com.snap.camerakit.internal.u43, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
