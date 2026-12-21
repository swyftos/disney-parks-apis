package p110i4;

import java.util.Arrays;
import p097h4.i;

/* JADX INFO: compiled from: AutoValue_BackendRequest.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterable<i> f34403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f34404b;

    /* JADX INFO: compiled from: AutoValue_BackendRequest.java */
    static final class b extends f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Iterable<i> f34405a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f34406b;

        b() {
        }

        @Override // i4.f.a
        public f a() {
            String str = "";
            if (this.f34405a == null) {
                str = " events";
            }
            if (str.isEmpty()) {
                return new a(this.f34405a, this.f34406b);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // i4.f.a
        public f.a b(Iterable<i> iterable) {
            if (iterable == null) {
                throw new NullPointerException("Null events");
            }
            this.f34405a = iterable;
            return this;
        }

        @Override // i4.f.a
        public f.a c(byte[] bArr) {
            this.f34406b = bArr;
            return this;
        }
    }

    @Override // p110i4.f
    public Iterable<i> b() {
        return this.f34403a;
    }

    @Override // p110i4.f
    public byte[] c() {
        return this.f34404b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f34403a.equals(fVar.b())) {
                if (Arrays.equals(this.f34404b, fVar instanceof a ? ((a) fVar).f34404b : fVar.c())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f34404b) ^ ((this.f34403a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "BackendRequest{events=" + this.f34403a + ", extras=" + Arrays.toString(this.f34404b) + "}";
    }

    private a(Iterable<i> iterable, byte[] bArr) {
        this.f34403a = iterable;
        this.f34404b = bArr;
    }
}
