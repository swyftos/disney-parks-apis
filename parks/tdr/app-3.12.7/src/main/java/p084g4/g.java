package p084g4;

import java.util.List;

/* JADX INFO: compiled from: AutoValue_LogRequest.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class g extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f33543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f33544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k f33545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f33546d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f33547e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<l> f33548f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p f33549g;

    /* JADX INFO: compiled from: AutoValue_LogRequest.java */
    static final class b extends m.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f33550a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f33551b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private k f33552c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f33553d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f33554e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List<l> f33555f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private p f33556g;

        b() {
        }

        @Override // g4.m.a
        public m a() {
            String str = "";
            if (this.f33550a == null) {
                str = " requestTimeMs";
            }
            if (this.f33551b == null) {
                str = str + " requestUptimeMs";
            }
            if (str.isEmpty()) {
                return new g(this.f33550a.longValue(), this.f33551b.longValue(), this.f33552c, this.f33553d, this.f33554e, this.f33555f, this.f33556g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // g4.m.a
        public m.a b(k kVar) {
            this.f33552c = kVar;
            return this;
        }

        @Override // g4.m.a
        public m.a c(List<l> list) {
            this.f33555f = list;
            return this;
        }

        @Override // g4.m.a
        m.a d(Integer num) {
            this.f33553d = num;
            return this;
        }

        @Override // g4.m.a
        m.a e(String str) {
            this.f33554e = str;
            return this;
        }

        @Override // g4.m.a
        public m.a f(p pVar) {
            this.f33556g = pVar;
            return this;
        }

        @Override // g4.m.a
        public m.a g(long j10) {
            this.f33550a = Long.valueOf(j10);
            return this;
        }

        @Override // g4.m.a
        public m.a h(long j10) {
            this.f33551b = Long.valueOf(j10);
            return this;
        }
    }

    @Override // p084g4.m
    public k b() {
        return this.f33545c;
    }

    @Override // p084g4.m
    public List<l> c() {
        return this.f33548f;
    }

    @Override // p084g4.m
    public Integer d() {
        return this.f33546d;
    }

    @Override // p084g4.m
    public String e() {
        return this.f33547e;
    }

    public boolean equals(Object obj) {
        k kVar;
        Integer num;
        String str;
        List<l> list;
        p pVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (this.f33543a == mVar.g() && this.f33544b == mVar.h() && ((kVar = this.f33545c) != null ? kVar.equals(mVar.b()) : mVar.b() == null) && ((num = this.f33546d) != null ? num.equals(mVar.d()) : mVar.d() == null) && ((str = this.f33547e) != null ? str.equals(mVar.e()) : mVar.e() == null) && ((list = this.f33548f) != null ? list.equals(mVar.c()) : mVar.c() == null) && ((pVar = this.f33549g) != null ? pVar.equals(mVar.f()) : mVar.f() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // p084g4.m
    public p f() {
        return this.f33549g;
    }

    @Override // p084g4.m
    public long g() {
        return this.f33543a;
    }

    @Override // p084g4.m
    public long h() {
        return this.f33544b;
    }

    public int hashCode() {
        long j10 = this.f33543a;
        long j11 = this.f33544b;
        int i10 = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003;
        k kVar = this.f33545c;
        int iHashCode = (i10 ^ (kVar == null ? 0 : kVar.hashCode())) * 1000003;
        Integer num = this.f33546d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f33547e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List<l> list = this.f33548f;
        int iHashCode4 = (iHashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        p pVar = this.f33549g;
        return iHashCode4 ^ (pVar != null ? pVar.hashCode() : 0);
    }

    public String toString() {
        return "LogRequest{requestTimeMs=" + this.f33543a + ", requestUptimeMs=" + this.f33544b + ", clientInfo=" + this.f33545c + ", logSource=" + this.f33546d + ", logSourceName=" + this.f33547e + ", logEvents=" + this.f33548f + ", qosTier=" + this.f33549g + "}";
    }

    private g(long j10, long j11, k kVar, Integer num, String str, List<l> list, p pVar) {
        this.f33543a = j10;
        this.f33544b = j11;
        this.f33545c = kVar;
        this.f33546d = num;
        this.f33547e = str;
        this.f33548f = list;
        this.f33549g = pVar;
    }
}
