package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ad4 extends a91 implements ap4, RandomAccess {
    public final ArrayList b;

    static {
        new ad4(10).a = false;
    }

    public ad4(int i) {
        this.b = new ArrayList(i);
    }

    @Override // com.snap.camerakit.internal.ap4
    public final void J0(cy3 cy3Var) {
        a();
        this.b.add(cy3Var);
        ((AbstractList) this).modCount++;
    }

    @Override // com.snap.camerakit.internal.ap4
    public final Object a(int i) {
        return this.b.get(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        a();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.snap.camerakit.internal.a91, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }

    @Override // com.snap.camerakit.internal.ap4
    public final ap4 b() {
        return this.a ? new x94(this) : this;
    }

    @Override // com.snap.camerakit.internal.b75
    public final b75 c(int i) {
        if (i < this.b.size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(this.b);
        return new ad4(arrayList);
    }

    @Override // com.snap.camerakit.internal.a91, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        a();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.snap.camerakit.internal.ap4
    public final List f() {
        return Collections.unmodifiableList(this.b);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        Object obj = this.b.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof cy3)) {
            byte[] bArr = (byte[]) obj;
            String strA = bh5.a(bArr);
            if (pk2.a.c(bArr, 0, bArr.length) == 0) {
                this.b.set(i, strA);
            }
            return strA;
        }
        cy3 cy3Var = (cy3) obj;
        String strD = cy3Var.size() == 0 ? Utils.Str.EMPTY_STRING : cy3Var.d(bh5.a);
        a33 a33Var = (a33) cy3Var;
        int iH = a33Var.h();
        if (pk2.a.c(a33Var.d, iH, a33Var.size() + iH) == 0) {
            this.b.set(i, strD);
        }
        return strD;
    }

    @Override // com.snap.camerakit.internal.a91, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        a();
        Object objRemove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (objRemove instanceof String) {
            return (String) objRemove;
        }
        if (!(objRemove instanceof cy3)) {
            return bh5.a((byte[]) objRemove);
        }
        cy3 cy3Var = (cy3) objRemove;
        return cy3Var.size() == 0 ? Utils.Str.EMPTY_STRING : cy3Var.d(bh5.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        a();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof cy3)) {
            return bh5.a((byte[]) obj2);
        }
        cy3 cy3Var = (cy3) obj2;
        return cy3Var.size() == 0 ? Utils.Str.EMPTY_STRING : cy3Var.d(bh5.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // com.snap.camerakit.internal.a91, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        a();
        if (collection instanceof ap4) {
            collection = ((ap4) collection).f();
        }
        boolean zAddAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    public ad4(ArrayList arrayList) {
        this.b = arrayList;
    }
}
