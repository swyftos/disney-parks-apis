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

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public abstract class g implements Iterable<Byte>, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f7628b = new j(z.f7826d);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final f f7629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Comparator<g> f7630d;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f7631a = 0;

    class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f7632a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f7633b;

        a() {
            this.f7633b = g.this.size();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f7632a < this.f7633b;
        }

        @Override // androidx.datastore.preferences.protobuf.g.InterfaceC0100g
        public byte nextByte() {
            int i6 = this.f7632a;
            if (i6 >= this.f7633b) {
                throw new NoSuchElementException();
            }
            this.f7632a = i6 + 1;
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
                int iCompareTo = Integer.valueOf(g.t(it.nextByte())).compareTo(Integer.valueOf(g.t(it2.nextByte())));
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
        private final int f7635f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f7636g;

        e(byte[] bArr, int i6, int i7) {
            super(bArr);
            g.f(i6, i6 + i7, bArr.length);
            this.f7635f = i6;
            this.f7636g = i7;
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException {
            throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        @Override // androidx.datastore.preferences.protobuf.g.j
        protected int B() {
            return this.f7635f;
        }

        @Override // androidx.datastore.preferences.protobuf.g.j, androidx.datastore.preferences.protobuf.g
        public byte d(int i6) {
            g.e(i6, size());
            return this.f7639e[this.f7635f + i6];
        }

        @Override // androidx.datastore.preferences.protobuf.g.j, androidx.datastore.preferences.protobuf.g
        protected void j(byte[] bArr, int i6, int i7, int i8) {
            System.arraycopy(this.f7639e, B() + i6, bArr, i7, i8);
        }

        @Override // androidx.datastore.preferences.protobuf.g.j, androidx.datastore.preferences.protobuf.g
        byte k(int i6) {
            return this.f7639e[this.f7635f + i6];
        }

        @Override // androidx.datastore.preferences.protobuf.g.j, androidx.datastore.preferences.protobuf.g
        public int size() {
            return this.f7636g;
        }

        Object writeReplace() {
            return g.x(s());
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
        private final androidx.datastore.preferences.protobuf.j f7637a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f7638b;

        /* synthetic */ h(int i6, a aVar) {
            this(i6);
        }

        public g a() {
            this.f7637a.c();
            return new j(this.f7638b);
        }

        public androidx.datastore.preferences.protobuf.j b() {
            return this.f7637a;
        }

        private h(int i6) {
            byte[] bArr = new byte[i6];
            this.f7638b = bArr;
            this.f7637a = androidx.datastore.preferences.protobuf.j.f0(bArr);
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
        protected final byte[] f7639e;

        j(byte[] bArr) {
            super(null);
            bArr.getClass();
            this.f7639e = bArr;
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
            byte[] bArr = this.f7639e;
            byte[] bArr2 = jVar.f7639e;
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
        public byte d(int i6) {
            return this.f7639e[i6];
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
        protected void j(byte[] bArr, int i6, int i7, int i8) {
            System.arraycopy(this.f7639e, i6, bArr, i7, i8);
        }

        @Override // androidx.datastore.preferences.protobuf.g
        byte k(int i6) {
            return this.f7639e[i6];
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public final androidx.datastore.preferences.protobuf.h o() {
            return androidx.datastore.preferences.protobuf.h.k(this.f7639e, B(), size(), true);
        }

        @Override // androidx.datastore.preferences.protobuf.g
        protected final int p(int i6, int i7, int i8) {
            return z.h(i6, this.f7639e, B() + i7, i8);
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public final g r(int i6, int i7) {
            int iF = g.f(i6, i7, size());
            return iF == 0 ? g.f7628b : new e(this.f7639e, B() + i6, iF);
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public int size() {
            return this.f7639e.length;
        }

        @Override // androidx.datastore.preferences.protobuf.g
        final void z(androidx.datastore.preferences.protobuf.f fVar) throws IOException {
            fVar.a(this.f7639e, B(), size());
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
        f7629c = androidx.datastore.preferences.protobuf.d.c() ? new k(aVar) : new d(aVar);
        f7630d = new b();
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
        return new j(f7629c.a(bArr, i6, i7));
    }

    public static g i(String str) {
        return new j(str.getBytes(z.f7824b));
    }

    static h m(int i6) {
        return new h(i6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int t(byte b6) {
        return b6 & 255;
    }

    private String v() {
        if (size() <= 50) {
            return l1.a(this);
        }
        return l1.a(r(0, 47)) + "...";
    }

    static g x(byte[] bArr) {
        return new j(bArr);
    }

    static g y(byte[] bArr, int i6, int i7) {
        return new e(bArr, i6, i7);
    }

    public abstract byte d(int i6);

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iP = this.f7631a;
        if (iP == 0) {
            int size = size();
            iP = p(size, 0, size);
            if (iP == 0) {
                iP = 1;
            }
            this.f7631a = iP;
        }
        return iP;
    }

    protected abstract void j(byte[] bArr, int i6, int i7, int i8);

    abstract byte k(int i6);

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public InterfaceC0100g iterator() {
        return new a();
    }

    public abstract androidx.datastore.preferences.protobuf.h o();

    protected abstract int p(int i6, int i7, int i8);

    protected final int q() {
        return this.f7631a;
    }

    public abstract g r(int i6, int i7);

    public final byte[] s() {
        int size = size();
        if (size == 0) {
            return z.f7826d;
        }
        byte[] bArr = new byte[size];
        j(bArr, 0, 0, size);
        return bArr;
    }

    public abstract int size();

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), v());
    }

    abstract void z(androidx.datastore.preferences.protobuf.f fVar) throws IOException;
}
