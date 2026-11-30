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

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public abstract class j implements Iterable<Byte>, Serializable {
    public static final j b = new C0010j(m0.d);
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
                int iCompareTo = Integer.valueOf(j.I(it.nextByte())).compareTo(Integer.valueOf(j.I(it2.nextByte())));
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

    private static final class e extends C0010j {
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

        @Override // com.google.protobuf.j.C0010j
        protected int Z() {
            return this.f;
        }

        @Override // com.google.protobuf.j.C0010j, com.google.protobuf.j
        public byte f(int i) {
            j.g(i, size());
            return this.e[this.f + i];
        }

        @Override // com.google.protobuf.j.C0010j, com.google.protobuf.j
        protected void s(byte[] bArr, int i, int i2, int i3) {
            System.arraycopy(this.e, Z() + i, bArr, i2, i3);
        }

        @Override // com.google.protobuf.j.C0010j, com.google.protobuf.j
        public int size() {
            return this.g;
        }

        @Override // com.google.protobuf.j.C0010j, com.google.protobuf.j
        byte v(int i) {
            return this.e[this.f + i];
        }

        Object writeReplace() {
            return j.S(H());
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
            return new C0010j(this.b);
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

        abstract boolean X(j jVar, int i, int i2);

        @Override // com.google.protobuf.j, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
            return super.iterator();
        }

        @Override // com.google.protobuf.j
        protected final int t() {
            return 0;
        }

        @Override // com.google.protobuf.j
        protected final boolean x() {
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.j$j, reason: collision with other inner class name */
    private static class C0010j extends i {
        private static final long serialVersionUID = 1;
        protected final byte[] e;

        C0010j(byte[] bArr) {
            bArr.getClass();
            this.e = bArr;
        }

        @Override // com.google.protobuf.j
        public final com.google.protobuf.k B() {
            return com.google.protobuf.k.o(this.e, Z(), size(), true);
        }

        @Override // com.google.protobuf.j
        protected final int C(int i, int i2, int i3) {
            return m0.k(i, this.e, Z() + i2, i3);
        }

        @Override // com.google.protobuf.j
        protected final int D(int i, int i2, int i3) {
            int iZ = Z() + i2;
            return d3.v(i, this.e, iZ, i3 + iZ);
        }

        @Override // com.google.protobuf.j
        public final j G(int i, int i2) {
            int iH = j.h(i, i2, size());
            return iH == 0 ? j.b : new e(this.e, Z() + i, iH);
        }

        @Override // com.google.protobuf.j
        protected final String L(Charset charset) {
            return new String(this.e, Z(), size(), charset);
        }

        @Override // com.google.protobuf.j
        final void U(com.google.protobuf.i iVar) throws IOException {
            iVar.b(this.e, Z(), size());
        }

        @Override // com.google.protobuf.j.i
        final boolean X(j jVar, int i, int i2) {
            if (i2 > jVar.size()) {
                throw new IllegalArgumentException("Length too large: " + i2 + size());
            }
            int i3 = i + i2;
            if (i3 > jVar.size()) {
                throw new IllegalArgumentException("Ran off end of other: " + i + ", " + i2 + ", " + jVar.size());
            }
            if (!(jVar instanceof C0010j)) {
                return jVar.G(i, i3).equals(G(0, i2));
            }
            C0010j c0010j = (C0010j) jVar;
            byte[] bArr = this.e;
            byte[] bArr2 = c0010j.e;
            int iZ = Z() + i2;
            int iZ2 = Z();
            int iZ3 = c0010j.Z() + i;
            while (iZ2 < iZ) {
                if (bArr[iZ2] != bArr2[iZ3]) {
                    return false;
                }
                iZ2++;
                iZ3++;
            }
            return true;
        }

        protected int Z() {
            return 0;
        }

        @Override // com.google.protobuf.j
        public final ByteBuffer d() {
            return ByteBuffer.wrap(this.e, Z(), size()).asReadOnlyBuffer();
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
            if (!(obj instanceof C0010j)) {
                return obj.equals(this);
            }
            C0010j c0010j = (C0010j) obj;
            int iE = E();
            int iE2 = c0010j.E();
            if (iE == 0 || iE2 == 0 || iE == iE2) {
                return X(c0010j, 0, size());
            }
            return false;
        }

        @Override // com.google.protobuf.j
        public byte f(int i) {
            return this.e[i];
        }

        @Override // com.google.protobuf.j
        protected void s(byte[] bArr, int i, int i2, int i3) {
            System.arraycopy(this.e, i, bArr, i2, i3);
        }

        @Override // com.google.protobuf.j
        public int size() {
            return this.e.length;
        }

        @Override // com.google.protobuf.j
        byte v(int i) {
            return this.e[i];
        }

        @Override // com.google.protobuf.j
        public final boolean y() {
            int iZ = Z();
            return d3.t(this.e, iZ, size() + iZ);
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

    static h A(int i2) {
        return new h(i2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int I(byte b2) {
        return b2 & 255;
    }

    private String N() {
        if (size() <= 50) {
            return p2.a(this);
        }
        return p2.a(G(0, 47)) + "...";
    }

    static j R(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasArray()) {
            return new w1(byteBuffer);
        }
        return T(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
    }

    static j S(byte[] bArr) {
        return new C0010j(bArr);
    }

    static j T(byte[] bArr, int i2, int i3) {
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
        return new C0010j(str.getBytes(charset));
    }

    public static j l(ByteBuffer byteBuffer) {
        return m(byteBuffer, byteBuffer.remaining());
    }

    public static j m(ByteBuffer byteBuffer, int i2) {
        h(0, i2, byteBuffer.remaining());
        byte[] bArr = new byte[i2];
        byteBuffer.get(bArr);
        return new C0010j(bArr);
    }

    public static j o(byte[] bArr) {
        return p(bArr, 0, bArr.length);
    }

    public static j p(byte[] bArr, int i2, int i3) {
        h(i2, i2 + i3, bArr.length);
        return new C0010j(c.a(bArr, i2, i3));
    }

    public static j q(String str) {
        return new C0010j(str.getBytes(m0.b));
    }

    public abstract com.google.protobuf.k B();

    protected abstract int C(int i2, int i3, int i4);

    protected abstract int D(int i2, int i3, int i4);

    protected final int E() {
        return this.a;
    }

    public final j F(int i2) {
        return G(i2, size());
    }

    public abstract j G(int i2, int i3);

    public final byte[] H() {
        int size = size();
        if (size == 0) {
            return m0.d;
        }
        byte[] bArr = new byte[size];
        s(bArr, 0, 0, size);
        return bArr;
    }

    public final String J(Charset charset) {
        return size() == 0 ? "" : L(charset);
    }

    protected abstract String L(Charset charset);

    public final String M() {
        return J(m0.b);
    }

    abstract void U(com.google.protobuf.i iVar) throws IOException;

    public abstract ByteBuffer d();

    public abstract boolean equals(Object obj);

    public abstract byte f(int i2);

    public final int hashCode() {
        int iC = this.a;
        if (iC == 0) {
            int size = size();
            iC = C(size, 0, size);
            if (iC == 0) {
                iC = 1;
            }
            this.a = iC;
        }
        return iC;
    }

    public final j i(j jVar) {
        if (Integer.MAX_VALUE - size() >= jVar.size()) {
            return h2.c0(this, jVar);
        }
        throw new IllegalArgumentException("ByteString would be too long: " + size() + "+" + jVar.size());
    }

    public final boolean isEmpty() {
        return size() == 0;
    }

    @Deprecated
    public final void r(byte[] bArr, int i2, int i3, int i4) {
        h(i2, i2 + i4, size());
        h(i3, i3 + i4, bArr.length);
        if (i4 > 0) {
            s(bArr, i2, i3, i4);
        }
    }

    protected abstract void s(byte[] bArr, int i2, int i3, int i4);

    public abstract int size();

    protected abstract int t();

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), N());
    }

    abstract byte v(int i2);

    protected abstract boolean x();

    public abstract boolean y();

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public g iterator() {
        return new a();
    }
}
