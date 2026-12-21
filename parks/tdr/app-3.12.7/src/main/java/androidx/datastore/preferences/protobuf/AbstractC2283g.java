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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class AbstractC2283g implements Iterable<Byte>, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AbstractC2283g f18110b = new j(C2300y.f18362d);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final f f18111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Comparator<AbstractC2283g> f18112d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f18113a = 0;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g$a */
    /* JADX INFO: compiled from: ByteString.java */
    class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f18114a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f18115b;

        a() {
            this.f18115b = AbstractC2283g.this.size();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f18114a < this.f18115b;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2283g.InterfaceC0210g
        public byte nextByte() {
            int i10 = this.f18114a;
            if (i10 >= this.f18115b) {
                throw new NoSuchElementException();
            }
            this.f18114a = i10 + 1;
            return AbstractC2283g.this.r(i10);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g$b */
    /* JADX INFO: compiled from: ByteString.java */
    class b implements Comparator<AbstractC2283g> {
        b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(AbstractC2283g abstractC2283g, AbstractC2283g abstractC2283g2) {
            InterfaceC0210g it = abstractC2283g.iterator();
            InterfaceC0210g it2 = abstractC2283g2.iterator();
            while (it.hasNext() && it2.hasNext()) {
                int iCompareTo = Integer.valueOf(AbstractC2283g.B(it.nextByte())).compareTo(Integer.valueOf(AbstractC2283g.B(it2.nextByte())));
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
            }
            return Integer.valueOf(abstractC2283g.size()).compareTo(Integer.valueOf(abstractC2283g2.size()));
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g$c */
    /* JADX INFO: compiled from: ByteString.java */
    static abstract class c implements InterfaceC0210g {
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

        @Override // androidx.datastore.preferences.protobuf.AbstractC2283g.f
        public byte[] a(byte[] bArr, int i10, int i11) {
            return Arrays.copyOfRange(bArr, i10, i11 + i10);
        }

        /* synthetic */ d(a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g$e */
    /* JADX INFO: compiled from: ByteString.java */
    private static final class e extends j {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f18117f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f18118g;

        e(byte[] bArr, int i10, int i11) {
            super(bArr);
            AbstractC2283g.h(i10, i10 + i11, bArr.length);
            this.f18117f = i10;
            this.f18118g = i11;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2283g.j
        protected int K() {
            return this.f18117f;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2283g.j, androidx.datastore.preferences.protobuf.AbstractC2283g
        public byte d(int i10) {
            AbstractC2283g.g(i10, size());
            return this.f18121e[this.f18117f + i10];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2283g.j, androidx.datastore.preferences.protobuf.AbstractC2283g
        protected void n(byte[] bArr, int i10, int i11, int i12) {
            System.arraycopy(this.f18121e, K() + i10, bArr, i11, i12);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2283g.j, androidx.datastore.preferences.protobuf.AbstractC2283g
        byte r(int i10) {
            return this.f18121e[this.f18117f + i10];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2283g.j, androidx.datastore.preferences.protobuf.AbstractC2283g
        public int size() {
            return this.f18118g;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g$f */
    /* JADX INFO: compiled from: ByteString.java */
    private interface f {
        byte[] a(byte[] bArr, int i10, int i11);
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g$g, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ByteString.java */
    public interface InterfaceC0210g extends Iterator<Byte> {
        byte nextByte();
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g$h */
    /* JADX INFO: compiled from: ByteString.java */
    static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CodedOutputStream f18119a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f18120b;

        /* synthetic */ h(int i10, a aVar) {
            this(i10);
        }

        public AbstractC2283g a() {
            this.f18119a.c();
            return new j(this.f18120b);
        }

        public CodedOutputStream b() {
            return this.f18119a;
        }

        private h(int i10) {
            byte[] bArr = new byte[i10];
            this.f18120b = bArr;
            this.f18119a = CodedOutputStream.f0(bArr);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g$i */
    /* JADX INFO: compiled from: ByteString.java */
    static abstract class i extends AbstractC2283g {
        /* synthetic */ i(a aVar) {
            this();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2283g, java.lang.Iterable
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
        protected final byte[] f18121e;

        j(byte[] bArr) {
            super(null);
            bArr.getClass();
            this.f18121e = bArr;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2283g
        final void I(AbstractC2282f abstractC2282f) throws IOException {
            abstractC2282f.a(this.f18121e, K(), size());
        }

        final boolean J(AbstractC2283g abstractC2283g, int i10, int i11) {
            if (i11 > abstractC2283g.size()) {
                throw new IllegalArgumentException("Length too large: " + i11 + size());
            }
            int i12 = i10 + i11;
            if (i12 > abstractC2283g.size()) {
                throw new IllegalArgumentException("Ran off end of other: " + i10 + ", " + i11 + ", " + abstractC2283g.size());
            }
            if (!(abstractC2283g instanceof j)) {
                return abstractC2283g.x(i10, i12).equals(x(0, i11));
            }
            j jVar = (j) abstractC2283g;
            byte[] bArr = this.f18121e;
            byte[] bArr2 = jVar.f18121e;
            int iK = K() + i11;
            int iK2 = K();
            int iK3 = jVar.K() + i10;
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

        @Override // androidx.datastore.preferences.protobuf.AbstractC2283g
        public byte d(int i10) {
            return this.f18121e[i10];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2283g
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AbstractC2283g) || size() != ((AbstractC2283g) obj).size()) {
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

        @Override // androidx.datastore.preferences.protobuf.AbstractC2283g
        protected void n(byte[] bArr, int i10, int i11, int i12) {
            System.arraycopy(this.f18121e, i10, bArr, i11, i12);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2283g
        byte r(int i10) {
            return this.f18121e[i10];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2283g
        public int size() {
            return this.f18121e.length;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2283g
        public final AbstractC2284h u() {
            return AbstractC2284h.k(this.f18121e, K(), size(), true);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2283g
        protected final int v(int i10, int i11, int i12) {
            return C2300y.h(i10, this.f18121e, K() + i11, i12);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2283g
        public final AbstractC2283g x(int i10, int i11) {
            int iH = AbstractC2283g.h(i10, i11, size());
            return iH == 0 ? AbstractC2283g.f18110b : new e(this.f18121e, K() + i10, iH);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g$k */
    /* JADX INFO: compiled from: ByteString.java */
    private static final class k implements f {
        private k() {
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2283g.f
        public byte[] a(byte[] bArr, int i10, int i11) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            return bArr2;
        }

        /* synthetic */ k(a aVar) {
            this();
        }
    }

    static {
        a aVar = null;
        f18111c = C2280d.c() ? new k(aVar) : new d(aVar);
        f18112d = new b();
    }

    AbstractC2283g() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int B(byte b10) {
        return b10 & 255;
    }

    private String C() {
        if (size() <= 50) {
            return k0.a(this);
        }
        return k0.a(x(0, 47)) + "...";
    }

    static AbstractC2283g D(byte[] bArr) {
        return new j(bArr);
    }

    static AbstractC2283g H(byte[] bArr, int i10, int i11) {
        return new e(bArr, i10, i11);
    }

    static void g(int i10, int i11) {
        if (((i11 - (i10 + 1)) | i10) < 0) {
            if (i10 < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i10);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i10 + ", " + i11);
        }
    }

    static int h(int i10, int i11, int i12) {
        int i13 = i11 - i10;
        if ((i10 | i11 | i13 | (i12 - i11)) >= 0) {
            return i13;
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i10 + " < 0");
        }
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i10 + ", " + i11);
        }
        throw new IndexOutOfBoundsException("End index: " + i11 + " >= " + i12);
    }

    public static AbstractC2283g i(byte[] bArr) {
        return j(bArr, 0, bArr.length);
    }

    public static AbstractC2283g j(byte[] bArr, int i10, int i11) {
        h(i10, i10 + i11, bArr.length);
        return new j(f18111c.a(bArr, i10, i11));
    }

    public static AbstractC2283g k(String str) {
        return new j(str.getBytes(C2300y.f18360b));
    }

    static h t(int i10) {
        return new h(i10, null);
    }

    abstract void I(AbstractC2282f abstractC2282f) throws IOException;

    public abstract byte d(int i10);

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iV = this.f18113a;
        if (iV == 0) {
            int size = size();
            iV = v(size, 0, size);
            if (iV == 0) {
                iV = 1;
            }
            this.f18113a = iV;
        }
        return iV;
    }

    protected abstract void n(byte[] bArr, int i10, int i11, int i12);

    abstract byte r(int i10);

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public InterfaceC0210g iterator() {
        return new a();
    }

    public abstract int size();

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), C());
    }

    public abstract AbstractC2284h u();

    protected abstract int v(int i10, int i11, int i12);

    protected final int w() {
        return this.f18113a;
    }

    public abstract AbstractC2283g x(int i10, int i11);

    public final byte[] y() {
        int size = size();
        if (size == 0) {
            return C2300y.f18362d;
        }
        byte[] bArr = new byte[size];
        n(bArr, 0, 0, size);
        return bArr;
    }
}
