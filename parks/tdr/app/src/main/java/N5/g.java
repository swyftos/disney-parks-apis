package N5;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class g extends A.e {
    private final String a;
    private final String b;
    private final long c;
    private final Long d;
    private final boolean e;
    private final A.e.a f;
    private final A.e.f g;
    private final A.e.AbstractC0026e h;
    private final A.e.c i;
    private final B<A.e.d> j;
    private final int k;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session.java */
    static final class b extends A.e.b {
        private String a;
        private String b;
        private Long c;
        private Long d;
        private Boolean e;
        private A.e.a f;
        private A.e.f g;
        private A.e.AbstractC0026e h;
        private A.e.c i;
        private B<A.e.d> j;
        private Integer k;

        @Override // N5.A.e.b
        public A.e a() {
            String str = "";
            if (this.a == null) {
                str = " generator";
            }
            if (this.b == null) {
                str = str + " identifier";
            }
            if (this.c == null) {
                str = str + " startedAt";
            }
            if (this.e == null) {
                str = str + " crashed";
            }
            if (this.f == null) {
                str = str + " app";
            }
            if (this.k == null) {
                str = str + " generatorType";
            }
            if (str.isEmpty()) {
                return new g(this.a, this.b, this.c.longValue(), this.d, this.e.booleanValue(), this.f, this.g, this.h, this.i, this.j, this.k.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // N5.A.e.b
        public A.e.b b(A.e.a aVar) {
            if (aVar == null) {
                throw new NullPointerException("Null app");
            }
            this.f = aVar;
            return this;
        }

        @Override // N5.A.e.b
        public A.e.b c(boolean z) {
            this.e = Boolean.valueOf(z);
            return this;
        }

        @Override // N5.A.e.b
        public A.e.b d(A.e.c cVar) {
            this.i = cVar;
            return this;
        }

        @Override // N5.A.e.b
        public A.e.b e(Long l) {
            this.d = l;
            return this;
        }

        @Override // N5.A.e.b
        public A.e.b f(B<A.e.d> b) {
            this.j = b;
            return this;
        }

        @Override // N5.A.e.b
        public A.e.b g(String str) {
            if (str == null) {
                throw new NullPointerException("Null generator");
            }
            this.a = str;
            return this;
        }

        @Override // N5.A.e.b
        public A.e.b h(int i) {
            this.k = Integer.valueOf(i);
            return this;
        }

        @Override // N5.A.e.b
        public A.e.b i(String str) {
            if (str == null) {
                throw new NullPointerException("Null identifier");
            }
            this.b = str;
            return this;
        }

        @Override // N5.A.e.b
        public A.e.b k(A.e.AbstractC0026e abstractC0026e) {
            this.h = abstractC0026e;
            return this;
        }

        @Override // N5.A.e.b
        public A.e.b l(long j) {
            this.c = Long.valueOf(j);
            return this;
        }

        @Override // N5.A.e.b
        public A.e.b m(A.e.f fVar) {
            this.g = fVar;
            return this;
        }

        b() {
        }

        private b(A.e eVar) {
            this.a = eVar.f();
            this.b = eVar.h();
            this.c = Long.valueOf(eVar.k());
            this.d = eVar.d();
            this.e = Boolean.valueOf(eVar.m());
            this.f = eVar.b();
            this.g = eVar.l();
            this.h = eVar.j();
            this.i = eVar.c();
            this.j = eVar.e();
            this.k = Integer.valueOf(eVar.g());
        }
    }

    @Override // N5.A.e
    public A.e.a b() {
        return this.f;
    }

    @Override // N5.A.e
    public A.e.c c() {
        return this.i;
    }

    @Override // N5.A.e
    public Long d() {
        return this.d;
    }

    @Override // N5.A.e
    public B<A.e.d> e() {
        return this.j;
    }

    public boolean equals(Object obj) {
        Long l;
        A.e.f fVar;
        A.e.AbstractC0026e abstractC0026e;
        A.e.c cVar;
        B<A.e.d> b2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof A.e) {
            A.e eVar = (A.e) obj;
            if (this.a.equals(eVar.f()) && this.b.equals(eVar.h()) && this.c == eVar.k() && ((l = this.d) != null ? l.equals(eVar.d()) : eVar.d() == null) && this.e == eVar.m() && this.f.equals(eVar.b()) && ((fVar = this.g) != null ? fVar.equals(eVar.l()) : eVar.l() == null) && ((abstractC0026e = this.h) != null ? abstractC0026e.equals(eVar.j()) : eVar.j() == null) && ((cVar = this.i) != null ? cVar.equals(eVar.c()) : eVar.c() == null) && ((b2 = this.j) != null ? b2.equals(eVar.e()) : eVar.e() == null) && this.k == eVar.g()) {
                return true;
            }
        }
        return false;
    }

    @Override // N5.A.e
    public String f() {
        return this.a;
    }

    @Override // N5.A.e
    public int g() {
        return this.k;
    }

    @Override // N5.A.e
    public String h() {
        return this.b;
    }

    public int hashCode() {
        int iHashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        long j = this.c;
        int i = (iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        Long l = this.d;
        int iHashCode2 = (((((i ^ (l == null ? 0 : l.hashCode())) * 1000003) ^ (this.e ? 1231 : 1237)) * 1000003) ^ this.f.hashCode()) * 1000003;
        A.e.f fVar = this.g;
        int iHashCode3 = (iHashCode2 ^ (fVar == null ? 0 : fVar.hashCode())) * 1000003;
        A.e.AbstractC0026e abstractC0026e = this.h;
        int iHashCode4 = (iHashCode3 ^ (abstractC0026e == null ? 0 : abstractC0026e.hashCode())) * 1000003;
        A.e.c cVar = this.i;
        int iHashCode5 = (iHashCode4 ^ (cVar == null ? 0 : cVar.hashCode())) * 1000003;
        B<A.e.d> b2 = this.j;
        return this.k ^ ((iHashCode5 ^ (b2 != null ? b2.hashCode() : 0)) * 1000003);
    }

    @Override // N5.A.e
    public A.e.AbstractC0026e j() {
        return this.h;
    }

    @Override // N5.A.e
    public long k() {
        return this.c;
    }

    @Override // N5.A.e
    public A.e.f l() {
        return this.g;
    }

    @Override // N5.A.e
    public boolean m() {
        return this.e;
    }

    @Override // N5.A.e
    public A.e.b n() {
        return new b(this);
    }

    public String toString() {
        return "Session{generator=" + this.a + ", identifier=" + this.b + ", startedAt=" + this.c + ", endedAt=" + this.d + ", crashed=" + this.e + ", app=" + this.f + ", user=" + this.g + ", os=" + this.h + ", device=" + this.i + ", events=" + this.j + ", generatorType=" + this.k + "}";
    }

    private g(String str, String str2, long j, Long l, boolean z, A.e.a aVar, A.e.f fVar, A.e.AbstractC0026e abstractC0026e, A.e.c cVar, B<A.e.d> b2, int i) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = l;
        this.e = z;
        this.f = aVar;
        this.g = fVar;
        this.h = abstractC0026e;
        this.i = cVar;
        this.j = b2;
        this.k = i;
    }
}
