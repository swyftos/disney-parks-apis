package com.google.common.collect;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes34.dex */
class w<E> extends AbstractSet<E> implements Serializable {
    private transient Object a;
    private transient int[] b;
    transient Object[] c;
    private transient int d;
    private transient int e;

    class a implements Iterator<E> {
        int a;
        int b;
        int c = -1;

        a() {
            this.a = w.this.d;
            this.b = w.this.p();
        }

        private void a() {
            if (w.this.d != this.a) {
                throw new ConcurrentModificationException();
            }
        }

        void b() {
            this.a += 32;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.b >= 0;
        }

        @Override // java.util.Iterator
        public E next() {
            a();
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int i = this.b;
            this.c = i;
            E e = (E) w.this.l(i);
            this.b = w.this.q(this.b);
            return e;
        }

        @Override // java.util.Iterator
        public void remove() {
            a();
            t.d(this.c >= 0);
            b();
            w wVar = w.this;
            wVar.remove(wVar.l(this.c));
            this.b = w.this.e(this.b, this.c);
            this.c = -1;
        }
    }

    w(int i) {
        t(i);
    }

    private void B(int i) {
        int iMin;
        int length = y().length;
        if (i <= length || (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) == length) {
            return;
        }
        A(iMin);
    }

    private int C(int i, int i2, int i3, int i4) {
        Object objA = x.a(i2);
        int i5 = i2 - 1;
        if (i4 != 0) {
            x.i(objA, i3 & i5, i4 + 1);
        }
        Object objZ = z();
        int[] iArrY = y();
        for (int i6 = 0; i6 <= i; i6++) {
            int iH = x.h(objZ, i6);
            while (iH != 0) {
                int i7 = iH - 1;
                int i8 = iArrY[i7];
                int iB = x.b(i8, i) | i6;
                int i9 = iB & i5;
                int iH2 = x.h(objA, i9);
                x.i(objA, i9, iH);
                iArrY[i7] = x.d(iB, iH2, i5);
                iH = x.c(i8, i);
            }
        }
        this.a = objA;
        F(i5);
        return i5;
    }

    private void D(int i, E e) {
        x()[i] = e;
    }

    private void E(int i, int i2) {
        y()[i] = i2;
    }

    private void F(int i) {
        this.d = x.d(this.d, 32 - Integer.numberOfLeadingZeros(i), 31);
    }

    private Set<E> i(int i) {
        return new LinkedHashSet(i, 1.0f);
    }

    public static <E> w<E> j(int i) {
        return new w<>(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public E l(int i) {
        return (E) x()[i];
    }

    private int o(int i) {
        return y()[i];
    }

    private int r() {
        return (1 << (this.d & 31)) - 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i = objectInputStream.readInt();
        if (i < 0) {
            throw new InvalidObjectException("Invalid size: " + i);
        }
        t(i);
        for (int i2 = 0; i2 < i; i2++) {
            add(objectInputStream.readObject());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            objectOutputStream.writeObject(it.next());
        }
    }

    private Object[] x() {
        Object[] objArr = this.c;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    private int[] y() {
        int[] iArr = this.b;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    private Object z() {
        Object obj = this.a;
        Objects.requireNonNull(obj);
        return obj;
    }

    void A(int i) {
        this.b = Arrays.copyOf(y(), i);
        this.c = Arrays.copyOf(x(), i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(E e) {
        if (w()) {
            g();
        }
        Set<E> setK = k();
        if (setK != null) {
            return setK.add(e);
        }
        int[] iArrY = y();
        Object[] objArrX = x();
        int i = this.e;
        int i2 = i + 1;
        int iD = t0.d(e);
        int iR = r();
        int i3 = iD & iR;
        int iH = x.h(z(), i3);
        if (iH != 0) {
            int iB = x.b(iD, iR);
            int i4 = 0;
            while (true) {
                int i5 = iH - 1;
                int i6 = iArrY[i5];
                if (x.b(i6, iR) == iB && com.google.common.base.o.a(e, objArrX[i5])) {
                    return false;
                }
                int iC = x.c(i6, iR);
                i4++;
                if (iC != 0) {
                    iH = iC;
                } else {
                    if (i4 >= 9) {
                        return h().add(e);
                    }
                    if (i2 > iR) {
                        iR = C(iR, x.e(iR), iD, i);
                    } else {
                        iArrY[i5] = x.d(i6, i2, iR);
                    }
                }
            }
        } else if (i2 > iR) {
            iR = C(iR, x.e(iR), iD, i);
        } else {
            x.i(z(), i3, i2);
        }
        B(i2);
        u(i, e, iD, iR);
        this.e = i2;
        s();
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (w()) {
            return;
        }
        s();
        Set<E> setK = k();
        if (setK != null) {
            this.d = com.google.common.primitives.g.h(size(), 3, 1073741823);
            setK.clear();
            this.a = null;
            this.e = 0;
            return;
        }
        Arrays.fill(x(), 0, this.e, (Object) null);
        x.g(z());
        Arrays.fill(y(), 0, this.e, 0);
        this.e = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (w()) {
            return false;
        }
        Set<E> setK = k();
        if (setK != null) {
            return setK.contains(obj);
        }
        int iD = t0.d(obj);
        int iR = r();
        int iH = x.h(z(), iD & iR);
        if (iH == 0) {
            return false;
        }
        int iB = x.b(iD, iR);
        do {
            int i = iH - 1;
            int iO = o(i);
            if (x.b(iO, iR) == iB && com.google.common.base.o.a(obj, l(i))) {
                return true;
            }
            iH = x.c(iO, iR);
        } while (iH != 0);
        return false;
    }

    int e(int i, int i2) {
        return i - 1;
    }

    int g() {
        com.google.common.base.s.z(w(), "Arrays already allocated");
        int i = this.d;
        int iJ = x.j(i);
        this.a = x.a(iJ);
        F(iJ - 1);
        this.b = new int[i];
        this.c = new Object[i];
        return i;
    }

    Set<E> h() {
        Set<E> setI = i(r() + 1);
        int iP = p();
        while (iP >= 0) {
            setI.add(l(iP));
            iP = q(iP);
        }
        this.a = setI;
        this.b = null;
        this.c = null;
        s();
        return setI;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        Set<E> setK = k();
        return setK != null ? setK.iterator() : new a();
    }

    Set<E> k() {
        Object obj = this.a;
        if (obj instanceof Set) {
            return (Set) obj;
        }
        return null;
    }

    int p() {
        return isEmpty() ? -1 : 0;
    }

    int q(int i) {
        int i2 = i + 1;
        if (i2 < this.e) {
            return i2;
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        if (w()) {
            return false;
        }
        Set<E> setK = k();
        if (setK != null) {
            return setK.remove(obj);
        }
        int iR = r();
        int iF = x.f(obj, null, iR, z(), y(), x(), null);
        if (iF == -1) {
            return false;
        }
        v(iF, iR);
        this.e--;
        s();
        return true;
    }

    void s() {
        this.d += 32;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        Set<E> setK = k();
        return setK != null ? setK.size() : this.e;
    }

    void t(int i) {
        com.google.common.base.s.e(i >= 0, "Expected size must be >= 0");
        this.d = com.google.common.primitives.g.h(i, 1, 1073741823);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        if (w()) {
            return new Object[0];
        }
        Set<E> setK = k();
        return setK != null ? setK.toArray() : Arrays.copyOf(x(), this.e);
    }

    void u(int i, E e, int i2, int i3) {
        E(i, x.d(i2, 0, i3));
        D(i, e);
    }

    void v(int i, int i2) {
        Object objZ = z();
        int[] iArrY = y();
        Object[] objArrX = x();
        int size = size();
        int i3 = size - 1;
        if (i >= i3) {
            objArrX[i] = null;
            iArrY[i] = 0;
            return;
        }
        Object obj = objArrX[i3];
        objArrX[i] = obj;
        objArrX[i3] = null;
        iArrY[i] = iArrY[i3];
        iArrY[i3] = 0;
        int iD = t0.d(obj) & i2;
        int iH = x.h(objZ, iD);
        if (iH == size) {
            x.i(objZ, iD, i + 1);
            return;
        }
        while (true) {
            int i4 = iH - 1;
            int i5 = iArrY[i4];
            int iC = x.c(i5, i2);
            if (iC == size) {
                iArrY[i4] = x.d(i5, i + 1, i2);
                return;
            }
            iH = iC;
        }
    }

    boolean w() {
        return this.a == null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        if (w()) {
            if (tArr.length > 0) {
                tArr[0] = null;
            }
            return tArr;
        }
        Set<E> setK = k();
        if (setK != null) {
            return (T[]) setK.toArray(tArr);
        }
        return (T[]) e2.h(x(), 0, this.e, tArr);
    }
}
