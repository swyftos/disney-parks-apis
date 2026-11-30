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

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
class u<E> extends AbstractSet<E> implements Serializable {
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
            this.a = u.this.d;
            this.b = u.this.o();
        }

        private void a() {
            if (u.this.d != this.a) {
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
            E e = (E) u.this.l(i);
            this.b = u.this.p(this.b);
            return e;
        }

        @Override // java.util.Iterator
        public void remove() {
            a();
            r.d(this.c >= 0);
            b();
            u uVar = u.this;
            uVar.remove(uVar.l(this.c));
            this.b = u.this.e(this.b, this.c);
            this.c = -1;
        }
    }

    u(int i) {
        s(i);
    }

    private Object A() {
        Object obj = this.a;
        Objects.requireNonNull(obj);
        return obj;
    }

    private void C(int i) {
        int iMin;
        int length = z().length;
        if (i <= length || (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) == length) {
            return;
        }
        B(iMin);
    }

    private int D(int i, int i2, int i3, int i4) {
        Object objA = v.a(i2);
        int i5 = i2 - 1;
        if (i4 != 0) {
            v.i(objA, i3 & i5, i4 + 1);
        }
        Object objA2 = A();
        int[] iArrZ = z();
        for (int i6 = 0; i6 <= i; i6++) {
            int iH = v.h(objA2, i6);
            while (iH != 0) {
                int i7 = iH - 1;
                int i8 = iArrZ[i7];
                int iB = v.b(i8, i) | i6;
                int i9 = iB & i5;
                int iH2 = v.h(objA, i9);
                v.i(objA, i9, iH);
                iArrZ[i7] = v.d(iB, iH2, i5);
                iH = v.c(i8, i);
            }
        }
        this.a = objA;
        G(i5);
        return i5;
    }

    private void E(int i, E e) {
        y()[i] = e;
    }

    private void F(int i, int i2) {
        z()[i] = i2;
    }

    private void G(int i) {
        this.d = v.d(this.d, 32 - Integer.numberOfLeadingZeros(i), 31);
    }

    private Set<E> i(int i) {
        return new LinkedHashSet(i, 1.0f);
    }

    public static <E> u<E> j(int i) {
        return new u<>(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public E l(int i) {
        return (E) y()[i];
    }

    private int m(int i) {
        return z()[i];
    }

    private int q() {
        return (1 << (this.d & 31)) - 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i = objectInputStream.readInt();
        if (i < 0) {
            throw new InvalidObjectException("Invalid size: " + i);
        }
        s(i);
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

    private Object[] y() {
        Object[] objArr = this.c;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    private int[] z() {
        int[] iArr = this.b;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    void B(int i) {
        this.b = Arrays.copyOf(z(), i);
        this.c = Arrays.copyOf(y(), i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(E e) {
        if (x()) {
            g();
        }
        Set<E> setK = k();
        if (setK != null) {
            return setK.add(e);
        }
        int[] iArrZ = z();
        Object[] objArrY = y();
        int i = this.e;
        int i2 = i + 1;
        int iD = q0.d(e);
        int iQ = q();
        int i3 = iD & iQ;
        int iH = v.h(A(), i3);
        if (iH != 0) {
            int iB = v.b(iD, iQ);
            int i4 = 0;
            while (true) {
                int i5 = iH - 1;
                int i6 = iArrZ[i5];
                if (v.b(i6, iQ) == iB && com.google.common.base.o.a(e, objArrY[i5])) {
                    return false;
                }
                int iC = v.c(i6, iQ);
                i4++;
                if (iC != 0) {
                    iH = iC;
                } else {
                    if (i4 >= 9) {
                        return h().add(e);
                    }
                    if (i2 > iQ) {
                        iQ = D(iQ, v.e(iQ), iD, i);
                    } else {
                        iArrZ[i5] = v.d(i6, i2, iQ);
                    }
                }
            }
        } else if (i2 > iQ) {
            iQ = D(iQ, v.e(iQ), iD, i);
        } else {
            v.i(A(), i3, i2);
        }
        C(i2);
        t(i, e, iD, iQ);
        this.e = i2;
        r();
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (x()) {
            return;
        }
        r();
        Set<E> setK = k();
        if (setK != null) {
            this.d = com.google.common.primitives.g.h(size(), 3, 1073741823);
            setK.clear();
            this.a = null;
            this.e = 0;
            return;
        }
        Arrays.fill(y(), 0, this.e, (Object) null);
        v.g(A());
        Arrays.fill(z(), 0, this.e, 0);
        this.e = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (x()) {
            return false;
        }
        Set<E> setK = k();
        if (setK != null) {
            return setK.contains(obj);
        }
        int iD = q0.d(obj);
        int iQ = q();
        int iH = v.h(A(), iD & iQ);
        if (iH == 0) {
            return false;
        }
        int iB = v.b(iD, iQ);
        do {
            int i = iH - 1;
            int iM = m(i);
            if (v.b(iM, iQ) == iB && com.google.common.base.o.a(obj, l(i))) {
                return true;
            }
            iH = v.c(iM, iQ);
        } while (iH != 0);
        return false;
    }

    int e(int i, int i2) {
        return i - 1;
    }

    int g() {
        com.google.common.base.s.z(x(), "Arrays already allocated");
        int i = this.d;
        int iJ = v.j(i);
        this.a = v.a(iJ);
        G(iJ - 1);
        this.b = new int[i];
        this.c = new Object[i];
        return i;
    }

    Set<E> h() {
        Set<E> setI = i(q() + 1);
        int iO = o();
        while (iO >= 0) {
            setI.add(l(iO));
            iO = p(iO);
        }
        this.a = setI;
        this.b = null;
        this.c = null;
        r();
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

    int o() {
        return isEmpty() ? -1 : 0;
    }

    int p(int i) {
        int i2 = i + 1;
        if (i2 < this.e) {
            return i2;
        }
        return -1;
    }

    void r() {
        this.d += 32;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        if (x()) {
            return false;
        }
        Set<E> setK = k();
        if (setK != null) {
            return setK.remove(obj);
        }
        int iQ = q();
        int iF = v.f(obj, null, iQ, A(), z(), y(), null);
        if (iF == -1) {
            return false;
        }
        v(iF, iQ);
        this.e--;
        r();
        return true;
    }

    void s(int i) {
        com.google.common.base.s.e(i >= 0, "Expected size must be >= 0");
        this.d = com.google.common.primitives.g.h(i, 1, 1073741823);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        Set<E> setK = k();
        return setK != null ? setK.size() : this.e;
    }

    void t(int i, E e, int i2, int i3) {
        F(i, v.d(i2, 0, i3));
        E(i, e);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        if (x()) {
            return new Object[0];
        }
        Set<E> setK = k();
        return setK != null ? setK.toArray() : Arrays.copyOf(y(), this.e);
    }

    void v(int i, int i2) {
        Object objA = A();
        int[] iArrZ = z();
        Object[] objArrY = y();
        int size = size();
        int i3 = size - 1;
        if (i >= i3) {
            objArrY[i] = null;
            iArrZ[i] = 0;
            return;
        }
        Object obj = objArrY[i3];
        objArrY[i] = obj;
        objArrY[i3] = null;
        iArrZ[i] = iArrZ[i3];
        iArrZ[i3] = 0;
        int iD = q0.d(obj) & i2;
        int iH = v.h(objA, iD);
        if (iH == size) {
            v.i(objA, iD, i + 1);
            return;
        }
        while (true) {
            int i4 = iH - 1;
            int i5 = iArrZ[i4];
            int iC = v.c(i5, i2);
            if (iC == size) {
                iArrZ[i4] = v.d(i5, i + 1, i2);
                return;
            }
            iH = iC;
        }
    }

    boolean x() {
        return this.a == null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        if (x()) {
            if (tArr.length > 0) {
                tArr[0] = null;
            }
            return tArr;
        }
        Set<E> setK = k();
        if (setK != null) {
            return (T[]) setK.toArray(tArr);
        }
        return (T[]) b2.h(y(), 0, this.e, tArr);
    }
}
