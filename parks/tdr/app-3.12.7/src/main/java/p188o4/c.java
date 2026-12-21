package p188o4;

import java.util.Set;

/* JADX INFO: compiled from: AutoValue_SchedulerConfig_ConfigValue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class c extends f.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f49259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f49260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<f.c> f49261c;

    /* JADX INFO: compiled from: AutoValue_SchedulerConfig_ConfigValue.java */
    static final class b extends f.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f49262a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f49263b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Set<f.c> f49264c;

        b() {
        }

        @Override // o4.f.b.a
        public f.b a() {
            String str = "";
            if (this.f49262a == null) {
                str = " delta";
            }
            if (this.f49263b == null) {
                str = str + " maxAllowedDelay";
            }
            if (this.f49264c == null) {
                str = str + " flags";
            }
            if (str.isEmpty()) {
                return new c(this.f49262a.longValue(), this.f49263b.longValue(), this.f49264c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // o4.f.b.a
        public f.b.a b(long j10) {
            this.f49262a = Long.valueOf(j10);
            return this;
        }

        @Override // o4.f.b.a
        public f.b.a c(Set<f.c> set) {
            if (set == null) {
                throw new NullPointerException("Null flags");
            }
            this.f49264c = set;
            return this;
        }

        @Override // o4.f.b.a
        public f.b.a d(long j10) {
            this.f49263b = Long.valueOf(j10);
            return this;
        }
    }

    @Override // o4.f.b
    long b() {
        return this.f49259a;
    }

    @Override // o4.f.b
    Set<f.c> c() {
        return this.f49261c;
    }

    @Override // o4.f.b
    long d() {
        return this.f49260b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f.b) {
            f.b bVar = (f.b) obj;
            if (this.f49259a == bVar.b() && this.f49260b == bVar.d() && this.f49261c.equals(bVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.f49259a;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
        long j11 = this.f49260b;
        return this.f49261c.hashCode() ^ ((i10 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003);
    }

    public String toString() {
        return "ConfigValue{delta=" + this.f49259a + ", maxAllowedDelay=" + this.f49260b + ", flags=" + this.f49261c + "}";
    }

    private c(long j10, long j11, Set<f.c> set) {
        this.f49259a = j10;
        this.f49260b = j11;
        this.f49261c = set;
    }
}
