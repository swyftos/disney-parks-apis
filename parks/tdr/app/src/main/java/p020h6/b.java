package p020h6;

/* JADX INFO: compiled from: AutoValue_TokenResult.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class b extends f {
    private final String a;
    private final long b;
    private final f.b c;

    /* JADX INFO: renamed from: h6.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoValue_TokenResult.java */
    static final class C0086b extends f.a {
        private String a;
        private Long b;
        private f.b c;

        C0086b() {
        }

        @Override // h6.f.a
        public f a() {
            String str = "";
            if (this.b == null) {
                str = " tokenExpirationTimestamp";
            }
            if (str.isEmpty()) {
                return new b(this.a, this.b.longValue(), this.c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // h6.f.a
        public f.a b(f.b bVar) {
            this.c = bVar;
            return this;
        }

        @Override // h6.f.a
        public f.a c(String str) {
            this.a = str;
            return this;
        }

        @Override // h6.f.a
        public f.a d(long j) {
            this.b = Long.valueOf(j);
            return this;
        }
    }

    @Override // p020h6.f
    public f.b b() {
        return this.c;
    }

    @Override // p020h6.f
    public String c() {
        return this.a;
    }

    @Override // p020h6.f
    public long d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        f.b bVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            String str = this.a;
            if (str != null ? str.equals(fVar.c()) : fVar.c() == null) {
                if (this.b == fVar.d() && ((bVar = this.c) != null ? bVar.equals(fVar.b()) : fVar.b() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.b;
        int i = (((iHashCode ^ 1000003) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        f.b bVar = this.c;
        return i ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "TokenResult{token=" + this.a + ", tokenExpirationTimestamp=" + this.b + ", responseCode=" + this.c + "}";
    }

    private b(String str, long j, f.b bVar) {
        this.a = str;
        this.b = j;
        this.c = bVar;
    }
}
