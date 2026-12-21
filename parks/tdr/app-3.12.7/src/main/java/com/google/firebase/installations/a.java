package com.google.firebase.installations;

/* JADX INFO: compiled from: AutoValue_InstallationTokenResult.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f31898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f31899b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f31900c;

    /* JADX INFO: compiled from: AutoValue_InstallationTokenResult.java */
    static final class b extends f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f31901a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f31902b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Long f31903c;

        b() {
        }

        @Override // com.google.firebase.installations.f.a
        public f a() {
            String str = "";
            if (this.f31901a == null) {
                str = " token";
            }
            if (this.f31902b == null) {
                str = str + " tokenExpirationTimestamp";
            }
            if (this.f31903c == null) {
                str = str + " tokenCreationTimestamp";
            }
            if (str.isEmpty()) {
                return new a(this.f31901a, this.f31902b.longValue(), this.f31903c.longValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.installations.f.a
        public f.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null token");
            }
            this.f31901a = str;
            return this;
        }

        @Override // com.google.firebase.installations.f.a
        public f.a c(long j10) {
            this.f31903c = Long.valueOf(j10);
            return this;
        }

        @Override // com.google.firebase.installations.f.a
        public f.a d(long j10) {
            this.f31902b = Long.valueOf(j10);
            return this;
        }
    }

    @Override // com.google.firebase.installations.f
    public String b() {
        return this.f31898a;
    }

    @Override // com.google.firebase.installations.f
    public long c() {
        return this.f31900c;
    }

    @Override // com.google.firebase.installations.f
    public long d() {
        return this.f31899b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f31898a.equals(fVar.b()) && this.f31899b == fVar.d() && this.f31900c == fVar.c()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f31898a.hashCode() ^ 1000003) * 1000003;
        long j10 = this.f31899b;
        long j11 = this.f31900c;
        return ((int) (j11 ^ (j11 >>> 32))) ^ ((iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003);
    }

    public String toString() {
        return "InstallationTokenResult{token=" + this.f31898a + ", tokenExpirationTimestamp=" + this.f31899b + ", tokenCreationTimestamp=" + this.f31900c + "}";
    }

    private a(String str, long j10, long j11) {
        this.f31898a = str;
        this.f31899b = j10;
        this.f31900c = j11;
    }
}
