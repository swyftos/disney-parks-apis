package K5;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class l extends A.e.d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final A.e.d.a.b f4798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B<A.c> f4799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final B<A.c> f4800c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Boolean f4801d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f4802e;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application.java */
    static final class b extends A.e.d.a.AbstractC0058a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private A.e.d.a.b f4803a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private B<A.c> f4804b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private B<A.c> f4805c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Boolean f4806d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Integer f4807e;

        @Override // K5.A.e.d.a.AbstractC0058a
        public A.e.d.a a() {
            String str = "";
            if (this.f4803a == null) {
                str = " execution";
            }
            if (this.f4807e == null) {
                str = str + " uiOrientation";
            }
            if (str.isEmpty()) {
                return new l(this.f4803a, this.f4804b, this.f4805c, this.f4806d, this.f4807e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // K5.A.e.d.a.AbstractC0058a
        public A.e.d.a.AbstractC0058a b(Boolean bool) {
            this.f4806d = bool;
            return this;
        }

        @Override // K5.A.e.d.a.AbstractC0058a
        public A.e.d.a.AbstractC0058a c(B<A.c> b10) {
            this.f4804b = b10;
            return this;
        }

        @Override // K5.A.e.d.a.AbstractC0058a
        public A.e.d.a.AbstractC0058a d(A.e.d.a.b bVar) {
            if (bVar == null) {
                throw new NullPointerException("Null execution");
            }
            this.f4803a = bVar;
            return this;
        }

        @Override // K5.A.e.d.a.AbstractC0058a
        public A.e.d.a.AbstractC0058a e(B<A.c> b10) {
            this.f4805c = b10;
            return this;
        }

        @Override // K5.A.e.d.a.AbstractC0058a
        public A.e.d.a.AbstractC0058a f(int i10) {
            this.f4807e = Integer.valueOf(i10);
            return this;
        }

        b() {
        }

        private b(A.e.d.a aVar) {
            this.f4803a = aVar.d();
            this.f4804b = aVar.c();
            this.f4805c = aVar.e();
            this.f4806d = aVar.b();
            this.f4807e = Integer.valueOf(aVar.f());
        }
    }

    @Override // K5.A.e.d.a
    public Boolean b() {
        return this.f4801d;
    }

    @Override // K5.A.e.d.a
    public B<A.c> c() {
        return this.f4799b;
    }

    @Override // K5.A.e.d.a
    public A.e.d.a.b d() {
        return this.f4798a;
    }

    @Override // K5.A.e.d.a
    public B<A.c> e() {
        return this.f4800c;
    }

    public boolean equals(Object obj) {
        B<A.c> b10;
        B<A.c> b11;
        Boolean bool;
        if (obj == this) {
            return true;
        }
        if (obj instanceof A.e.d.a) {
            A.e.d.a aVar = (A.e.d.a) obj;
            if (this.f4798a.equals(aVar.d()) && ((b10 = this.f4799b) != null ? b10.equals(aVar.c()) : aVar.c() == null) && ((b11 = this.f4800c) != null ? b11.equals(aVar.e()) : aVar.e() == null) && ((bool = this.f4801d) != null ? bool.equals(aVar.b()) : aVar.b() == null) && this.f4802e == aVar.f()) {
                return true;
            }
        }
        return false;
    }

    @Override // K5.A.e.d.a
    public int f() {
        return this.f4802e;
    }

    @Override // K5.A.e.d.a
    public A.e.d.a.AbstractC0058a g() {
        return new b(this);
    }

    public int hashCode() {
        int iHashCode = (this.f4798a.hashCode() ^ 1000003) * 1000003;
        B<A.c> b10 = this.f4799b;
        int iHashCode2 = (iHashCode ^ (b10 == null ? 0 : b10.hashCode())) * 1000003;
        B<A.c> b11 = this.f4800c;
        int iHashCode3 = (iHashCode2 ^ (b11 == null ? 0 : b11.hashCode())) * 1000003;
        Boolean bool = this.f4801d;
        return this.f4802e ^ ((iHashCode3 ^ (bool != null ? bool.hashCode() : 0)) * 1000003);
    }

    public String toString() {
        return "Application{execution=" + this.f4798a + ", customAttributes=" + this.f4799b + ", internalKeys=" + this.f4800c + ", background=" + this.f4801d + ", uiOrientation=" + this.f4802e + "}";
    }

    private l(A.e.d.a.b bVar, B<A.c> b10, B<A.c> b11, Boolean bool, int i10) {
        this.f4798a = bVar;
        this.f4799b = b10;
        this.f4800c = b11;
        this.f4801d = bool;
        this.f4802e = i10;
    }
}
