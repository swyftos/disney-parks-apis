package com.snap.camerakit.internal;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class x94 extends AbstractList implements ap4, RandomAccess {
    public final ad4 a;

    public x94(ad4 ad4Var) {
        this.a = ad4Var;
    }

    @Override // com.snap.camerakit.internal.ap4
    public final void J0(cy3 cy3Var) {
        throw new UnsupportedOperationException();
    }

    @Override // com.snap.camerakit.internal.ap4
    public final Object a(int i) {
        return this.a.b.get(i);
    }

    @Override // com.snap.camerakit.internal.ap4
    public final ap4 b() {
        return this;
    }

    @Override // com.snap.camerakit.internal.ap4
    public final List f() {
        return Collections.unmodifiableList(this.a.b);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new gz3(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        return new ap3(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }
}
