package p084g4;

import java.util.Arrays;

/* JADX INFO: compiled from: AutoValue_LogEvent.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class f extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f33529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f33530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f33531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f33532d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f33533e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f33534f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final o f33535g;

    /* JADX INFO: compiled from: AutoValue_LogEvent.java */
    static final class b extends l.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f33536a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f33537b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Long f33538c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f33539d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f33540e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Long f33541f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private o f33542g;

        b() {
        }

        @Override // g4.l.a
        public l a() {
            String str = "";
            if (this.f33536a == null) {
                str = " eventTimeMs";
            }
            if (this.f33538c == null) {
                str = str + " eventUptimeMs";
            }
            if (this.f33541f == null) {
                str = str + " timezoneOffsetSeconds";
            }
            if (str.isEmpty()) {
                return new f(this.f33536a.longValue(), this.f33537b, this.f33538c.longValue(), this.f33539d, this.f33540e, this.f33541f.longValue(), this.f33542g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // g4.l.a
        public l.a b(Integer num) {
            this.f33537b = num;
            return this;
        }

        @Override // g4.l.a
        public l.a c(long j10) {
            this.f33536a = Long.valueOf(j10);
            return this;
        }

        @Override // g4.l.a
        public l.a d(long j10) {
            this.f33538c = Long.valueOf(j10);
            return this;
        }

        @Override // g4.l.a
        public l.a e(o oVar) {
            this.f33542g = oVar;
            return this;
        }

        @Override // g4.l.a
        l.a f(byte[] bArr) {
            this.f33539d = bArr;
            return this;
        }

        @Override // g4.l.a
        l.a g(String str) {
            this.f33540e = str;
            return this;
        }

        @Override // g4.l.a
        public l.a h(long j10) {
            this.f33541f = Long.valueOf(j10);
            return this;
        }
    }

    @Override // p084g4.l
    public Integer b() {
        return this.f33530b;
    }

    @Override // p084g4.l
    public long c() {
        return this.f33529a;
    }

    @Override // p084g4.l
    public long d() {
        return this.f33531c;
    }

    @Override // p084g4.l
    public o e() {
        return this.f33535g;
    }

    public boolean equals(Object obj) {
        Integer num;
        String str;
        o oVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (this.f33529a == lVar.c() && ((num = this.f33530b) != null ? num.equals(lVar.b()) : lVar.b() == null) && this.f33531c == lVar.d()) {
                if (Arrays.equals(this.f33532d, lVar instanceof f ? ((f) lVar).f33532d : lVar.f()) && ((str = this.f33533e) != null ? str.equals(lVar.g()) : lVar.g() == null) && this.f33534f == lVar.h() && ((oVar = this.f33535g) != null ? oVar.equals(lVar.e()) : lVar.e() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p084g4.l
    public byte[] f() {
        return this.f33532d;
    }

    @Override // p084g4.l
    public String g() {
        return this.f33533e;
    }

    @Override // p084g4.l
    public long h() {
        return this.f33534f;
    }

    public int hashCode() {
        long j10 = this.f33529a;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f33530b;
        int iHashCode = num == null ? 0 : num.hashCode();
        long j11 = this.f33531c;
        int iHashCode2 = (((((i10 ^ iHashCode) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f33532d)) * 1000003;
        String str = this.f33533e;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        long j12 = this.f33534f;
        int i11 = (((iHashCode2 ^ iHashCode3) * 1000003) ^ ((int) ((j12 >>> 32) ^ j12))) * 1000003;
        o oVar = this.f33535g;
        return i11 ^ (oVar != null ? oVar.hashCode() : 0);
    }

    public String toString() {
        return "LogEvent{eventTimeMs=" + this.f33529a + ", eventCode=" + this.f33530b + ", eventUptimeMs=" + this.f33531c + ", sourceExtension=" + Arrays.toString(this.f33532d) + ", sourceExtensionJsonProto3=" + this.f33533e + ", timezoneOffsetSeconds=" + this.f33534f + ", networkConnectionInfo=" + this.f33535g + "}";
    }

    private f(long j10, Integer num, long j11, byte[] bArr, String str, long j12, o oVar) {
        this.f33529a = j10;
        this.f33530b = num;
        this.f33531c = j11;
        this.f33532d = bArr;
        this.f33533e = str;
        this.f33534f = j12;
        this.f33535g = oVar;
    }
}
