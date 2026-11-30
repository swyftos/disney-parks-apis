package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
final class d1<E> extends c<E> implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final d1<Object> f7621d = new d1<>(new Object[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private E[] f7622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f7623c;

    private d1(E[] eArr, int i6, boolean z5) {
        super(z5);
        this.f7622b = eArr;
        this.f7623c = i6;
    }

    private static <E> E[] d(int i6) {
        return (E[]) new Object[i6];
    }

    public static <E> d1<E> e() {
        return (d1<E>) f7621d;
    }

    private void f(int i6) {
        if (i6 < 0 || i6 >= this.f7623c) {
            throw new IndexOutOfBoundsException(g(i6));
        }
    }

    private String g(int i6) {
        return "Index:" + i6 + ", Size:" + this.f7623c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e6) {
        a();
        int i6 = this.f7623c;
        E[] eArr = this.f7622b;
        if (i6 == eArr.length) {
            this.f7622b = (E[]) Arrays.copyOf(eArr, ((i6 * 3) / 2) + 1);
        }
        E[] eArr2 = this.f7622b;
        int i7 = this.f7623c;
        this.f7623c = i7 + 1;
        eArr2[i7] = e6;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i6) {
        f(i6);
        return this.f7622b[i6];
    }

    @Override // androidx.datastore.preferences.protobuf.z.f
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public d1<E> b(int i6) {
        if (i6 >= this.f7623c) {
            return new d1<>(Arrays.copyOf(this.f7622b, i6), this.f7623c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    public E remove(int i6) {
        a();
        f(i6);
        E[] eArr = this.f7622b;
        E e6 = eArr[i6];
        int i7 = this.f7623c;
        if (i6 < i7 - 1) {
            System.arraycopy(eArr, i6 + 1, eArr, i6, (i7 - i6) - 1);
        }
        this.f7623c--;
        ((AbstractList) this).modCount++;
        return e6;
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int i6, E e6) {
        a();
        f(i6);
        E[] eArr = this.f7622b;
        E e7 = eArr[i6];
        eArr[i6] = e6;
        ((AbstractList) this).modCount++;
        return e7;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f7623c;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i6, E e6) {
        int i7;
        a();
        if (i6 >= 0 && i6 <= (i7 = this.f7623c)) {
            E[] eArr = this.f7622b;
            if (i7 < eArr.length) {
                System.arraycopy(eArr, i6, eArr, i6 + 1, i7 - i6);
            } else {
                E[] eArr2 = (E[]) d(((i7 * 3) / 2) + 1);
                System.arraycopy(this.f7622b, 0, eArr2, 0, i6);
                System.arraycopy(this.f7622b, i6, eArr2, i6 + 1, this.f7623c - i6);
                this.f7622b = eArr2;
            }
            this.f7622b[i6] = e6;
            this.f7623c++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(g(i6));
    }
}
