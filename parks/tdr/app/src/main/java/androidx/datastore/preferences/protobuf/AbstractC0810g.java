package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ByteString.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class AbstractC0810g implements Iterable<Byte>, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AbstractC0810g f8758b = new j(C0827y.f9010d);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final f f8759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Comparator<AbstractC0810g> f8760d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f8761a = 0;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g$a */
    /* JADX INFO: compiled from: ByteString.java */
    class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f8762a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f8763b;

        a() {
            this.f8763b = AbstractC0810g.this.size();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f8762a < this.f8763b;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0810g.InterfaceC0094g
        public byte nextByte() {
            int i5 = this.f8762a;
            if (i5 >= this.f8763b) {
                throw new NoSuchElementException();
            }
            this.f8762a = i5 + 1;
            return AbstractC0810g.this.r(i5);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g$b */
    /* JADX INFO: compiled from: ByteString.java */
    class b implements Comparator<AbstractC0810g> {
        b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(AbstractC0810g abstractC0810g, AbstractC0810g abstractC0810g2) {
            InterfaceC0094g it = abstractC0810g.iterator();
            InterfaceC0094g it2 = abstractC0810g2.iterator();
            while (it.hasNext() && it2.hasNext()) {
                int iCompareTo = Integer.valueOf(AbstractC0810g.z(it.nextByte())).compareTo(Integer.valueOf(AbstractC0810g.z(it2.nextByte())));
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
            }
            return Integer.valueOf(abstractC0810g.size()).compareTo(Integer.valueOf(abstractC0810g2.size()));
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g$c */
    /* JADX INFO: compiled from: ByteString.java */
    static abstract class c implements InterfaceC0094g {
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

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g$d */
    /* JADX INFO: compiled from: ByteString.java */
    private static final class d implements f {
        private d() {
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0810g.f
        public byte[] a(byte[] bArr, int i5, int i6) {
            return Arrays.copyOfRange(bArr, i5, i6 + i5);
        }

        /* synthetic */ d(a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g$e */
    /* JADX INFO: compiled from: ByteString.java */
    private static final class e extends j {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f8765f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f8766g;

        e(byte[] bArr, int i5, int i6) {
            super(bArr);
            AbstractC0810g.h(i5, i5 + i6, bArr.length);
            this.f8765f = i5;
            this.f8766g = i6;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0810g.j
        protected int K() {
            return this.f8765f;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0810g.j, androidx.datastore.preferences.protobuf.AbstractC0810g
        public byte d(int i5) {
            AbstractC0810g.g(i5, size());
            return this.f8769e[this.f8765f + i5];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0810g.j, androidx.datastore.preferences.protobuf.AbstractC0810g
        protected void n(byte[] bArr, int i5, int i6, int i7) {
            System.arraycopy(this.f8769e, K() + i5, bArr, i6, i7);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0810g.j, androidx.datastore.preferences.protobuf.AbstractC0810g
        byte r(int i5) {
            return this.f8769e[this.f8765f + i5];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0810g.j, androidx.datastore.preferences.protobuf.AbstractC0810g
        public int size() {
            return this.f8766g;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g$f */
    /* JADX INFO: compiled from: ByteString.java */
    private interface f {
        byte[] a(byte[] bArr, int i5, int i6);
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g$g, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ByteString.java */
    public interface InterfaceC0094g extends Iterator<Byte> {
        byte nextByte();
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g$h */
    /* JADX INFO: compiled from: ByteString.java */
    static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CodedOutputStream f8767a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f8768b;

        /* synthetic */ h(int i5, a aVar) {
            this(i5);
        }

        public AbstractC0810g a() {
            this.f8767a.c();
            return new j(this.f8768b);
        }

        public CodedOutputStream b() {
            return this.f8767a;
        }

        private h(int i5) {
            byte[] bArr = new byte[i5];
            this.f8768b = bArr;
            this.f8767a = CodedOutputStream.f0(bArr);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g$i */
    /* JADX INFO: compiled from: ByteString.java */
    static abstract class i extends AbstractC0810g {
        /* synthetic */ i(a aVar) {
            this();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0810g, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
            return super.iterator();
        }

        private i() {
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g$j */
    /* JADX INFO: compiled from: ByteString.java */
    private static class j extends i {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected final byte[] f8769e;

        j(byte[] bArr) {
            super(null);
            bArr.getClass();
            this.f8769e = bArr;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0810g
        final void G(AbstractC0809f abstractC0809f) throws IOException {
            abstractC0809f.a(this.f8769e, K(), size());
        }

        final boolean J(AbstractC0810g abstractC0810g, int i5, int i6) {
            if (i6 > abstractC0810g.size()) {
                throw new IllegalArgumentException("Length too large: " + i6 + size());
            }
            int i7 = i5 + i6;
            if (i7 > abstractC0810g.size()) {
                throw new IllegalArgumentException("Ran off end of other: " + i5 + ", " + i6 + ", " + abstractC0810g.size());
            }
            if (!(abstractC0810g instanceof j)) {
                return abstractC0810g.x(i5, i7).equals(x(0, i6));
            }
            j jVar = (j) abstractC0810g;
            byte[] bArr = this.f8769e;
            byte[] bArr2 = jVar.f8769e;
            int iK = K() + i6;
            int iK2 = K();
            int iK3 = jVar.K() + i5;
            while (iK2 < iK) {
                if (bArr[iK2] != bArr2[iK3]) {
                    return false;
                }
                iK2++;
                iK3++;
            }
            return true;
        }

        protected int K() {
            return 0;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0810g
        public byte d(int i5) {
            return this.f8769e[i5];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0810g
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AbstractC0810g) || size() != ((AbstractC0810g) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof j)) {
                return obj.equals(this);
            }
            j jVar = (j) obj;
            int iW = w();
            int iW2 = jVar.w();
            if (iW == 0 || iW2 == 0 || iW == iW2) {
                return J(jVar, 0, size());
            }
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0810g
        protected void n(byte[] bArr, int i5, int i6, int i7) {
            System.arraycopy(this.f8769e, i5, bArr, i6, i7);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0810g
        byte r(int i5) {
            return this.f8769e[i5];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0810g
        public int size() {
            return this.f8769e.length;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0810g
        public final AbstractC0811h u() {
            return AbstractC0811h.k(this.f8769e, K(), size(), true);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0810g
        protected final int v(int i5, int i6, int i7) {
            return C0827y.h(i5, this.f8769e, K() + i6, i7);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0810g
        public final AbstractC0810g x(int i5, int i6) {
            int iH = AbstractC0810g.h(i5, i6, size());
            return iH == 0 ? AbstractC0810g.f8758b : new e(this.f8769e, K() + i5, iH);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g$k */
    /* JADX INFO: compiled from: ByteString.java */
    private static final class k implements f {
        private k() {
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0810g.f
        public byte[] a(byte[] bArr, int i5, int i6) {
            byte[] bArr2 = new byte[i6];
            System.arraycopy(bArr, i5, bArr2, 0, i6);
            return bArr2;
        }

        /* synthetic */ k(a aVar) {
            this();
        }
    }

    static {
        a aVar = null;
        f8759c = C0807d.c() ? new k(aVar) : new d(aVar);
        f8760d = new b();
    }

    AbstractC0810g() {
    }

    private String C() {
        if (size() <= 50) {
            return k0.a(this);
        }
        return k0.a(x(0, 47)) + "...";
    }

    static AbstractC0810g D(byte[] bArr) {
        return new j(bArr);
    }

    static AbstractC0810g E(byte[] bArr, int i5, int i6) {
        return new e(bArr, i5, i6);
    }

    static void g(int i5, int i6) {
        if (((i6 - (i5 + 1)) | i5) < 0) {
            if (i5 < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i5);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i5 + ", " + i6);
        }
    }

    static int h(int i5, int i6, int i7) {
        int i8 = i6 - i5;
        if ((i5 | i6 | i8 | (i7 - i6)) >= 0) {
            return i8;
        }
        if (i5 < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i5 + " < 0");
        }
        if (i6 < i5) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i5 + ", " + i6);
        }
        throw new IndexOutOfBoundsException("End index: " + i6 + " >= " + i7);
    }

    public static AbstractC0810g i(byte[] bArr) {
        return j(bArr, 0, bArr.length);
    }

    public static AbstractC0810g j(byte[] bArr, int i5, int i6) {
        h(i5, i5 + i6, bArr.length);
        return new j(f8759c.a(bArr, i5, i6));
    }

    public static AbstractC0810g k(String str) {
        return new j(str.getBytes(C0827y.f9008b));
    }

    static h t(int i5) {
        return new h(i5, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int z(byte b5) {
        return b5 & 255;
    }

    abstract void G(AbstractC0809f abstractC0809f) throws IOException;

    public abstract byte d(int i5);

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iV = this.f8761a;
        if (iV == 0) {
            int size = size();
            iV = v(size, 0, size);
            if (iV == 0) {
                iV = 1;
            }
            this.f8761a = iV;
        }
        return iV;
    }

    protected abstract void n(byte[] bArr, int i5, int i6, int i7);

    abstract byte r(int i5);

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public InterfaceC0094g iterator() {
        return new a();
    }

    public abstract int size();

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), C());
    }

    public abstract AbstractC0811h u();

    protected abstract int v(int i5, int i6, int i7);

    protected final int w() {
        return this.f8761a;
    }

    public abstract AbstractC0810g x(int i5, int i6);

    public final byte[] y() {
        int size = size();
        if (size == 0) {
            return C0827y.f9010d;
        }
        byte[] bArr = new byte[size];
        n(bArr, 0, 0, size);
        return bArr;
    }
}
