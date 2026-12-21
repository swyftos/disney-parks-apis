package p097h4;

import java.util.Map;

/* JADX INFO: compiled from: AutoValue_EventInternal.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class b extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f33919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f33920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f33921c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f33922d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f33923e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<String, String> f33924f;

    /* JADX INFO: renamed from: h4.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoValue_EventInternal.java */
    static final class C0338b extends i.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f33925a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f33926b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private h f33927c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f33928d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Long f33929e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Map<String, String> f33930f;

        C0338b() {
        }

        @Override // h4.i.a
        public i d() {
            String str = "";
            if (this.f33925a == null) {
                str = " transportName";
            }
            if (this.f33927c == null) {
                str = str + " encodedPayload";
            }
            if (this.f33928d == null) {
                str = str + " eventMillis";
            }
            if (this.f33929e == null) {
                str = str + " uptimeMillis";
            }
            if (this.f33930f == null) {
                str = str + " autoMetadata";
            }
            if (str.isEmpty()) {
                return new b(this.f33925a, this.f33926b, this.f33927c, this.f33928d.longValue(), this.f33929e.longValue(), this.f33930f);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // h4.i.a
        protected Map<String, String> e() {
            Map<String, String> map = this.f33930f;
            if (map != null) {
                return map;
            }
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }

        @Override // h4.i.a
        protected i.a f(Map<String, String> map) {
            if (map == null) {
                throw new NullPointerException("Null autoMetadata");
            }
            this.f33930f = map;
            return this;
        }

        @Override // h4.i.a
        public i.a g(Integer num) {
            this.f33926b = num;
            return this;
        }

        @Override // h4.i.a
        public i.a h(h hVar) {
            if (hVar == null) {
                throw new NullPointerException("Null encodedPayload");
            }
            this.f33927c = hVar;
            return this;
        }

        @Override // h4.i.a
        public i.a i(long j10) {
            this.f33928d = Long.valueOf(j10);
            return this;
        }

        @Override // h4.i.a
        public i.a j(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f33925a = str;
            return this;
        }

        @Override // h4.i.a
        public i.a k(long j10) {
            this.f33929e = Long.valueOf(j10);
            return this;
        }
    }

    @Override // p097h4.i
    protected Map<String, String> c() {
        return this.f33924f;
    }

    @Override // p097h4.i
    public Integer d() {
        return this.f33920b;
    }

    @Override // p097h4.i
    public h e() {
        return this.f33921c;
    }

    public boolean equals(Object obj) {
        Integer num;
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (this.f33919a.equals(iVar.j()) && ((num = this.f33920b) != null ? num.equals(iVar.d()) : iVar.d() == null) && this.f33921c.equals(iVar.e()) && this.f33922d == iVar.f() && this.f33923e == iVar.k() && this.f33924f.equals(iVar.c())) {
                return true;
            }
        }
        return false;
    }

    @Override // p097h4.i
    public long f() {
        return this.f33922d;
    }

    public int hashCode() {
        int iHashCode = (this.f33919a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f33920b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f33921c.hashCode()) * 1000003;
        long j10 = this.f33922d;
        int i10 = (iHashCode2 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f33923e;
        return this.f33924f.hashCode() ^ ((i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003);
    }

    @Override // p097h4.i
    public String j() {
        return this.f33919a;
    }

    @Override // p097h4.i
    public long k() {
        return this.f33923e;
    }

    public String toString() {
        return "EventInternal{transportName=" + this.f33919a + ", code=" + this.f33920b + ", encodedPayload=" + this.f33921c + ", eventMillis=" + this.f33922d + ", uptimeMillis=" + this.f33923e + ", autoMetadata=" + this.f33924f + "}";
    }

    private b(String str, Integer num, h hVar, long j10, long j11, Map<String, String> map) {
        this.f33919a = str;
        this.f33920b = num;
        this.f33921c = hVar;
        this.f33922d = j10;
        this.f33923e = j11;
        this.f33924f = map;
    }
}
