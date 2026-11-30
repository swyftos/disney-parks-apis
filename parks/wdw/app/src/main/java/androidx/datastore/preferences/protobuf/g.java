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

/* JADX INFO: loaded from: classes.dex */
public abstract class g implements Iterable<Byte>, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f7445b = new j(z.f7643d);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final f f7446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Comparator<g> f7447d;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f7448a = 0;

    class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f7449a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f7450b;

        a() {
            this.f7450b = g.this.size();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f7449a < this.f7450b;
        }

        @Override // androidx.datastore.preferences.protobuf.g.InterfaceC0100g
        public byte nextByte() {
            int i6 = this.f7449a;
            if (i6 >= this.f7450b) {
                throw new NoSuchElementException();
            }
            this.f7449a = i6 + 1;
            return g.this.k(i6);
        }
    }

    class b implements Comparator<g> {
        b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(g gVar, g gVar2) {
            InterfaceC0100g it = gVar.iterator();
            InterfaceC0100g it2 = gVar2.iterator();
            while (it.hasNext() && it2.hasNext()) {
                int iCompareTo = Integer.valueOf(g.u(it.nextByte())).compareTo(Integer.valueOf(g.u(it2.nextByte())));
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
            }
            return Integer.valueOf(gVar.size()).compareTo(Integer.valueOf(gVar2.size()));
        }
    }

    static abstract class c implements InterfaceC0100g {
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
        private final int f7452f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f7453g;

        e(byte[] bArr, int i6, int i7) {
            super(bArr);
            g.f(i6, i6 + i7, bArr.length);
            this.f7452f = i6;
            this.f7453g = i7;
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException {
            throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        @Override // androidx.datastore.preferences.protobuf.g.j
        protected int A() {
            return this.f7452f;
        }

        @Override // androidx.datastore.preferences.protobuf.g.j, androidx.datastore.preferences.protobuf.g
        public byte d(int i6) {
            g.e(i6, size());
            return this.f7456e[this.f7452f + i6];
        }

        @Override // androidx.datastore.preferences.protobuf.g.j, androidx.datastore.preferences.protobuf.g
        protected void j(byte[] bArr, int i6, int i7, int i8) {
            System.arraycopy(this.f7456e, A() + i6, bArr, i7, i8);
        }

        @Override // androidx.datastore.preferences.protobuf.g.j, androidx.datastore.preferences.protobuf.g
        byte k(int i6) {
            return this.f7456e[this.f7452f + i6];
        }

        @Override // androidx.datastore.preferences.protobuf.g.j, androidx.datastore.preferences.protobuf.g
        public int size() {
            return this.f7453g;
        }

        Object writeReplace() {
            return g.w(t());
        }
    }

    private interface f {
        byte[] a(byte[] bArr, int i6, int i7);
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g$g, reason: collision with other inner class name */
    public interface InterfaceC0100g extends Iterator<Byte> {
        byte nextByte();
    }

    static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.datastore.preferences.protobuf.j f7454a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f7455b;

        /* synthetic */ h(int i6, a aVar) {
            this(i6);
        }

        public g a() {
            this.f7454a.c();
            return new j(this.f7455b);
        }

        public androidx.datastore.preferences.protobuf.j b() {
            return this.f7454a;
        }

        private h(int i6) {
            byte[] bArr = new byte[i6];
            this.f7455b = bArr;
            this.f7454a = androidx.datastore.preferences.protobuf.j.f0(bArr);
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
        protected final byte[] f7456e;

        j(byte[] bArr) {
            super(null);
            bArr.getClass();
            this.f7456e = bArr;
        }

        protected int A() {
            return 0;
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public byte d(int i6) {
            return this.f7456e[i6];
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
            int iR = r();
            int iR2 = jVar.r();
            if (iR == 0 || iR2 == 0 || iR == iR2) {
                return z(jVar, 0, size());
            }
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.g
        protected void j(byte[] bArr, int i6, int i7, int i8) {
            System.arraycopy(this.f7456e, i6, bArr, i7, i8);
        }

        @Override // androidx.datastore.preferences.protobuf.g
        byte k(int i6) {
            return this.f7456e[i6];
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public final androidx.datastore.preferences.protobuf.h p() {
            return androidx.datastore.preferences.protobuf.h.k(this.f7456e, A(), size(), true);
        }

        @Override // androidx.datastore.preferences.protobuf.g
        protected final int q(int i6, int i7, int i8) {
            return z.h(i6, this.f7456e, A() + i7, i8);
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public final g s(int i6, int i7) {
            int iF = g.f(i6, i7, size());
            return iF == 0 ? g.f7445b : new e(this.f7456e, A() + i6, iF);
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public int size() {
            return this.f7456e.length;
        }

        @Override // androidx.datastore.preferences.protobuf.g
        final void y(androidx.datastore.preferences.protobuf.f fVar) throws IOException {
            fVar.a(this.f7456e, A(), size());
        }

        final boolean z(g gVar, int i6, int i7) {
            if (i7 > gVar.size()) {
                throw new IllegalArgumentException("Length too large: " + i7 + size());
            }
            int i8 = i6 + i7;
            if (i8 > gVar.size()) {
                throw new IllegalArgumentException("Ran off end of other: " + i6 + ", " + i7 + ", " + gVar.size());
            }
            if (!(gVar instanceof j)) {
                return gVar.s(i6, i8).equals(s(0, i7));
            }
            j jVar = (j) gVar;
            byte[] bArr = this.f7456e;
            byte[] bArr2 = jVar.f7456e;
            int iA = A() + i7;
            int iA2 = A();
            int iA3 = jVar.A() + i6;
            while (iA2 < iA) {
                if (bArr[iA2] != bArr2[iA3]) {
                    return false;
                }
                iA2++;
                iA3++;
            }
            return true;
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
        f7446c = androidx.datastore.preferences.protobuf.d.c() ? new k(aVar) : new d(aVar);
        f7447d = new b();
    }

    g() {
    }

    static void e(int i6, int i7) {
        if (((i7 - (i6 + 1)) | i6) < 0) {
            if (i6 < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i6);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i6 + ", " + i7);
        }
    }

    static int f(int i6, int i7, int i8) {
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

    public static g g(byte[] bArr) {
        return h(bArr, 0, bArr.length);
    }

    public static g h(byte[] bArr, int i6, int i7) {
        f(i6, i6 + i7, bArr.length);
        return new j(f7446c.a(bArr, i6, i7));
    }

    public static g i(String str) {
        return new j(str.getBytes(z.f7641b));
    }

    static h o(int i6) {
        return new h(i6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int u(byte b6) {
        return b6 & 255;
    }

    private String v() {
        if (size() <= 50) {
            return l1.a(this);
        }
        return l1.a(s(0, 47)) + "...";
    }

    static g w(byte[] bArr) {
        return new j(bArr);
    }

    static g x(byte[] bArr, int i6, int i7) {
        return new e(bArr, i6, i7);
    }

    public abstract byte d(int i6);

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iQ = this.f7448a;
        if (iQ == 0) {
            int size = size();
            iQ = q(size, 0, size);
            if (iQ == 0) {
                iQ = 1;
            }
            this.f7448a = iQ;
        }
        return iQ;
    }

    protected abstract void j(byte[] bArr, int i6, int i7, int i8);

    abstract byte k(int i6);

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public InterfaceC0100g iterator() {
        return new a();
    }

    public abstract androidx.datastore.preferences.protobuf.h p();

    protected abstract int q(int i6, int i7, int i8);

    protected final int r() {
        return this.f7448a;
    }

    public abstract g s(int i6, int i7);

    public abstract int size();

    public final byte[] t() {
        int size = size();
        if (size == 0) {
            return z.f7643d;
        }
        byte[] bArr = new byte[size];
        j(bArr, 0, 0, size);
        return bArr;
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), v());
    }

    abstract void y(androidx.datastore.preferences.protobuf.f fVar) throws IOException;
}
