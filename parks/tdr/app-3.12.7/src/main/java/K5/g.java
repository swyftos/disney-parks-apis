package K5;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class g extends A.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f4735c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Long f4736d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f4737e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final A.e.a f4738f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final A.e.f f4739g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final A.e.AbstractC0070e f4740h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final A.e.c f4741i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final B<A.e.d> f4742j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f4743k;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session.java */
    static final class b extends A.e.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f4744a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f4745b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Long f4746c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f4747d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Boolean f4748e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private A.e.a f4749f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private A.e.f f4750g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private A.e.AbstractC0070e f4751h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private A.e.c f4752i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private B<A.e.d> f4753j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private Integer f4754k;

        @Override // K5.A.e.b
        public A.e a() {
            String str = "";
            if (this.f4744a == null) {
                str = " generator";
            }
            if (this.f4745b == null) {
                str = str + " identifier";
            }
            if (this.f4746c == null) {
                str = str + " startedAt";
            }
            if (this.f4748e == null) {
                str = str + " crashed";
            }
            if (this.f4749f == null) {
                str = str + " app";
            }
            if (this.f4754k == null) {
                str = str + " generatorType";
            }
            if (str.isEmpty()) {
                return new g(this.f4744a, this.f4745b, this.f4746c.longValue(), this.f4747d, this.f4748e.booleanValue(), this.f4749f, this.f4750g, this.f4751h, this.f4752i, this.f4753j, this.f4754k.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // K5.A.e.b
        public A.e.b b(A.e.a aVar) {
            if (aVar == null) {
                throw new NullPointerException("Null app");
            }
            this.f4749f = aVar;
            return this;
        }

        @Override // K5.A.e.b
        public A.e.b c(boolean z10) {
            this.f4748e = Boolean.valueOf(z10);
            return this;
        }

        @Override // K5.A.e.b
        public A.e.b d(A.e.c cVar) {
            this.f4752i = cVar;
            return this;
        }

        @Override // K5.A.e.b
        public A.e.b e(Long l10) {
            this.f4747d = l10;
            return this;
        }

        @Override // K5.A.e.b
        public A.e.b f(B<A.e.d> b10) {
            this.f4753j = b10;
            return this;
        }

        @Override // K5.A.e.b
        public A.e.b g(String str) {
            if (str == null) {
                throw new NullPointerException("Null generator");
            }
            this.f4744a = str;
            return this;
        }

        @Override // K5.A.e.b
        public A.e.b h(int i10) {
            this.f4754k = Integer.valueOf(i10);
            return this;
        }

        @Override // K5.A.e.b
        public A.e.b i(String str) {
            if (str == null) {
                throw new NullPointerException("Null identifier");
            }
            this.f4745b = str;
            return this;
        }

        @Override // K5.A.e.b
        public A.e.b k(A.e.AbstractC0070e abstractC0070e) {
            this.f4751h = abstractC0070e;
            return this;
        }

        @Override // K5.A.e.b
        public A.e.b l(long j10) {
            this.f4746c = Long.valueOf(j10);
            return this;
        }

        @Override // K5.A.e.b
        public A.e.b m(A.e.f fVar) {
            this.f4750g = fVar;
            return this;
        }

        b() {
        }

        private b(A.e eVar) {
            this.f4744a = eVar.f();
            this.f4745b = eVar.h();
            this.f4746c = Long.valueOf(eVar.k());
            this.f4747d = eVar.d();
            this.f4748e = Boolean.valueOf(eVar.m());
            this.f4749f = eVar.b();
            this.f4750g = eVar.l();
            this.f4751h = eVar.j();
            this.f4752i = eVar.c();
            this.f4753j = eVar.e();
            this.f4754k = Integer.valueOf(eVar.g());
        }
    }

    @Override // K5.A.e
    public A.e.a b() {
        return this.f4738f;
    }

    @Override // K5.A.e
    public A.e.c c() {
        return this.f4741i;
    }

    @Override // K5.A.e
    public Long d() {
        return this.f4736d;
    }

    @Override // K5.A.e
    public B<A.e.d> e() {
        return this.f4742j;
    }

    public boolean equals(Object obj) {
        Long l10;
        A.e.f fVar;
        A.e.AbstractC0070e abstractC0070e;
        A.e.c cVar;
        B<A.e.d> b10;
        if (obj == this) {
            return true;
        }
        if (obj instanceof A.e) {
            A.e eVar = (A.e) obj;
            if (this.f4733a.equals(eVar.f()) && this.f4734b.equals(eVar.h()) && this.f4735c == eVar.k() && ((l10 = this.f4736d) != null ? l10.equals(eVar.d()) : eVar.d() == null) && this.f4737e == eVar.m() && this.f4738f.equals(eVar.b()) && ((fVar = this.f4739g) != null ? fVar.equals(eVar.l()) : eVar.l() == null) && ((abstractC0070e = this.f4740h) != null ? abstractC0070e.equals(eVar.j()) : eVar.j() == null) && ((cVar = this.f4741i) != null ? cVar.equals(eVar.c()) : eVar.c() == null) && ((b10 = this.f4742j) != null ? b10.equals(eVar.e()) : eVar.e() == null) && this.f4743k == eVar.g()) {
                return true;
            }
        }
        return false;
    }

    @Override // K5.A.e
    public String f() {
        return this.f4733a;
    }

    @Override // K5.A.e
    public int g() {
        return this.f4743k;
    }

    @Override // K5.A.e
    public String h() {
        return this.f4734b;
    }

    public int hashCode() {
        int iHashCode = (((this.f4733a.hashCode() ^ 1000003) * 1000003) ^ this.f4734b.hashCode()) * 1000003;
        long j10 = this.f4735c;
        int i10 = (iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        Long l10 = this.f4736d;
        int iHashCode2 = (((((i10 ^ (l10 == null ? 0 : l10.hashCode())) * 1000003) ^ (this.f4737e ? 1231 : 1237)) * 1000003) ^ this.f4738f.hashCode()) * 1000003;
        A.e.f fVar = this.f4739g;
        int iHashCode3 = (iHashCode2 ^ (fVar == null ? 0 : fVar.hashCode())) * 1000003;
        A.e.AbstractC0070e abstractC0070e = this.f4740h;
        int iHashCode4 = (iHashCode3 ^ (abstractC0070e == null ? 0 : abstractC0070e.hashCode())) * 1000003;
        A.e.c cVar = this.f4741i;
        int iHashCode5 = (iHashCode4 ^ (cVar == null ? 0 : cVar.hashCode())) * 1000003;
        B<A.e.d> b10 = this.f4742j;
        return this.f4743k ^ ((iHashCode5 ^ (b10 != null ? b10.hashCode() : 0)) * 1000003);
    }

    @Override // K5.A.e
    public A.e.AbstractC0070e j() {
        return this.f4740h;
    }

    @Override // K5.A.e
    public long k() {
        return this.f4735c;
    }

    @Override // K5.A.e
    public A.e.f l() {
        return this.f4739g;
    }

    @Override // K5.A.e
    public boolean m() {
        return this.f4737e;
    }

    @Override // K5.A.e
    public A.e.b n() {
        return new b(this);
    }

    public String toString() {
        return "Session{generator=" + this.f4733a + ", identifier=" + this.f4734b + ", startedAt=" + this.f4735c + ", endedAt=" + this.f4736d + ", crashed=" + this.f4737e + ", app=" + this.f4738f + ", user=" + this.f4739g + ", os=" + this.f4740h + ", device=" + this.f4741i + ", events=" + this.f4742j + ", generatorType=" + this.f4743k + "}";
    }

    private g(String str, String str2, long j10, Long l10, boolean z10, A.e.a aVar, A.e.f fVar, A.e.AbstractC0070e abstractC0070e, A.e.c cVar, B<A.e.d> b10, int i10) {
        this.f4733a = str;
        this.f4734b = str2;
        this.f4735c = j10;
        this.f4736d = l10;
        this.f4737e = z10;
        this.f4738f = aVar;
        this.f4739g = fVar;
        this.f4740h = abstractC0070e;
        this.f4741i = cVar;
        this.f4742j = b10;
        this.f4743k = i10;
    }
}
