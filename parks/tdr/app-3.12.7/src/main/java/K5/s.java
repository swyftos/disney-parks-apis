package K5;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Device.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class s extends A.e.d.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Double f4858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f4860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f4861d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f4862e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f4863f;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Device.java */
    static final class b extends A.e.d.c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Double f4864a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f4865b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Boolean f4866c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f4867d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Long f4868e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Long f4869f;

        b() {
        }

        @Override // K5.A.e.d.c.a
        public A.e.d.c a() {
            String str = "";
            if (this.f4865b == null) {
                str = " batteryVelocity";
            }
            if (this.f4866c == null) {
                str = str + " proximityOn";
            }
            if (this.f4867d == null) {
                str = str + " orientation";
            }
            if (this.f4868e == null) {
                str = str + " ramUsed";
            }
            if (this.f4869f == null) {
                str = str + " diskUsed";
            }
            if (str.isEmpty()) {
                return new s(this.f4864a, this.f4865b.intValue(), this.f4866c.booleanValue(), this.f4867d.intValue(), this.f4868e.longValue(), this.f4869f.longValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // K5.A.e.d.c.a
        public A.e.d.c.a b(Double d10) {
            this.f4864a = d10;
            return this;
        }

        @Override // K5.A.e.d.c.a
        public A.e.d.c.a c(int i10) {
            this.f4865b = Integer.valueOf(i10);
            return this;
        }

        @Override // K5.A.e.d.c.a
        public A.e.d.c.a d(long j10) {
            this.f4869f = Long.valueOf(j10);
            return this;
        }

        @Override // K5.A.e.d.c.a
        public A.e.d.c.a e(int i10) {
            this.f4867d = Integer.valueOf(i10);
            return this;
        }

        @Override // K5.A.e.d.c.a
        public A.e.d.c.a f(boolean z10) {
            this.f4866c = Boolean.valueOf(z10);
            return this;
        }

        @Override // K5.A.e.d.c.a
        public A.e.d.c.a g(long j10) {
            this.f4868e = Long.valueOf(j10);
            return this;
        }
    }

    @Override // K5.A.e.d.c
    public Double b() {
        return this.f4858a;
    }

    @Override // K5.A.e.d.c
    public int c() {
        return this.f4859b;
    }

    @Override // K5.A.e.d.c
    public long d() {
        return this.f4863f;
    }

    @Override // K5.A.e.d.c
    public int e() {
        return this.f4861d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof A.e.d.c) {
            A.e.d.c cVar = (A.e.d.c) obj;
            Double d10 = this.f4858a;
            if (d10 != null ? d10.equals(cVar.b()) : cVar.b() == null) {
                if (this.f4859b == cVar.c() && this.f4860c == cVar.g() && this.f4861d == cVar.e() && this.f4862e == cVar.f() && this.f4863f == cVar.d()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // K5.A.e.d.c
    public long f() {
        return this.f4862e;
    }

    @Override // K5.A.e.d.c
    public boolean g() {
        return this.f4860c;
    }

    public int hashCode() {
        Double d10 = this.f4858a;
        int iHashCode = ((((((((d10 == null ? 0 : d10.hashCode()) ^ 1000003) * 1000003) ^ this.f4859b) * 1000003) ^ (this.f4860c ? 1231 : 1237)) * 1000003) ^ this.f4861d) * 1000003;
        long j10 = this.f4862e;
        long j11 = this.f4863f;
        return ((int) (j11 ^ (j11 >>> 32))) ^ ((iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003);
    }

    public String toString() {
        return "Device{batteryLevel=" + this.f4858a + ", batteryVelocity=" + this.f4859b + ", proximityOn=" + this.f4860c + ", orientation=" + this.f4861d + ", ramUsed=" + this.f4862e + ", diskUsed=" + this.f4863f + "}";
    }

    private s(Double d10, int i10, boolean z10, int i11, long j10, long j11) {
        this.f4858a = d10;
        this.f4859b = i10;
        this.f4860c = z10;
        this.f4861d = i11;
        this.f4862e = j10;
        this.f4863f = j11;
    }
}
