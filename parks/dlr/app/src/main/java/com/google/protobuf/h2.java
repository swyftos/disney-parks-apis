package com.google.protobuf;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class h2 extends j {
    static final int[] j = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};
    private static final long serialVersionUID = 1;
    private final int e;
    private final j f;
    private final j g;
    private final int h;
    private final int i;

    class a extends j.c {
        final c a;
        j.g b = b();

        a() {
            this.a = new c(h2.this, null);
        }

        private j.g b() {
            if (this.a.hasNext()) {
                return this.a.next().iterator();
            }
            return null;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.b != null;
        }

        @Override // com.google.protobuf.j.g
        public byte nextByte() {
            j.g gVar = this.b;
            if (gVar == null) {
                throw new NoSuchElementException();
            }
            byte bNextByte = gVar.nextByte();
            if (!this.b.hasNext()) {
                this.b = b();
            }
            return bNextByte;
        }
    }

    private static final class c implements Iterator<j.i> {
        private final ArrayDeque<h2> a;
        private j.i b;

        /* synthetic */ c(j jVar, a aVar) {
            this(jVar);
        }

        private j.i a(j jVar) {
            while (jVar instanceof h2) {
                h2 h2Var = (h2) jVar;
                this.a.push(h2Var);
                jVar = h2Var.f;
            }
            return (j.i) jVar;
        }

        private j.i b() {
            j.i iVarA;
            do {
                ArrayDeque<h2> arrayDeque = this.a;
                if (arrayDeque == null || arrayDeque.isEmpty()) {
                    return null;
                }
                iVarA = a(this.a.pop().g);
            } while (iVarA.isEmpty());
            return iVarA;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public j.i next() {
            j.i iVar = this.b;
            if (iVar == null) {
                throw new NoSuchElementException();
            }
            this.b = b();
            return iVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.b != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private c(j jVar) {
            if (!(jVar instanceof h2)) {
                this.a = null;
                this.b = (j.i) jVar;
                return;
            }
            h2 h2Var = (h2) jVar;
            ArrayDeque<h2> arrayDeque = new ArrayDeque<>(h2Var.t());
            this.a = arrayDeque;
            arrayDeque.push(h2Var);
            this.b = a(h2Var.f);
        }
    }

    /* synthetic */ h2(j jVar, j jVar2, a aVar) {
        this(jVar, jVar2);
    }

    static j c0(j jVar, j jVar2) {
        if (jVar2.size() == 0) {
            return jVar;
        }
        if (jVar.size() == 0) {
            return jVar2;
        }
        int size = jVar.size() + jVar2.size();
        if (size < 128) {
            return e0(jVar, jVar2);
        }
        if (jVar instanceof h2) {
            h2 h2Var = (h2) jVar;
            if (h2Var.g.size() + jVar2.size() < 128) {
                return new h2(h2Var.f, e0(h2Var.g, jVar2));
            }
            if (h2Var.f.t() > h2Var.g.t() && h2Var.t() > jVar2.t()) {
                return new h2(h2Var.f, new h2(h2Var.g, jVar2));
            }
        }
        return size >= g0(Math.max(jVar.t(), jVar2.t()) + 1) ? new h2(jVar, jVar2) : new b(null).b(jVar, jVar2);
    }

    private static j e0(j jVar, j jVar2) {
        int size = jVar.size();
        int size2 = jVar2.size();
        byte[] bArr = new byte[size + size2];
        jVar.r(bArr, 0, 0, size);
        jVar2.r(bArr, 0, size, size2);
        return j.S(bArr);
    }

    private boolean f0(j jVar) {
        j.i next;
        a aVar = null;
        c cVar = new c(this, aVar);
        j.i next2 = cVar.next();
        c cVar2 = new c(jVar, aVar);
        j.i next3 = cVar2.next();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int size = next2.size() - i;
            int size2 = next3.size() - i2;
            int iMin = Math.min(size, size2);
            if (!(i == 0 ? next2.X(next3, i2, iMin) : next3.X(next2, i, iMin))) {
                return false;
            }
            i3 += iMin;
            int i4 = this.e;
            if (i3 >= i4) {
                if (i3 == i4) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == size) {
                next = cVar.next();
                i = 0;
            } else {
                i += iMin;
            }
            if (iMin == size2) {
                next2 = next2;
                next2 = next;
                next3 = cVar2.next();
                i2 = 0;
            } else {
                next2 = next2;
                next2 = next;
                i2 += iMin;
            }
        }
    }

    static int g0(int i) {
        int[] iArr = j;
        if (i >= iArr.length) {
            return Integer.MAX_VALUE;
        }
        return iArr[i];
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("RopeByteStream instances are not to be serialized directly");
    }

    @Override // com.google.protobuf.j
    public k B() {
        return k.j(a0(), true);
    }

    @Override // com.google.protobuf.j
    protected int C(int i, int i2, int i3) {
        int i4 = i2 + i3;
        int i5 = this.h;
        if (i4 <= i5) {
            return this.f.C(i, i2, i3);
        }
        if (i2 >= i5) {
            return this.g.C(i, i2 - i5, i3);
        }
        int i6 = i5 - i2;
        return this.g.C(this.f.C(i, i2, i6), 0, i3 - i6);
    }

    @Override // com.google.protobuf.j
    protected int D(int i, int i2, int i3) {
        int i4 = i2 + i3;
        int i5 = this.h;
        if (i4 <= i5) {
            return this.f.D(i, i2, i3);
        }
        if (i2 >= i5) {
            return this.g.D(i, i2 - i5, i3);
        }
        int i6 = i5 - i2;
        return this.g.D(this.f.D(i, i2, i6), 0, i3 - i6);
    }

    @Override // com.google.protobuf.j
    public j G(int i, int i2) {
        int iH = j.h(i, i2, this.e);
        if (iH == 0) {
            return j.b;
        }
        if (iH == this.e) {
            return this;
        }
        int i3 = this.h;
        if (i2 <= i3) {
            return this.f.G(i, i2);
        }
        return i >= i3 ? this.g.G(i - i3, i2 - i3) : new h2(this.f.F(i), this.g.G(0, i2 - this.h));
    }

    @Override // com.google.protobuf.j
    protected String L(Charset charset) {
        return new String(H(), charset);
    }

    @Override // com.google.protobuf.j
    void U(i iVar) throws IOException {
        this.f.U(iVar);
        this.g.U(iVar);
    }

    public List<ByteBuffer> a0() {
        ArrayList arrayList = new ArrayList();
        c cVar = new c(this, null);
        while (cVar.hasNext()) {
            arrayList.add(cVar.next().d());
        }
        return arrayList;
    }

    @Override // com.google.protobuf.j
    public ByteBuffer d() {
        return ByteBuffer.wrap(H()).asReadOnlyBuffer();
    }

    @Override // com.google.protobuf.j
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (this.e != jVar.size()) {
            return false;
        }
        if (this.e == 0) {
            return true;
        }
        int iE = E();
        int iE2 = jVar.E();
        if (iE == 0 || iE2 == 0 || iE == iE2) {
            return f0(jVar);
        }
        return false;
    }

    @Override // com.google.protobuf.j
    public byte f(int i) {
        j.g(i, this.e);
        return v(i);
    }

    @Override // com.google.protobuf.j
    protected void s(byte[] bArr, int i, int i2, int i3) {
        int i4 = i + i3;
        int i5 = this.h;
        if (i4 <= i5) {
            this.f.s(bArr, i, i2, i3);
        } else {
            if (i >= i5) {
                this.g.s(bArr, i - i5, i2, i3);
                return;
            }
            int i6 = i5 - i;
            this.f.s(bArr, i, i2, i6);
            this.g.s(bArr, 0, i2 + i6, i3 - i6);
        }
    }

    @Override // com.google.protobuf.j
    public int size() {
        return this.e;
    }

    @Override // com.google.protobuf.j
    protected int t() {
        return this.i;
    }

    @Override // com.google.protobuf.j
    byte v(int i) {
        int i2 = this.h;
        return i < i2 ? this.f.v(i) : this.g.v(i - i2);
    }

    Object writeReplace() {
        return j.S(H());
    }

    @Override // com.google.protobuf.j
    protected boolean x() {
        return this.e >= g0(this.i);
    }

    @Override // com.google.protobuf.j
    public boolean y() {
        int iD = this.f.D(0, 0, this.h);
        j jVar = this.g;
        return jVar.D(iD, 0, jVar.size()) == 0;
    }

    @Override // com.google.protobuf.j, java.lang.Iterable
    /* JADX INFO: renamed from: z */
    public j.g iterator() {
        return new a();
    }

    private static class b {
        private final ArrayDeque<j> a;

        private b() {
            this.a = new ArrayDeque<>();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public j b(j jVar, j jVar2) {
            c(jVar);
            c(jVar2);
            j jVarPop = this.a.pop();
            while (!this.a.isEmpty()) {
                jVarPop = new h2(this.a.pop(), jVarPop, null);
            }
            return jVarPop;
        }

        private void c(j jVar) {
            if (jVar.x()) {
                e(jVar);
                return;
            }
            if (jVar instanceof h2) {
                h2 h2Var = (h2) jVar;
                c(h2Var.f);
                c(h2Var.g);
            } else {
                throw new IllegalArgumentException("Has a new type of ByteString been created? Found " + jVar.getClass());
            }
        }

        private int d(int i) {
            int iBinarySearch = Arrays.binarySearch(h2.j, i);
            return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
        }

        private void e(j jVar) {
            a aVar;
            int iD = d(jVar.size());
            int iG0 = h2.g0(iD + 1);
            if (this.a.isEmpty() || this.a.peek().size() >= iG0) {
                this.a.push(jVar);
                return;
            }
            int iG1 = h2.g0(iD);
            j jVarPop = this.a.pop();
            while (true) {
                aVar = null;
                if (this.a.isEmpty() || this.a.peek().size() >= iG1) {
                    break;
                } else {
                    jVarPop = new h2(this.a.pop(), jVarPop, aVar);
                }
            }
            h2 h2Var = new h2(jVarPop, jVar, aVar);
            while (!this.a.isEmpty()) {
                if (this.a.peek().size() >= h2.g0(d(h2Var.size()) + 1)) {
                    break;
                } else {
                    h2Var = new h2(this.a.pop(), h2Var, aVar);
                }
            }
            this.a.push(h2Var);
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    private h2(j jVar, j jVar2) {
        this.f = jVar;
        this.g = jVar2;
        int size = jVar.size();
        this.h = size;
        this.e = size + jVar2.size();
        this.i = Math.max(jVar.t(), jVar2.t()) + 1;
    }
}
