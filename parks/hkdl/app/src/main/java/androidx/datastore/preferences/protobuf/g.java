package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class g implements Iterable<Byte>, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f7710b = new j(z.f7908d);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final f f7711c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Comparator<g> f7712d;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f7713a = 0;

    class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f7714a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f7715b;

        a() {
            this.f7715b = g.this.size();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f7714a < this.f7715b;
        }

        @Override // androidx.datastore.preferences.protobuf.g.InterfaceC0103g
        public byte nextByte() {
            int i6 = this.f7714a;
            if (i6 >= this.f7715b) {
                throw new NoSuchElementException();
            }
            this.f7714a = i6 + 1;
            return g.this.j(i6);
        }
    }

    class b implements Comparator<g> {
        b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(g gVar, g gVar2) {
            InterfaceC0103g it = gVar.iterator();
            InterfaceC0103g it2 = gVar2.iterator();
            while (it.hasNext() && it2.hasNext()) {
                int iCompareTo = Integer.valueOf(g.u(it.nextByte())).compareTo(Integer.valueOf(g.u(it2.nextByte())));
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
            }
            return Integer.valueOf(gVar.size()).compareTo(Integer.valueOf(gVar2.size()));
        }
    }

    static abstract class c implements InterfaceC0103g {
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

        @Override // androidx.datastore.preferences.protobuf.g.f
        public byte[] a(byte[] bArr, int i6, int i7) {
            return Arrays.copyOfRange(bArr, i6, i7 + i6);
        }

        /* synthetic */ d(a aVar) {
            this();
        }
    }

    private static final class e extends j {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f7717f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f7718g;

        e(byte[] bArr, int i6, int i7) {
            super(bArr);
            g.e(i6, i6 + i7, bArr.length);
            this.f7717f = i6;
            this.f7718g = i7;
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException {
            throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        @Override // androidx.datastore.preferences.protobuf.g.j
        protected int B() {
            return this.f7717f;
        }

        @Override // androidx.datastore.preferences.protobuf.g.j, androidx.datastore.preferences.protobuf.g
        public byte c(int i6) {
            g.d(i6, size());
            return this.f7721e[this.f7717f + i6];
        }

        @Override // androidx.datastore.preferences.protobuf.g.j, androidx.datastore.preferences.protobuf.g
        protected void i(byte[] bArr, int i6, int i7, int i8) {
            System.arraycopy(this.f7721e, B() + i6, bArr, i7, i8);
        }

        @Override // androidx.datastore.preferences.protobuf.g.j, androidx.datastore.preferences.protobuf.g
        byte j(int i6) {
            return this.f7721e[this.f7717f + i6];
        }

        @Override // androidx.datastore.preferences.protobuf.g.j, androidx.datastore.preferences.protobuf.g
        public int size() {
            return this.f7718g;
        }

        Object writeReplace() {
            return g.w(t());
        }
    }

    private interface f {
        byte[] a(byte[] bArr, int i6, int i7);
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g$g, reason: collision with other inner class name */
    public interface InterfaceC0103g extends Iterator<Byte> {
        byte nextByte();
    }

    static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.datastore.preferences.protobuf.j f7719a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f7720b;

        /* synthetic */ h(int i6, a aVar) {
            this(i6);
        }

        public g a() {
            this.f7719a.c();
            return new j(this.f7720b);
        }

        public androidx.datastore.preferences.protobuf.j b() {
            return this.f7719a;
        }

        private h(int i6) {
            byte[] bArr = new byte[i6];
            this.f7720b = bArr;
            this.f7719a = androidx.datastore.preferences.protobuf.j.f0(bArr);
        }
    }

    static abstract class i extends g {
        private static final long serialVersionUID = 1;

        /* synthetic */ i(a aVar) {
            this();
        }

        @Override // androidx.datastore.preferences.protobuf.g, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
            return super.iterator();
        }

        private i() {
        }
    }

    private static class j extends i {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected final byte[] f7721e;

        j(byte[] bArr) {
            super(null);
            bArr.getClass();
            this.f7721e = bArr;
        }

        final boolean A(g gVar, int i6, int i7) {
            if (i7 > gVar.size()) {
                throw new IllegalArgumentException("Length too large: " + i7 + size());
            }
            int i8 = i6 + i7;
            if (i8 > gVar.size()) {
                throw new IllegalArgumentException("Ran off end of other: " + i6 + ", " + i7 + ", " + gVar.size());
            }
            if (!(gVar instanceof j)) {
                return gVar.r(i6, i8).equals(r(0, i7));
            }
            j jVar = (j) gVar;
            byte[] bArr = this.f7721e;
            byte[] bArr2 = jVar.f7721e;
            int iB = B() + i7;
            int iB2 = B();
            int iB3 = jVar.B() + i6;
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

        @Override // androidx.datastore.preferences.protobuf.g
        public byte c(int i6) {
            return this.f7721e[i6];
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof g) || size() != ((g) obj).size()) {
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

        @Override // androidx.datastore.preferences.protobuf.g
        protected void i(byte[] bArr, int i6, int i7, int i8) {
            System.arraycopy(this.f7721e, i6, bArr, i7, i8);
        }

        @Override // androidx.datastore.preferences.protobuf.g
        byte j(int i6) {
            return this.f7721e[i6];
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public final androidx.datastore.preferences.protobuf.h o() {
            return androidx.datastore.preferences.protobuf.h.k(this.f7721e, B(), size(), true);
        }

        @Override // androidx.datastore.preferences.protobuf.g
        protected final int p(int i6, int i7, int i8) {
            return z.h(i6, this.f7721e, B() + i7, i8);
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public final g r(int i6, int i7) {
            int iE = g.e(i6, i7, size());
            return iE == 0 ? g.f7710b : new e(this.f7721e, B() + i6, iE);
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public int size() {
            return this.f7721e.length;
        }

        @Override // androidx.datastore.preferences.protobuf.g
        final void z(androidx.datastore.preferences.protobuf.f fVar) throws IOException {
            fVar.a(this.f7721e, B(), size());
        }
    }

    private static final class k implements f {
        private k() {
        }

        @Override // androidx.datastore.preferences.protobuf.g.f
        public byte[] a(byte[] bArr, int i6, int i7) {
            byte[] bArr2 = new byte[i7];
            System.arraycopy(bArr, i6, bArr2, 0, i7);
            return bArr2;
        }

        /* synthetic */ k(a aVar) {
            this();
        }
    }

    static {
        a aVar = null;
        f7711c = androidx.datastore.preferences.protobuf.d.c() ? new k(aVar) : new d(aVar);
        f7712d = new b();
    }

    g() {
    }

    static void d(int i6, int i7) {
        if (((i7 - (i6 + 1)) | i6) < 0) {
            if (i6 < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i6);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i6 + ", " + i7);
        }
    }

    static int e(int i6, int i7, int i8) {
        int i9 = i7 - i6;
        if ((i6 | i7 | i9 | (i8 - i7)) >= 0) {
            return i9;
        }
        if (i6 < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i6 + " < 0");
        }
        if (i7 < i6) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i6 + ", " + i7);
        }
        throw new IndexOutOfBoundsException("End index: " + i7 + " >= " + i8);
    }

    public static g f(byte[] bArr) {
        return g(bArr, 0, bArr.length);
    }

    public static g g(byte[] bArr, int i6, int i7) {
        e(i6, i6 + i7, bArr.length);
        return new j(f7711c.a(bArr, i6, i7));
    }

    public static g h(String str) {
        return new j(str.getBytes(z.f7906b));
    }

    static h n(int i6) {
        return new h(i6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int u(byte b7) {
        return b7 & 255;
    }

    private String v() {
        if (size() <= 50) {
            return l1.a(this);
        }
        return l1.a(r(0, 47)) + "...";
    }

    static g w(byte[] bArr) {
        return new j(bArr);
    }

    static g x(byte[] bArr, int i6, int i7) {
        return new e(bArr, i6, i7);
    }

    public abstract byte c(int i6);

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iP = this.f7713a;
        if (iP == 0) {
            int size = size();
            iP = p(size, 0, size);
            if (iP == 0) {
                iP = 1;
            }
            this.f7713a = iP;
        }
        return iP;
    }

    protected abstract void i(byte[] bArr, int i6, int i7, int i8);

    abstract byte j(int i6);

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public InterfaceC0103g iterator() {
        return new a();
    }

    public abstract androidx.datastore.preferences.protobuf.h o();

    protected abstract int p(int i6, int i7, int i8);

    protected final int q() {
        return this.f7713a;
    }

    public abstract g r(int i6, int i7);

    public abstract int size();

    public final byte[] t() {
        int size = size();
        if (size == 0) {
            return z.f7908d;
        }
        byte[] bArr = new byte[size];
        i(bArr, 0, 0, size);
        return bArr;
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), v());
    }

    abstract void z(androidx.datastore.preferences.protobuf.f fVar) throws IOException;
}
