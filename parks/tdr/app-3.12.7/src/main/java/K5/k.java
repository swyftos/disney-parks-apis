package K5;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class k extends A.e.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f4788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final A.e.d.a f4790c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final A.e.d.c f4791d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final A.e.d.AbstractC0069d f4792e;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event.java */
    static final class b extends A.e.d.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f4793a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f4794b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private A.e.d.a f4795c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private A.e.d.c f4796d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private A.e.d.AbstractC0069d f4797e;

        @Override // K5.A.e.d.b
        public A.e.d a() {
            String str = "";
            if (this.f4793a == null) {
                str = " timestamp";
            }
            if (this.f4794b == null) {
                str = str + " type";
            }
            if (this.f4795c == null) {
                str = str + " app";
            }
            if (this.f4796d == null) {
                str = str + " device";
            }
            if (str.isEmpty()) {
                return new k(this.f4793a.longValue(), this.f4794b, this.f4795c, this.f4796d, this.f4797e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // K5.A.e.d.b
        public A.e.d.b b(A.e.d.a aVar) {
            if (aVar == null) {
                throw new NullPointerException("Null app");
            }
            this.f4795c = aVar;
            return this;
        }

        @Override // K5.A.e.d.b
        public A.e.d.b c(A.e.d.c cVar) {
            if (cVar == null) {
                throw new NullPointerException("Null device");
            }
            this.f4796d = cVar;
            return this;
        }

        @Override // K5.A.e.d.b
        public A.e.d.b d(A.e.d.AbstractC0069d abstractC0069d) {
            this.f4797e = abstractC0069d;
            return this;
        }

        @Override // K5.A.e.d.b
        public A.e.d.b e(long j10) {
            this.f4793a = Long.valueOf(j10);
            return this;
        }

        @Override // K5.A.e.d.b
        public A.e.d.b f(String str) {
            if (str == null) {
                throw new NullPointerException("Null type");
            }
            this.f4794b = str;
            return this;
        }

        b() {
        }

        private b(A.e.d dVar) {
            this.f4793a = Long.valueOf(dVar.e());
            this.f4794b = dVar.f();
            this.f4795c = dVar.b();
            this.f4796d = dVar.c();
            this.f4797e = dVar.d();
        }
    }

    @Override // K5.A.e.d
    public A.e.d.a b() {
        return this.f4790c;
    }

    @Override // K5.A.e.d
    public A.e.d.c c() {
        return this.f4791d;
    }

    @Override // K5.A.e.d
    public A.e.d.AbstractC0069d d() {
        return this.f4792e;
    }

    @Override // K5.A.e.d
    public long e() {
        return this.f4788a;
    }

    public boolean equals(Object obj) {
        A.e.d.AbstractC0069d abstractC0069d;
        if (obj == this) {
            return true;
        }
        if (obj instanceof A.e.d) {
            A.e.d dVar = (A.e.d) obj;
            if (this.f4788a == dVar.e() && this.f4789b.equals(dVar.f()) && this.f4790c.equals(dVar.b()) && this.f4791d.equals(dVar.c()) && ((abstractC0069d = this.f4792e) != null ? abstractC0069d.equals(dVar.d()) : dVar.d() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // K5.A.e.d
    public String f() {
        return this.f4789b;
    }

    @Override // K5.A.e.d
    public A.e.d.b g() {
        return new b(this);
    }

    public int hashCode() {
        long j10 = this.f4788a;
        int iHashCode = (((((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f4789b.hashCode()) * 1000003) ^ this.f4790c.hashCode()) * 1000003) ^ this.f4791d.hashCode()) * 1000003;
        A.e.d.AbstractC0069d abstractC0069d = this.f4792e;
        return (abstractC0069d == null ? 0 : abstractC0069d.hashCode()) ^ iHashCode;
    }

    public String toString() {
        return "Event{timestamp=" + this.f4788a + ", type=" + this.f4789b + ", app=" + this.f4790c + ", device=" + this.f4791d + ", log=" + this.f4792e + "}";
    }

    private k(long j10, String str, A.e.d.a aVar, A.e.d.c cVar, A.e.d.AbstractC0069d abstractC0069d) {
        this.f4788a = j10;
        this.f4789b = str;
        this.f4790c = aVar;
        this.f4791d = cVar;
        this.f4792e = abstractC0069d;
    }
}
