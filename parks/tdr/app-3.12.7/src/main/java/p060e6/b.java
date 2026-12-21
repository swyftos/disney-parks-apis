package p060e6;

/* JADX INFO: compiled from: AutoValue_TokenResult.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f33035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f33036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f.b f33037c;

    /* JADX INFO: renamed from: e6.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoValue_TokenResult.java */
    static final class C0327b extends f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f33038a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f33039b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private f.b f33040c;

        C0327b() {
        }

        @Override // e6.f.a
        public f a() {
            String str = "";
            if (this.f33039b == null) {
                str = " tokenExpirationTimestamp";
            }
            if (str.isEmpty()) {
                return new b(this.f33038a, this.f33039b.longValue(), this.f33040c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // e6.f.a
        public f.a b(f.b bVar) {
            this.f33040c = bVar;
            return this;
        }

        @Override // e6.f.a
        public f.a c(String str) {
            this.f33038a = str;
            return this;
        }

        @Override // e6.f.a
        public f.a d(long j10) {
            this.f33039b = Long.valueOf(j10);
            return this;
        }
    }

    @Override // p060e6.f
    public f.b b() {
        return this.f33037c;
    }

    @Override // p060e6.f
    public String c() {
        return this.f33035a;
    }

    @Override // p060e6.f
    public long d() {
        return this.f33036b;
    }

    public boolean equals(Object obj) {
        f.b bVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            String str = this.f33035a;
            if (str != null ? str.equals(fVar.c()) : fVar.c() == null) {
                if (this.f33036b == fVar.d() && ((bVar = this.f33037c) != null ? bVar.equals(fVar.b()) : fVar.b() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f33035a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j10 = this.f33036b;
        int i10 = (((iHashCode ^ 1000003) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        f.b bVar = this.f33037c;
        return i10 ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "TokenResult{token=" + this.f33035a + ", tokenExpirationTimestamp=" + this.f33036b + ", responseCode=" + this.f33037c + "}";
    }

    private b(String str, long j10, f.b bVar) {
        this.f33035a = str;
        this.f33036b = j10;
        this.f33037c = bVar;
    }
}
