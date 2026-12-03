package N5;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class k extends A.e.d {
    private final long a;
    private final String b;
    private final A.e.d.a c;
    private final A.e.d.c d;
    private final A.e.d.AbstractC0025d e;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event.java */
    static final class b extends A.e.d.b {
        private Long a;
        private String b;
        private A.e.d.a c;
        private A.e.d.c d;
        private A.e.d.AbstractC0025d e;

        @Override // N5.A.e.d.b
        public A.e.d a() {
            String str = "";
            if (this.a == null) {
                str = " timestamp";
            }
            if (this.b == null) {
                str = str + " type";
            }
            if (this.c == null) {
                str = str + " app";
            }
            if (this.d == null) {
                str = str + " device";
            }
            if (str.isEmpty()) {
                return new k(this.a.longValue(), this.b, this.c, this.d, this.e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // N5.A.e.d.b
        public A.e.d.b b(A.e.d.a aVar) {
            if (aVar == null) {
                throw new NullPointerException("Null app");
            }
            this.c = aVar;
            return this;
        }

        @Override // N5.A.e.d.b
        public A.e.d.b c(A.e.d.c cVar) {
            if (cVar == null) {
                throw new NullPointerException("Null device");
            }
            this.d = cVar;
            return this;
        }

        @Override // N5.A.e.d.b
        public A.e.d.b d(A.e.d.AbstractC0025d abstractC0025d) {
            this.e = abstractC0025d;
            return this;
        }

        @Override // N5.A.e.d.b
        public A.e.d.b e(long j) {
            this.a = Long.valueOf(j);
            return this;
        }

        @Override // N5.A.e.d.b
        public A.e.d.b f(String str) {
            if (str == null) {
                throw new NullPointerException("Null type");
            }
            this.b = str;
            return this;
        }

        b() {
        }

        private b(A.e.d dVar) {
            this.a = Long.valueOf(dVar.e());
            this.b = dVar.f();
            this.c = dVar.b();
            this.d = dVar.c();
            this.e = dVar.d();
        }
    }

    @Override // N5.A.e.d
    public A.e.d.a b() {
        return this.c;
    }

    @Override // N5.A.e.d
    public A.e.d.c c() {
        return this.d;
    }

    @Override // N5.A.e.d
    public A.e.d.AbstractC0025d d() {
        return this.e;
    }

    @Override // N5.A.e.d
    public long e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        A.e.d.AbstractC0025d abstractC0025d;
        if (obj == this) {
            return true;
        }
        if (obj instanceof A.e.d) {
            A.e.d dVar = (A.e.d) obj;
            if (this.a == dVar.e() && this.b.equals(dVar.f()) && this.c.equals(dVar.b()) && this.d.equals(dVar.c()) && ((abstractC0025d = this.e) != null ? abstractC0025d.equals(dVar.d()) : dVar.d() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // N5.A.e.d
    public String f() {
        return this.b;
    }

    @Override // N5.A.e.d
    public A.e.d.b g() {
        return new b(this);
    }

    public int hashCode() {
        long j = this.a;
        int iHashCode = (((((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003;
        A.e.d.AbstractC0025d abstractC0025d = this.e;
        return (abstractC0025d == null ? 0 : abstractC0025d.hashCode()) ^ iHashCode;
    }

    public String toString() {
        return "Event{timestamp=" + this.a + ", type=" + this.b + ", app=" + this.c + ", device=" + this.d + ", log=" + this.e + "}";
    }

    private k(long j, String str, A.e.d.a aVar, A.e.d.c cVar, A.e.d.AbstractC0025d abstractC0025d) {
        this.a = j;
        this.b = str;
        this.c = aVar;
        this.d = cVar;
        this.e = abstractC0025d;
    }
}
