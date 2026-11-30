package n90;

import java.util.Arrays;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
final class a extends f {
    private final Iterable<m90.i> a;
    private final byte[] b;

    static final class b extends f.a {
        private Iterable<m90.i> a;
        private byte[] b;

        b() {
        }

        @Override // n90.f.a
        public f a() {
            String str = "";
            if (this.a == null) {
                str = " events";
            }
            if (str.isEmpty()) {
                return new a(this.a, this.b);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // n90.f.a
        public f.a b(Iterable<m90.i> iterable) {
            if (iterable == null) {
                throw new NullPointerException("Null events");
            }
            this.a = iterable;
            return this;
        }

        @Override // n90.f.a
        public f.a c(byte[] bArr) {
            this.b = bArr;
            return this;
        }
    }

    @Override // n90.f
    public Iterable<m90.i> b() {
        return this.a;
    }

    @Override // n90.f
    public byte[] c() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.a.equals(fVar.b())) {
                if (Arrays.equals(this.b, fVar instanceof a ? ((a) fVar).b : fVar.c())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.b) ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "BackendRequest{events=" + this.a + ", extras=" + Arrays.toString(this.b) + "}";
    }

    private a(Iterable<m90.i> iterable, byte[] bArr) {
        this.a = iterable;
        this.b = bArr;
    }
}
