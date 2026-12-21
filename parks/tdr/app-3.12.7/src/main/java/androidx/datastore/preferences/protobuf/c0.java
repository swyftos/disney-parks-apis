package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: compiled from: ProtobufArrayList.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class c0<E> extends AbstractC2279c<E> implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final c0<Object> f18097d = new c0<>(new Object[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private E[] f18098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f18099c;

    private c0(E[] eArr, int i10, boolean z10) {
        super(z10);
        this.f18098b = eArr;
        this.f18099c = i10;
    }

    private static <E> E[] d(int i10) {
        return (E[]) new Object[i10];
    }

    public static <E> c0<E> g() {
        return (c0<E>) f18097d;
    }

    private void h(int i10) {
        if (i10 < 0 || i10 >= this.f18099c) {
            throw new IndexOutOfBoundsException(i(i10));
        }
    }

    private String i(int i10) {
        return "Index:" + i10 + ", Size:" + this.f18099c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e10) {
        a();
        int i10 = this.f18099c;
        E[] eArr = this.f18098b;
        if (i10 == eArr.length) {
            this.f18098b = (E[]) Arrays.copyOf(eArr, ((i10 * 3) / 2) + 1);
        }
        E[] eArr2 = this.f18098b;
        int i11 = this.f18099c;
        this.f18099c = i11 + 1;
        eArr2[i11] = e10;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i10) {
        h(i10);
        return this.f18098b[i10];
    }

    @Override // androidx.datastore.preferences.protobuf.C2300y.i
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public c0<E> F(int i10) {
        if (i10 >= this.f18099c) {
            return new c0<>(Arrays.copyOf(this.f18098b, i10), this.f18099c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2279c, java.util.AbstractList, java.util.List
    public E remove(int i10) {
        a();
        h(i10);
        E[] eArr = this.f18098b;
        E e10 = eArr[i10];
        int i11 = this.f18099c;
        if (i10 < i11 - 1) {
            System.arraycopy(eArr, i10 + 1, eArr, i10, (i11 - i10) - 1);
        }
        this.f18099c--;
        ((AbstractList) this).modCount++;
        return e10;
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int i10, E e10) {
        a();
        h(i10);
        E[] eArr = this.f18098b;
        E e11 = eArr[i10];
        eArr[i10] = e10;
        ((AbstractList) this).modCount++;
        return e11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f18099c;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, E e10) {
        int i11;
        a();
        if (i10 >= 0 && i10 <= (i11 = this.f18099c)) {
            E[] eArr = this.f18098b;
            if (i11 < eArr.length) {
                System.arraycopy(eArr, i10, eArr, i10 + 1, i11 - i10);
            } else {
                E[] eArr2 = (E[]) d(((i11 * 3) / 2) + 1);
                System.arraycopy(this.f18098b, 0, eArr2, 0, i10);
                System.arraycopy(this.f18098b, i10, eArr2, i10 + 1, this.f18099c - i10);
                this.f18098b = eArr2;
            }
            this.f18098b[i10] = e10;
            this.f18099c++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(i(i10));
    }
}
