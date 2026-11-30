package com.google.protobuf;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public abstract class h implements Iterable<Byte>, Serializable {
    public static final h b = new j(z.d);
    private static final f c;
    private static final Comparator<h> d;
    private static final long serialVersionUID = 1;
    private int a = 0;

    class a extends c {
        private int a = 0;
        private final int b;

        a() {
            this.b = h.this.size();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a < this.b;
        }

        @Override // com.google.protobuf.h.g
        public byte nextByte() {
            int i = this.a;
            if (i >= this.b) {
                throw new NoSuchElementException();
            }
            this.a = i + 1;
            return h.this.m(i);
        }
    }

    class b implements Comparator<h> {
        b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(h hVar, h hVar2) {
            g it = hVar.iterator();
            g it2 = hVar2.iterator();
            while (it.hasNext() && it2.hasNext()) {
                int iCompareTo = Integer.valueOf(h.w(it.nextByte())).compareTo(Integer.valueOf(h.w(it2.nextByte())));
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
            }
            return Integer.valueOf(hVar.size()).compareTo(Integer.valueOf(hVar2.size()));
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

        @Override // com.google.protobuf.h.f
        public byte[] a(byte[] bArr, int i, int i2) {
            return Arrays.copyOfRange(bArr, i, i2 + i);
        }

        /* synthetic */ d(a aVar) {
            this();
        }
    }

    private static final class e extends j {
        private static final long serialVersionUID = 1;
        private final int f;
        private final int g;

        e(byte[] bArr, int i, int i2) {
            super(bArr);
            h.e(i, i + i2, bArr.length);
            this.f = i;
            this.g = i2;
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException {
            throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        @Override // com.google.protobuf.h.j
        protected int G() {
            return this.f;
        }

        @Override // com.google.protobuf.h.j, com.google.protobuf.h
        public byte c(int i) {
            h.d(i, size());
            return this.e[this.f + i];
        }

        @Override // com.google.protobuf.h.j, com.google.protobuf.h
        protected void j(byte[] bArr, int i, int i2, int i3) {
            System.arraycopy(this.e, G() + i, bArr, i2, i3);
        }

        @Override // com.google.protobuf.h.j, com.google.protobuf.h
        byte m(int i) {
            return this.e[this.f + i];
        }

        @Override // com.google.protobuf.h.j, com.google.protobuf.h
        public int size() {
            return this.g;
        }

        Object writeReplace() {
            return h.C(v());
        }
    }

    private interface f {
        byte[] a(byte[] bArr, int i, int i2);
    }

    public interface g extends Iterator<Byte> {
        byte nextByte();
    }

    /* JADX INFO: renamed from: com.google.protobuf.h$h, reason: collision with other inner class name */
    static final class C0038h {
        private final com.google.protobuf.k a;
        private final byte[] b;

        /* synthetic */ C0038h(int i, a aVar) {
            this(i);
        }

        public h a() {
            this.a.c();
            return new j(this.b);
        }

        public com.google.protobuf.k b() {
            return this.a;
        }

        private C0038h(int i) {
            byte[] bArr = new byte[i];
            this.b = bArr;
            this.a = com.google.protobuf.k.c0(bArr);
        }
    }

    static abstract class i extends h {
        private static final long serialVersionUID = 1;

        i() {
        }
    }

    private static class j extends i {
        private static final long serialVersionUID = 1;
        protected final byte[] e;

        j(byte[] bArr) {
            bArr.getClass();
            this.e = bArr;
        }

        @Override // com.google.protobuf.h
        final void E(com.google.protobuf.g gVar) throws IOException {
            gVar.a(this.e, G(), size());
        }

        final boolean F(h hVar, int i, int i2) {
            if (i2 > hVar.size()) {
                throw new IllegalArgumentException("Length too large: " + i2 + size());
            }
            int i3 = i + i2;
            if (i3 > hVar.size()) {
                throw new IllegalArgumentException("Ran off end of other: " + i + ", " + i2 + ", " + hVar.size());
            }
            if (!(hVar instanceof j)) {
                return hVar.u(i, i3).equals(u(0, i2));
            }
            j jVar = (j) hVar;
            byte[] bArr = this.e;
            byte[] bArr2 = jVar.e;
            int iG = G() + i2;
            int iG2 = G();
            int iG3 = jVar.G() + i;
            while (iG2 < iG) {
                if (bArr[iG2] != bArr2[iG3]) {
                    return false;
                }
                iG2++;
                iG3++;
            }
            return true;
        }

        protected int G() {
            return 0;
        }

        @Override // com.google.protobuf.h
        public byte c(int i) {
            return this.e[i];
        }

        @Override // com.google.protobuf.h
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof h) || size() != ((h) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof j)) {
                return obj.equals(this);
            }
            j jVar = (j) obj;
            int iT = t();
            int iT2 = jVar.t();
            if (iT == 0 || iT2 == 0 || iT == iT2) {
                return F(jVar, 0, size());
            }
            return false;
        }

        @Override // com.google.protobuf.h
        protected void j(byte[] bArr, int i, int i2, int i3) {
            System.arraycopy(this.e, i, bArr, i2, i3);
        }

        @Override // com.google.protobuf.h
        byte m(int i) {
            return this.e[i];
        }

        @Override // com.google.protobuf.h
        public final boolean n() {
            int iG = G();
            return r1.n(this.e, iG, size() + iG);
        }

        @Override // com.google.protobuf.h
        public final com.google.protobuf.i q() {
            return com.google.protobuf.i.j(this.e, G(), size(), true);
        }

        @Override // com.google.protobuf.h
        protected final int r(int i, int i2, int i3) {
            return z.i(i, this.e, G() + i2, i3);
        }

        @Override // com.google.protobuf.h
        public int size() {
            return this.e.length;
        }

        @Override // com.google.protobuf.h
        public final h u(int i, int i2) {
            int iE = h.e(i, i2, size());
            return iE == 0 ? h.b : new e(this.e, G() + i, iE);
        }

        @Override // com.google.protobuf.h
        protected final String z(Charset charset) {
            return new String(this.e, G(), size(), charset);
        }
    }

    private static final class k implements f {
        private k() {
        }

        @Override // com.google.protobuf.h.f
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
        c = com.google.protobuf.d.c() ? new k(aVar) : new d(aVar);
        d = new b();
    }

    h() {
    }

    private String B() {
        if (size() <= 50) {
            return k1.a(this);
        }
        return k1.a(u(0, 47)) + "...";
    }

    static h C(byte[] bArr) {
        return new j(bArr);
    }

    static h D(byte[] bArr, int i2, int i3) {
        return new e(bArr, i2, i3);
    }

    static void d(int i2, int i3) {
        if (((i3 - (i2 + 1)) | i2) < 0) {
            if (i2 < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i2);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i2 + ", " + i3);
        }
    }

    static int e(int i2, int i3, int i4) {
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

    public static h f(String str, Charset charset) {
        return new j(str.getBytes(charset));
    }

    public static h g(byte[] bArr) {
        return h(bArr, 0, bArr.length);
    }

    public static h h(byte[] bArr, int i2, int i3) {
        e(i2, i2 + i3, bArr.length);
        return new j(c.a(bArr, i2, i3));
    }

    public static h i(String str) {
        return new j(str.getBytes(z.b));
    }

    static C0038h p(int i2) {
        return new C0038h(i2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int w(byte b2) {
        return b2 & 255;
    }

    public final String A() {
        return x(z.b);
    }

    abstract void E(com.google.protobuf.g gVar) throws IOException;

    public abstract byte c(int i2);

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iR = this.a;
        if (iR == 0) {
            int size = size();
            iR = r(size, 0, size);
            if (iR == 0) {
                iR = 1;
            }
            this.a = iR;
        }
        return iR;
    }

    protected abstract void j(byte[] bArr, int i2, int i3, int i4);

    abstract byte m(int i2);

    public abstract boolean n();

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public g iterator() {
        return new a();
    }

    public abstract com.google.protobuf.i q();

    protected abstract int r(int i2, int i3, int i4);

    public abstract int size();

    protected final int t() {
        return this.a;
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), B());
    }

    public abstract h u(int i2, int i3);

    public final byte[] v() {
        int size = size();
        if (size == 0) {
            return z.d;
        }
        byte[] bArr = new byte[size];
        j(bArr, 0, 0, size);
        return bArr;
    }

    public final String x(Charset charset) {
        return size() == 0 ? "" : z(charset);
    }

    protected abstract String z(Charset charset);
}
