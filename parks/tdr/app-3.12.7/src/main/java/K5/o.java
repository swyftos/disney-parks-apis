package K5;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Exception.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class o extends A.e.d.a.b.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final B<A.e.d.a.b.AbstractC0065e.AbstractC0067b> f4828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final A.e.d.a.b.c f4829d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f4830e;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Exception.java */
    static final class b extends A.e.d.a.b.c.AbstractC0062a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f4831a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f4832b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private B<A.e.d.a.b.AbstractC0065e.AbstractC0067b> f4833c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private A.e.d.a.b.c f4834d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Integer f4835e;

        b() {
        }

        @Override // K5.A.e.d.a.b.c.AbstractC0062a
        public A.e.d.a.b.c a() {
            String str = "";
            if (this.f4831a == null) {
                str = " type";
            }
            if (this.f4833c == null) {
                str = str + " frames";
            }
            if (this.f4835e == null) {
                str = str + " overflowCount";
            }
            if (str.isEmpty()) {
                return new o(this.f4831a, this.f4832b, this.f4833c, this.f4834d, this.f4835e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // K5.A.e.d.a.b.c.AbstractC0062a
        public A.e.d.a.b.c.AbstractC0062a b(A.e.d.a.b.c cVar) {
            this.f4834d = cVar;
            return this;
        }

        @Override // K5.A.e.d.a.b.c.AbstractC0062a
        public A.e.d.a.b.c.AbstractC0062a c(B<A.e.d.a.b.AbstractC0065e.AbstractC0067b> b10) {
            if (b10 == null) {
                throw new NullPointerException("Null frames");
            }
            this.f4833c = b10;
            return this;
        }

        @Override // K5.A.e.d.a.b.c.AbstractC0062a
        public A.e.d.a.b.c.AbstractC0062a d(int i10) {
            this.f4835e = Integer.valueOf(i10);
            return this;
        }

        @Override // K5.A.e.d.a.b.c.AbstractC0062a
        public A.e.d.a.b.c.AbstractC0062a e(String str) {
            this.f4832b = str;
            return this;
        }

        @Override // K5.A.e.d.a.b.c.AbstractC0062a
        public A.e.d.a.b.c.AbstractC0062a f(String str) {
            if (str == null) {
                throw new NullPointerException("Null type");
            }
            this.f4831a = str;
            return this;
        }
    }

    @Override // K5.A.e.d.a.b.c
    public A.e.d.a.b.c b() {
        return this.f4829d;
    }

    @Override // K5.A.e.d.a.b.c
    public B<A.e.d.a.b.AbstractC0065e.AbstractC0067b> c() {
        return this.f4828c;
    }

    @Override // K5.A.e.d.a.b.c
    public int d() {
        return this.f4830e;
    }

    @Override // K5.A.e.d.a.b.c
    public String e() {
        return this.f4827b;
    }

    public boolean equals(Object obj) {
        String str;
        A.e.d.a.b.c cVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof A.e.d.a.b.c) {
            A.e.d.a.b.c cVar2 = (A.e.d.a.b.c) obj;
            if (this.f4826a.equals(cVar2.f()) && ((str = this.f4827b) != null ? str.equals(cVar2.e()) : cVar2.e() == null) && this.f4828c.equals(cVar2.c()) && ((cVar = this.f4829d) != null ? cVar.equals(cVar2.b()) : cVar2.b() == null) && this.f4830e == cVar2.d()) {
                return true;
            }
        }
        return false;
    }

    @Override // K5.A.e.d.a.b.c
    public String f() {
        return this.f4826a;
    }

    public int hashCode() {
        int iHashCode = (this.f4826a.hashCode() ^ 1000003) * 1000003;
        String str = this.f4827b;
        int iHashCode2 = (((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f4828c.hashCode()) * 1000003;
        A.e.d.a.b.c cVar = this.f4829d;
        return this.f4830e ^ ((iHashCode2 ^ (cVar != null ? cVar.hashCode() : 0)) * 1000003);
    }

    public String toString() {
        return "Exception{type=" + this.f4826a + ", reason=" + this.f4827b + ", frames=" + this.f4828c + ", causedBy=" + this.f4829d + ", overflowCount=" + this.f4830e + "}";
    }

    private o(String str, String str2, B<A.e.d.a.b.AbstractC0065e.AbstractC0067b> b10, A.e.d.a.b.c cVar, int i10) {
        this.f4826a = str;
        this.f4827b = str2;
        this.f4828c = b10;
        this.f4829d = cVar;
        this.f4830e = i10;
    }
}
