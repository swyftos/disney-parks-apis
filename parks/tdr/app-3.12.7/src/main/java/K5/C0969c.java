package K5;

/* JADX INFO: renamed from: K5.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_ApplicationExitInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C0969c extends A.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f4707c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f4708d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f4709e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f4710f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f4711g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f4712h;

    /* JADX INFO: renamed from: K5.c$b */
    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_ApplicationExitInfo.java */
    static final class b extends A.a.AbstractC0056a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f4713a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f4714b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f4715c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f4716d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Long f4717e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Long f4718f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Long f4719g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f4720h;

        b() {
        }

        @Override // K5.A.a.AbstractC0056a
        public A.a a() {
            String str = "";
            if (this.f4713a == null) {
                str = " pid";
            }
            if (this.f4714b == null) {
                str = str + " processName";
            }
            if (this.f4715c == null) {
                str = str + " reasonCode";
            }
            if (this.f4716d == null) {
                str = str + " importance";
            }
            if (this.f4717e == null) {
                str = str + " pss";
            }
            if (this.f4718f == null) {
                str = str + " rss";
            }
            if (this.f4719g == null) {
                str = str + " timestamp";
            }
            if (str.isEmpty()) {
                return new C0969c(this.f4713a.intValue(), this.f4714b, this.f4715c.intValue(), this.f4716d.intValue(), this.f4717e.longValue(), this.f4718f.longValue(), this.f4719g.longValue(), this.f4720h);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // K5.A.a.AbstractC0056a
        public A.a.AbstractC0056a b(int i10) {
            this.f4716d = Integer.valueOf(i10);
            return this;
        }

        @Override // K5.A.a.AbstractC0056a
        public A.a.AbstractC0056a c(int i10) {
            this.f4713a = Integer.valueOf(i10);
            return this;
        }

        @Override // K5.A.a.AbstractC0056a
        public A.a.AbstractC0056a d(String str) {
            if (str == null) {
                throw new NullPointerException("Null processName");
            }
            this.f4714b = str;
            return this;
        }

        @Override // K5.A.a.AbstractC0056a
        public A.a.AbstractC0056a e(long j10) {
            this.f4717e = Long.valueOf(j10);
            return this;
        }

        @Override // K5.A.a.AbstractC0056a
        public A.a.AbstractC0056a f(int i10) {
            this.f4715c = Integer.valueOf(i10);
            return this;
        }

        @Override // K5.A.a.AbstractC0056a
        public A.a.AbstractC0056a g(long j10) {
            this.f4718f = Long.valueOf(j10);
            return this;
        }

        @Override // K5.A.a.AbstractC0056a
        public A.a.AbstractC0056a h(long j10) {
            this.f4719g = Long.valueOf(j10);
            return this;
        }

        @Override // K5.A.a.AbstractC0056a
        public A.a.AbstractC0056a i(String str) {
            this.f4720h = str;
            return this;
        }
    }

    @Override // K5.A.a
    public int b() {
        return this.f4708d;
    }

    @Override // K5.A.a
    public int c() {
        return this.f4705a;
    }

    @Override // K5.A.a
    public String d() {
        return this.f4706b;
    }

    @Override // K5.A.a
    public long e() {
        return this.f4709e;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof A.a) {
            A.a aVar = (A.a) obj;
            if (this.f4705a == aVar.c() && this.f4706b.equals(aVar.d()) && this.f4707c == aVar.f() && this.f4708d == aVar.b() && this.f4709e == aVar.e() && this.f4710f == aVar.g() && this.f4711g == aVar.h() && ((str = this.f4712h) != null ? str.equals(aVar.i()) : aVar.i() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // K5.A.a
    public int f() {
        return this.f4707c;
    }

    @Override // K5.A.a
    public long g() {
        return this.f4710f;
    }

    @Override // K5.A.a
    public long h() {
        return this.f4711g;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f4705a ^ 1000003) * 1000003) ^ this.f4706b.hashCode()) * 1000003) ^ this.f4707c) * 1000003) ^ this.f4708d) * 1000003;
        long j10 = this.f4709e;
        int i10 = (iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f4710f;
        int i11 = (i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        long j12 = this.f4711g;
        int i12 = (i11 ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003;
        String str = this.f4712h;
        return (str == null ? 0 : str.hashCode()) ^ i12;
    }

    @Override // K5.A.a
    public String i() {
        return this.f4712h;
    }

    public String toString() {
        return "ApplicationExitInfo{pid=" + this.f4705a + ", processName=" + this.f4706b + ", reasonCode=" + this.f4707c + ", importance=" + this.f4708d + ", pss=" + this.f4709e + ", rss=" + this.f4710f + ", timestamp=" + this.f4711g + ", traceFile=" + this.f4712h + "}";
    }

    private C0969c(int i10, String str, int i11, int i12, long j10, long j11, long j12, String str2) {
        this.f4705a = i10;
        this.f4706b = str;
        this.f4707c = i11;
        this.f4708d = i12;
        this.f4709e = j10;
        this.f4710f = j11;
        this.f4711g = j12;
        this.f4712h = str2;
    }
}
