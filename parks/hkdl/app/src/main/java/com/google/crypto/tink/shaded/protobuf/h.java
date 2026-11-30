package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public abstract class h implements Iterable<Byte>, Serializable {
    public static final h b = new j(a0.d);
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

        @Override // com.google.crypto.tink.shaded.protobuf.h.g
        public byte nextByte() {
            int i = this.a;
            if (i >= this.b) {
                throw new NoSuchElementException();
            }
            this.a = i + 1;
            return h.this.j(i);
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
                int iCompareTo = Integer.valueOf(h.u(it.nextByte())).compareTo(Integer.valueOf(h.u(it2.nextByte())));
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

        @Override // com.google.crypto.tink.shaded.protobuf.h.f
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

        @Override // com.google.crypto.tink.shaded.protobuf.h.j
        protected int B() {
            return this.f;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h.j, com.google.crypto.tink.shaded.protobuf.h
        public byte c(int i) {
            h.d(i, size());
            return this.e[this.f + i];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h.j, com.google.crypto.tink.shaded.protobuf.h
        protected void i(byte[] bArr, int i, int i2, int i3) {
            System.arraycopy(this.e, B() + i, bArr, i2, i3);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h.j, com.google.crypto.tink.shaded.protobuf.h
        byte j(int i) {
            return this.e[this.f + i];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h.j, com.google.crypto.tink.shaded.protobuf.h
        public int size() {
            return this.g;
        }

        Object writeReplace() {
            return h.w(t());
        }
    }

    private interface f {
        byte[] a(byte[] bArr, int i, int i2);
    }

    public interface g extends Iterator<Byte> {
        byte nextByte();
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$h, reason: collision with other inner class name */
    static final class C0030h {
        private final com.google.crypto.tink.shaded.protobuf.k a;
        private final byte[] b;

        /* synthetic */ C0030h(int i, a aVar) {
            this(i);
        }

        public h a() {
            this.a.c();
            return new j(this.b);
        }

        public com.google.crypto.tink.shaded.protobuf.k b() {
            return this.a;
        }

        private C0030h(int i) {
            byte[] bArr = new byte[i];
            this.b = bArr;
            this.a = com.google.crypto.tink.shaded.protobuf.k.c0(bArr);
        }
    }

    static abstract class i extends h {
        private static final long serialVersionUID = 1;

        /* synthetic */ i(a aVar) {
            this();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
            return super.iterator();
        }

        private i() {
        }
    }

    private static class j extends i {
        private static final long serialVersionUID = 1;
        protected final byte[] e;

        j(byte[] bArr) {
            super(null);
            bArr.getClass();
            this.e = bArr;
        }

        final boolean A(h hVar, int i, int i2) {
            if (i2 > hVar.size()) {
                throw new IllegalArgumentException("Length too large: " + i2 + size());
            }
            int i3 = i + i2;
            if (i3 > hVar.size()) {
                throw new IllegalArgumentException("Ran off end of other: " + i + ", " + i2 + ", " + hVar.size());
            }
            if (!(hVar instanceof j)) {
                return hVar.r(i, i3).equals(r(0, i2));
            }
            j jVar = (j) hVar;
            byte[] bArr = this.e;
            byte[] bArr2 = jVar.e;
            int iB = B() + i2;
            int iB2 = B();
            int iB3 = jVar.B() + i;
            while (iB2 < iB) {
                if (bArr[iB2] != bArr2[iB3]) {
                    return false;
                }
                iB2++;
                iB3++;
            }
            return true;
        }

        protected int B() {
            return 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public byte c(int i) {
            return this.e[i];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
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
            int iQ = q();
            int iQ2 = jVar.q();
            if (iQ == 0 || iQ2 == 0 || iQ == iQ2) {
                return A(jVar, 0, size());
            }
            return false;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        protected void i(byte[] bArr, int i, int i2, int i3) {
            System.arraycopy(this.e, i, bArr, i2, i3);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        byte j(int i) {
            return this.e[i];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public final com.google.crypto.tink.shaded.protobuf.i o() {
            return com.google.crypto.tink.shaded.protobuf.i.k(this.e, B(), size(), true);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        protected final int p(int i, int i2, int i3) {
            return a0.h(i, this.e, B() + i2, i3);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public final h r(int i, int i2) {
            int iE = h.e(i, i2, size());
            return iE == 0 ? h.b : new e(this.e, B() + i, iE);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public int size() {
            return this.e.length;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        final void z(com.google.crypto.tink.shaded.protobuf.g gVar) throws IOException {
            gVar.a(this.e, B(), size());
        }
    }

    private static final class k implements f {
        private k() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h.f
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
        c = com.google.crypto.tink.shaded.protobuf.d.c() ? new k(aVar) : new d(aVar);
        d = new b();
    }

    h() {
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

    public static h f(byte[] bArr) {
        return g(bArr, 0, bArr.length);
    }

    public static h g(byte[] bArr, int i2, int i3) {
        e(i2, i2 + i3, bArr.length);
        return new j(c.a(bArr, i2, i3));
    }

    public static h h(String str) {
        return new j(str.getBytes(a0.b));
    }

    static C0030h n(int i2) {
        return new C0030h(i2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int u(byte b2) {
        return b2 & 255;
    }

    private String v() {
        if (size() <= 50) {
            return l1.a(this);
        }
        return l1.a(r(0, 47)) + "...";
    }

    static h w(byte[] bArr) {
        return new j(bArr);
    }

    static h x(byte[] bArr, int i2, int i3) {
        return new e(bArr, i2, i3);
    }

    public abstract byte c(int i2);

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iP = this.a;
        if (iP == 0) {
            int size = size();
            iP = p(size, 0, size);
            if (iP == 0) {
                iP = 1;
            }
            this.a = iP;
        }
        return iP;
    }

    protected abstract void i(byte[] bArr, int i2, int i3, int i4);

    abstract byte j(int i2);

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public g iterator() {
        return new a();
    }

    public abstract com.google.crypto.tink.shaded.protobuf.i o();

    protected abstract int p(int i2, int i3, int i4);

    protected final int q() {
        return this.a;
    }

    public abstract h r(int i2, int i3);

    public abstract int size();

    public final byte[] t() {
        int size = size();
        if (size == 0) {
            return a0.d;
        }
        byte[] bArr = new byte[size];
        i(bArr, 0, 0, size);
        return bArr;
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), v());
    }

    abstract void z(com.google.crypto.tink.shaded.protobuf.g gVar) throws IOException;
}
