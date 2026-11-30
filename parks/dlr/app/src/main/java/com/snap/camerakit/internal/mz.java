package com.snap.camerakit.internal;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mz extends a91 implements RandomAccess {
    public static final mz d;
    public Object[] b;
    public int c;

    static {
        mz mzVar = new mz(0, new Object[0]);
        d = mzVar;
        mzVar.a = false;
    }

    public mz(int i, Object[] objArr) {
        this.b = objArr;
        this.c = i;
    }

    @Override // com.snap.camerakit.internal.a91, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        a();
        int i = this.c;
        Object[] objArr = this.b;
        if (i == objArr.length) {
            this.b = Arrays.copyOf(objArr, ((i * 3) / 2) + 1);
        }
        Object[] objArr2 = this.b;
        int i2 = this.c;
        this.c = i2 + 1;
        objArr2[i2] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.snap.camerakit.internal.b75
    public final b75 c(int i) {
        if (i < this.c) {
            throw new IllegalArgumentException();
        }
        return new mz(this.c, Arrays.copyOf(this.b, i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        if (i >= 0 && i < this.c) {
            return this.b[i];
        }
        StringBuilder sbA = k71.a("Index:", i, ", Size:");
        sbA.append(this.c);
        throw new IndexOutOfBoundsException(sbA.toString());
    }

    @Override // com.snap.camerakit.internal.a91, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        int i2;
        a();
        if (i < 0 || i >= (i2 = this.c)) {
            StringBuilder sbA = k71.a("Index:", i, ", Size:");
            sbA.append(this.c);
            throw new IndexOutOfBoundsException(sbA.toString());
        }
        Object[] objArr = this.b;
        Object obj = objArr[i];
        if (i < i2 - 1) {
            System.arraycopy(objArr, i + 1, objArr, i, (i2 - i) - 1);
        }
        this.c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        a();
        if (i < 0 || i >= this.c) {
            StringBuilder sbA = k71.a("Index:", i, ", Size:");
            sbA.append(this.c);
            throw new IndexOutOfBoundsException(sbA.toString());
        }
        Object[] objArr = this.b;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        a();
        if (i >= 0 && i <= (i2 = this.c)) {
            Object[] objArr = this.b;
            if (i2 < objArr.length) {
                System.arraycopy(objArr, i, objArr, i + 1, i2 - i);
            } else {
                Object[] objArr2 = new Object[((i2 * 3) / 2) + 1];
                System.arraycopy(objArr, 0, objArr2, 0, i);
                System.arraycopy(this.b, i, objArr2, i + 1, this.c - i);
                this.b = objArr2;
            }
            this.b[i] = obj;
            this.c++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder sbA = k71.a("Index:", i, ", Size:");
        sbA.append(this.c);
        throw new IndexOutOfBoundsException(sbA.toString());
    }
}
