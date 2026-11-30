package com.google.protobuf;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes36.dex */
public abstract class j implements Iterable<Byte>, Serializable {
    public static final j b = new C0008j(m0.d);
    private static final f c;
    private static final Comparator<j> d;
    private static final long serialVersionUID = 1;
    private int a = 0;

    class a extends c {
        private int a = 0;
        private final int b;

        a() {
            this.b = j.this.size();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a < this.b;
        }

        @Override // com.google.protobuf.j.g
        public byte nextByte() {
            int i = this.a;
            if (i >= this.b) {
                throw new NoSuchElementException();
            }
            this.a = i + 1;
            return j.this.v(i);
        }
    }

    class b implements Comparator<j> {
        b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(j jVar, j jVar2) {
            g it = jVar.iterator();
            g it2 = jVar2.iterator();
            while (it.hasNext() && it2.hasNext()) {
                int iCompareTo = Integer.valueOf(j.H(it.nextByte())).compareTo(Integer.valueOf(j.H(it2.nextByte())));
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
            }
            return Integer.valueOf(jVar.size()).compareTo(Integer.valueOf(jVar2.size()));
        }
    }

    static abstract class c implements g {
        c() {
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Byte next() {
            return Byte.valueOf(nextByte());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    private static final class d implements f {
        private d() {
        }

        @Override // com.google.protobuf.j.f
        public byte[] a(byte[] bArr, int i, int i2) {
            return Arrays.copyOfRange(bArr, i, i2 + i);
        }

        /* synthetic */ d(a aVar) {
            this();
        }
    }

    private static final class e extends C0008j {
        private static final long serialVersionUID = 1;
        private final int f;
        private final int g;

        e(byte[] bArr, int i, int i2) {
            super(bArr);
            j.h(i, i + i2, bArr.length);
            this.f = i;
            this.g = i2;
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException {
            throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        @Override // com.google.protobuf.j.C0008j
        protected int T() {
            return this.f;
        }

        @Override // com.google.protobuf.j.C0008j, com.google.protobuf.j
        public byte f(int i) {
            j.g(i, size());
            return this.e[this.f + i];
        }

        @Override // com.google.protobuf.j.C0008j, com.google.protobuf.j
        public int size() {
            return this.g;
        }

        @Override // com.google.protobuf.j.C0008j, com.google.protobuf.j
        protected void t(byte[] bArr, int i, int i2, int i3) {
            System.arraycopy(this.e, T() + i, bArr, i2, i3);
        }

        @Override // com.google.protobuf.j.C0008j, com.google.protobuf.j
        byte v(int i) {
            return this.e[this.f + i];
        }

        Object writeReplace() {
            return j.O(G());
        }
    }

    private interface f {
        byte[] a(byte[] bArr, int i, int i2);
    }

    public interface g extends Iterator<Byte> {
        byte nextByte();
    }

    static final class h {
        private final m a;
        private final byte[] b;

        /* synthetic */ h(int i, a aVar) {
            this(i);
        }

        public j a() {
            this.a.d();
            return new C0008j(this.b);
        }

        public m b() {
            return this.a;
        }

        private h(int i) {
            byte[] bArr = new byte[i];
            this.b = bArr;
            this.a = m.h0(bArr);
        }
    }

    static abstract class i extends j {
        private static final long serialVersionUID = 1;

        i() {
        }

        abstract boolean S(j jVar, int i, int i2);

        @Override // com.google.protobuf.j, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
            return super.iterator();
        }

        @Override // com.google.protobuf.j
        protected final int u() {
            return 0;
        }

        @Override // com.google.protobuf.j
        protected final boolean w() {
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.j$j, reason: collision with other inner class name */
    private static class C0008j extends i {
        private static final long serialVersionUID = 1;
        protected final byte[] e;

        C0008j(byte[] bArr) {
            bArr.getClass();
            this.e = bArr;
        }

        @Override // com.google.protobuf.j
        public final com.google.protobuf.k A() {
            return com.google.protobuf.k.o(this.e, T(), size(), true);
        }

        @Override // com.google.protobuf.j
        protected final int B(int i, int i2, int i3) {
            return m0.k(i, this.e, T() + i2, i3);
        }

        @Override // com.google.protobuf.j
        protected final int C(int i, int i2, int i3) {
            int iT = T() + i2;
            return d3.v(i, this.e, iT, i3 + iT);
        }

        @Override // com.google.protobuf.j
        public final j F(int i, int i2) {
            int iH = j.h(i, i2, size());
            return iH == 0 ? j.b : new e(this.e, T() + i, iH);
        }

        @Override // com.google.protobuf.j
        protected final String J(Charset charset) {
            return new String(this.e, T(), size(), charset);
        }

        @Override // com.google.protobuf.j
        final void R(com.google.protobuf.i iVar) throws IOException {
            iVar.b(this.e, T(), size());
        }

        @Override // com.google.protobuf.j.i
        final boolean S(j jVar, int i, int i2) {
            if (i2 > jVar.size()) {
                throw new IllegalArgumentException("Length too large: " + i2 + size());
            }
            int i3 = i + i2;
            if (i3 > jVar.size()) {
                throw new IllegalArgumentException("Ran off end of other: " + i + ", " + i2 + ", " + jVar.size());
            }
            if (!(jVar instanceof C0008j)) {
                return jVar.F(i, i3).equals(F(0, i2));
            }
            C0008j c0008j = (C0008j) jVar;
            byte[] bArr = this.e;
            byte[] bArr2 = c0008j.e;
            int iT = T() + i2;
            int iT2 = T();
            int iT3 = c0008j.T() + i;
            while (iT2 < iT) {
                if (bArr[iT2] != bArr2[iT3]) {
                    return false;
                }
                iT2++;
                iT3++;
            }
            return true;
        }

        protected int T() {
            return 0;
        }

        @Override // com.google.protobuf.j
        public final ByteBuffer d() {
            return ByteBuffer.wrap(this.e, T(), size()).asReadOnlyBuffer();
        }

        @Override // com.google.protobuf.j
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof j) || size() != ((j) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof C0008j)) {
                return obj.equals(this);
            }
            C0008j c0008j = (C0008j) obj;
            int iD = D();
            int iD2 = c0008j.D();
            if (iD == 0 || iD2 == 0 || iD == iD2) {
                return S(c0008j, 0, size());
            }
            return false;
        }

        @Override // com.google.protobuf.j
        public byte f(int i) {
            return this.e[i];
        }

        @Override // com.google.protobuf.j
        public int size() {
            return this.e.length;
        }

        @Override // com.google.protobuf.j
        protected void t(byte[] bArr, int i, int i2, int i3) {
            System.arraycopy(this.e, i, bArr, i2, i3);
        }

        @Override // com.google.protobuf.j
        byte v(int i) {
            return this.e[i];
        }

        @Override // com.google.protobuf.j
        public final boolean x() {
            int iT = T();
            return d3.t(this.e, iT, size() + iT);
        }
    }

    private static final class k implements f {
        private k() {
        }

        @Override // com.google.protobuf.j.f
        public byte[] a(byte[] bArr, int i, int i2) {
            byte[] bArr2 = new byte[i2];
            System.arraycopy(bArr, i, bArr2, 0, i2);
            return bArr2;
        }

        /* synthetic */ k(a aVar) {
            this();
        }
    }

    static {
        a aVar = null;
        c = com.google.protobuf.e.c() ? new k(aVar) : new d(aVar);
        d = new b();
    }

    j() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int H(byte b2) {
        return b2 & 255;
    }

    private String L() {
        if (size() <= 50) {
            return p2.a(this);
        }
        return p2.a(F(0, 47)) + "...";
    }

    static j N(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasArray()) {
            return new w1(byteBuffer);
        }
        return P(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
    }

    static j O(byte[] bArr) {
        return new C0008j(bArr);
    }

    static j P(byte[] bArr, int i2, int i3) {
        return new e(bArr, i2, i3);
    }

    private static j e(Iterator<j> it, int i2) {
        if (i2 < 1) {
            throw new IllegalArgumentException(String.format("length (%s) must be >= 1", Integer.valueOf(i2)));
        }
        if (i2 == 1) {
            return it.next();
        }
        int i3 = i2 >>> 1;
        return e(it, i3).i(e(it, i2 - i3));
    }

    static void g(int i2, int i3) {
        if (((i3 - (i2 + 1)) | i2) < 0) {
            if (i2 < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i2);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i2 + ", " + i3);
        }
    }

    static int h(int i2, int i3, int i4) {
        int i5 = i3 - i2;
        if ((i2 | i3 | i5 | (i4 - i3)) >= 0) {
            return i5;
        }
        if (i2 < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i2 + " < 0");
        }
        if (i3 < i2) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i2 + ", " + i3);
        }
        throw new IndexOutOfBoundsException("End index: " + i3 + " >= " + i4);
    }

    public static j j(Iterable<j> iterable) {
        int size;
        if (iterable instanceof Collection) {
            size = ((Collection) iterable).size();
        } else {
            Iterator<j> it = iterable.iterator();
            size = 0;
            while (it.hasNext()) {
                it.next();
                size++;
            }
        }
        return size == 0 ? b : e(iterable.iterator(), size);
    }

    public static j k(String str, Charset charset) {
        return new C0008j(str.getBytes(charset));
    }

    public static j l(ByteBuffer byteBuffer) {
        return o(byteBuffer, byteBuffer.remaining());
    }

    public static j o(ByteBuffer byteBuffer, int i2) {
        h(0, i2, byteBuffer.remaining());
        byte[] bArr = new byte[i2];
        byteBuffer.get(bArr);
        return new C0008j(bArr);
    }

    public static j p(byte[] bArr) {
        return q(bArr, 0, bArr.length);
    }

    public static j q(byte[] bArr, int i2, int i3) {
        h(i2, i2 + i3, bArr.length);
        return new C0008j(c.a(bArr, i2, i3));
    }

    public static j r(String str) {
        return new C0008j(str.getBytes(m0.b));
    }

    static h z(int i2) {
        return new h(i2, null);
    }

    public abstract com.google.protobuf.k A();

    protected abstract int B(int i2, int i3, int i4);

    protected abstract int C(int i2, int i3, int i4);

    protected final int D() {
        return this.a;
    }

    public final j E(int i2) {
        return F(i2, size());
    }

    public abstract j F(int i2, int i3);

    public final byte[] G() {
        int size = size();
        if (size == 0) {
            return m0.d;
        }
        byte[] bArr = new byte[size];
        t(bArr, 0, 0, size);
        return bArr;
    }

    public final String I(Charset charset) {
        return size() == 0 ? "" : J(charset);
    }

    protected abstract String J(Charset charset);

    public final String K() {
        return I(m0.b);
    }

    abstract void R(com.google.protobuf.i iVar) throws IOException;

    public abstract ByteBuffer d();

    public abstract boolean equals(Object obj);

    public abstract byte f(int i2);

    public final int hashCode() {
        int iB = this.a;
        if (iB == 0) {
            int size = size();
            iB = B(size, 0, size);
            if (iB == 0) {
                iB = 1;
            }
            this.a = iB;
        }
        return iB;
    }

    public final j i(j jVar) {
        if (Integer.MAX_VALUE - size() >= jVar.size()) {
            return h2.X(this, jVar);
        }
        throw new IllegalArgumentException("ByteString would be too long: " + size() + "+" + jVar.size());
    }

    public final boolean isEmpty() {
        return size() == 0;
    }

    @Deprecated
    public final void s(byte[] bArr, int i2, int i3, int i4) {
        h(i2, i2 + i4, size());
        h(i3, i3 + i4, bArr.length);
        if (i4 > 0) {
            t(bArr, i2, i3, i4);
        }
    }

    public abstract int size();

    protected abstract void t(byte[] bArr, int i2, int i3, int i4);

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), L());
    }

    protected abstract int u();

    abstract byte v(int i2);

    protected abstract boolean w();

    public abstract boolean x();

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public g iterator() {
        return new a();
    }
}
