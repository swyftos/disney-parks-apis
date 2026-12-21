package K5;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Device.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class j extends A.e.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f4772c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f4773d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f4774e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f4775f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f4776g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f4777h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f4778i;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Device.java */
    static final class b extends A.e.c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f4779a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f4780b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f4781c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f4782d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Long f4783e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Boolean f4784f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Integer f4785g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f4786h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private String f4787i;

        b() {
        }

        @Override // K5.A.e.c.a
        public A.e.c a() {
            String str = "";
            if (this.f4779a == null) {
                str = " arch";
            }
            if (this.f4780b == null) {
                str = str + " model";
            }
            if (this.f4781c == null) {
                str = str + " cores";
            }
            if (this.f4782d == null) {
                str = str + " ram";
            }
            if (this.f4783e == null) {
                str = str + " diskSpace";
            }
            if (this.f4784f == null) {
                str = str + " simulator";
            }
            if (this.f4785g == null) {
                str = str + " state";
            }
            if (this.f4786h == null) {
                str = str + " manufacturer";
            }
            if (this.f4787i == null) {
                str = str + " modelClass";
            }
            if (str.isEmpty()) {
                return new j(this.f4779a.intValue(), this.f4780b, this.f4781c.intValue(), this.f4782d.longValue(), this.f4783e.longValue(), this.f4784f.booleanValue(), this.f4785g.intValue(), this.f4786h, this.f4787i);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // K5.A.e.c.a
        public A.e.c.a b(int i10) {
            this.f4779a = Integer.valueOf(i10);
            return this;
        }

        @Override // K5.A.e.c.a
        public A.e.c.a c(int i10) {
            this.f4781c = Integer.valueOf(i10);
            return this;
        }

        @Override // K5.A.e.c.a
        public A.e.c.a d(long j10) {
            this.f4783e = Long.valueOf(j10);
            return this;
        }

        @Override // K5.A.e.c.a
        public A.e.c.a e(String str) {
            if (str == null) {
                throw new NullPointerException("Null manufacturer");
            }
            this.f4786h = str;
            return this;
        }

        @Override // K5.A.e.c.a
        public A.e.c.a f(String str) {
            if (str == null) {
                throw new NullPointerException("Null model");
            }
            this.f4780b = str;
            return this;
        }

        @Override // K5.A.e.c.a
        public A.e.c.a g(String str) {
            if (str == null) {
                throw new NullPointerException("Null modelClass");
            }
            this.f4787i = str;
            return this;
        }

        @Override // K5.A.e.c.a
        public A.e.c.a h(long j10) {
            this.f4782d = Long.valueOf(j10);
            return this;
        }

        @Override // K5.A.e.c.a
        public A.e.c.a i(boolean z10) {
            this.f4784f = Boolean.valueOf(z10);
            return this;
        }

        @Override // K5.A.e.c.a
        public A.e.c.a j(int i10) {
            this.f4785g = Integer.valueOf(i10);
            return this;
        }
    }

    @Override // K5.A.e.c
    public int b() {
        return this.f4770a;
    }

    @Override // K5.A.e.c
    public int c() {
        return this.f4772c;
    }

    @Override // K5.A.e.c
    public long d() {
        return this.f4774e;
    }

    @Override // K5.A.e.c
    public String e() {
        return this.f4777h;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof A.e.c) {
            A.e.c cVar = (A.e.c) obj;
            if (this.f4770a == cVar.b() && this.f4771b.equals(cVar.f()) && this.f4772c == cVar.c() && this.f4773d == cVar.h() && this.f4774e == cVar.d() && this.f4775f == cVar.j() && this.f4776g == cVar.i() && this.f4777h.equals(cVar.e()) && this.f4778i.equals(cVar.g())) {
                return true;
            }
        }
        return false;
    }

    @Override // K5.A.e.c
    public String f() {
        return this.f4771b;
    }

    @Override // K5.A.e.c
    public String g() {
        return this.f4778i;
    }

    @Override // K5.A.e.c
    public long h() {
        return this.f4773d;
    }

    public int hashCode() {
        int iHashCode = (((((this.f4770a ^ 1000003) * 1000003) ^ this.f4771b.hashCode()) * 1000003) ^ this.f4772c) * 1000003;
        long j10 = this.f4773d;
        int i10 = (iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f4774e;
        return this.f4778i.hashCode() ^ ((((((((i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ (this.f4775f ? 1231 : 1237)) * 1000003) ^ this.f4776g) * 1000003) ^ this.f4777h.hashCode()) * 1000003);
    }

    @Override // K5.A.e.c
    public int i() {
        return this.f4776g;
    }

    @Override // K5.A.e.c
    public boolean j() {
        return this.f4775f;
    }

    public String toString() {
        return "Device{arch=" + this.f4770a + ", model=" + this.f4771b + ", cores=" + this.f4772c + ", ram=" + this.f4773d + ", diskSpace=" + this.f4774e + ", simulator=" + this.f4775f + ", state=" + this.f4776g + ", manufacturer=" + this.f4777h + ", modelClass=" + this.f4778i + "}";
    }

    private j(int i10, String str, int i11, long j10, long j11, boolean z10, int i12, String str2, String str3) {
        this.f4770a = i10;
        this.f4771b = str;
        this.f4772c = i11;
        this.f4773d = j10;
        this.f4774e = j11;
        this.f4775f = z10;
        this.f4776g = i12;
        this.f4777h = str2;
        this.f4778i = str3;
    }
}
