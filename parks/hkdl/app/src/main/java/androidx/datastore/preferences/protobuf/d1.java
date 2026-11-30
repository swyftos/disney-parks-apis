package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
final class d1<E> extends c<E> implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final d1<Object> f7703d = new d1<>(new Object[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private E[] f7704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f7705c;

    private d1(E[] eArr, int i6, boolean z6) {
        super(z6);
        this.f7704b = eArr;
        this.f7705c = i6;
    }

    private static <E> E[] c(int i6) {
        return (E[]) new Object[i6];
    }

    public static <E> d1<E> d() {
        return (d1<E>) f7703d;
    }

    private void e(int i6) {
        if (i6 < 0 || i6 >= this.f7705c) {
            throw new IndexOutOfBoundsException(f(i6));
        }
    }

    private String f(int i6) {
        return "Index:" + i6 + ", Size:" + this.f7705c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e7) {
        a();
        int i6 = this.f7705c;
        E[] eArr = this.f7704b;
        if (i6 == eArr.length) {
            this.f7704b = (E[]) Arrays.copyOf(eArr, ((i6 * 3) / 2) + 1);
        }
        E[] eArr2 = this.f7704b;
        int i7 = this.f7705c;
        this.f7705c = i7 + 1;
        eArr2[i7] = e7;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.z.f
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public d1<E> b(int i6) {
        if (i6 >= this.f7705c) {
            return new d1<>(Arrays.copyOf(this.f7704b, i6), this.f7705c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i6) {
        e(i6);
        return this.f7704b[i6];
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    public E remove(int i6) {
        a();
        e(i6);
        E[] eArr = this.f7704b;
        E e7 = eArr[i6];
        int i7 = this.f7705c;
        if (i6 < i7 - 1) {
            System.arraycopy(eArr, i6 + 1, eArr, i6, (i7 - i6) - 1);
        }
        this.f7705c--;
        ((AbstractList) this).modCount++;
        return e7;
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int i6, E e7) {
        a();
        e(i6);
        E[] eArr = this.f7704b;
        E e8 = eArr[i6];
        eArr[i6] = e7;
        ((AbstractList) this).modCount++;
        return e8;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f7705c;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i6, E e7) {
        int i7;
        a();
        if (i6 >= 0 && i6 <= (i7 = this.f7705c)) {
            E[] eArr = this.f7704b;
            if (i7 < eArr.length) {
                System.arraycopy(eArr, i6, eArr, i6 + 1, i7 - i6);
            } else {
                E[] eArr2 = (E[]) c(((i7 * 3) / 2) + 1);
                System.arraycopy(this.f7704b, 0, eArr2, 0, i6);
                System.arraycopy(this.f7704b, i6, eArr2, i6 + 1, this.f7705c - i6);
                this.f7704b = eArr2;
            }
            this.f7704b[i6] = e7;
            this.f7705c++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(f(i6));
    }
}
