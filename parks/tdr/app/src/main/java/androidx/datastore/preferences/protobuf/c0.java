package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: compiled from: ProtobufArrayList.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class c0<E> extends AbstractC0806c<E> implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final c0<Object> f8745d = new c0<>(new Object[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private E[] f8746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8747c;

    private c0(E[] eArr, int i5, boolean z4) {
        super(z4);
        this.f8746b = eArr;
        this.f8747c = i5;
    }

    private static <E> E[] d(int i5) {
        return (E[]) new Object[i5];
    }

    public static <E> c0<E> g() {
        return (c0<E>) f8745d;
    }

    private void h(int i5) {
        if (i5 < 0 || i5 >= this.f8747c) {
            throw new IndexOutOfBoundsException(i(i5));
        }
    }

    private String i(int i5) {
        return "Index:" + i5 + ", Size:" + this.f8747c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e5) {
        a();
        int i5 = this.f8747c;
        E[] eArr = this.f8746b;
        if (i5 == eArr.length) {
            this.f8746b = (E[]) Arrays.copyOf(eArr, ((i5 * 3) / 2) + 1);
        }
        E[] eArr2 = this.f8746b;
        int i6 = this.f8747c;
        this.f8747c = i6 + 1;
        eArr2[i6] = e5;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i5) {
        h(i5);
        return this.f8746b[i5];
    }

    @Override // androidx.datastore.preferences.protobuf.C0827y.i
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public c0<E> H(int i5) {
        if (i5 >= this.f8747c) {
            return new c0<>(Arrays.copyOf(this.f8746b, i5), this.f8747c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0806c, java.util.AbstractList, java.util.List
    public E remove(int i5) {
        a();
        h(i5);
        E[] eArr = this.f8746b;
        E e5 = eArr[i5];
        int i6 = this.f8747c;
        if (i5 < i6 - 1) {
            System.arraycopy(eArr, i5 + 1, eArr, i5, (i6 - i5) - 1);
        }
        this.f8747c--;
        ((AbstractList) this).modCount++;
        return e5;
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int i5, E e5) {
        a();
        h(i5);
        E[] eArr = this.f8746b;
        E e6 = eArr[i5];
        eArr[i5] = e5;
        ((AbstractList) this).modCount++;
        return e6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f8747c;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i5, E e5) {
        int i6;
        a();
        if (i5 >= 0 && i5 <= (i6 = this.f8747c)) {
            E[] eArr = this.f8746b;
            if (i6 < eArr.length) {
                System.arraycopy(eArr, i5, eArr, i5 + 1, i6 - i5);
            } else {
                E[] eArr2 = (E[]) d(((i6 * 3) / 2) + 1);
                System.arraycopy(this.f8746b, 0, eArr2, 0, i5);
                System.arraycopy(this.f8746b, i5, eArr2, i5 + 1, this.f8747c - i5);
                this.f8746b = eArr2;
            }
            this.f8746b[i5] = e5;
            this.f8747c++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(i(i5));
    }
}
