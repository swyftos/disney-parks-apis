package K5;

import java.util.Arrays;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_FilesPayload_File.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class f extends A.d.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f4730b;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_FilesPayload_File.java */
    static final class b extends A.d.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f4731a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f4732b;

        b() {
        }

        @Override // K5.A.d.b.a
        public A.d.b a() {
            String str = "";
            if (this.f4731a == null) {
                str = " filename";
            }
            if (this.f4732b == null) {
                str = str + " contents";
            }
            if (str.isEmpty()) {
                return new f(this.f4731a, this.f4732b);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // K5.A.d.b.a
        public A.d.b.a b(byte[] bArr) {
            if (bArr == null) {
                throw new NullPointerException("Null contents");
            }
            this.f4732b = bArr;
            return this;
        }

        @Override // K5.A.d.b.a
        public A.d.b.a c(String str) {
            if (str == null) {
                throw new NullPointerException("Null filename");
            }
            this.f4731a = str;
            return this;
        }
    }

    @Override // K5.A.d.b
    public byte[] b() {
        return this.f4730b;
    }

    @Override // K5.A.d.b
    public String c() {
        return this.f4729a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof A.d.b) {
            A.d.b bVar = (A.d.b) obj;
            if (this.f4729a.equals(bVar.c())) {
                if (Arrays.equals(this.f4730b, bVar instanceof f ? ((f) bVar).f4730b : bVar.b())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f4730b) ^ ((this.f4729a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "File{filename=" + this.f4729a + ", contents=" + Arrays.toString(this.f4730b) + "}";
    }

    private f(String str, byte[] bArr) {
        this.f4729a = str;
        this.f4730b = bArr;
    }
}
