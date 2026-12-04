package p4;

import java.util.Set;

/* JADX INFO: compiled from: AutoValue_SchedulerConfig_ConfigValue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class c extends f.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f19320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f19321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<f.c> f19322c;

    /* JADX INFO: compiled from: AutoValue_SchedulerConfig_ConfigValue.java */
    static final class b extends f.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f19323a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f19324b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Set<f.c> f19325c;

        b() {
        }

        @Override // p4.f.b.a
        public f.b a() {
            String str = "";
            if (this.f19323a == null) {
                str = " delta";
            }
            if (this.f19324b == null) {
                str = str + " maxAllowedDelay";
            }
            if (this.f19325c == null) {
                str = str + " flags";
            }
            if (str.isEmpty()) {
                return new c(this.f19323a.longValue(), this.f19324b.longValue(), this.f19325c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p4.f.b.a
        public f.b.a b(long j5) {
            this.f19323a = Long.valueOf(j5);
            return this;
        }

        @Override // p4.f.b.a
        public f.b.a c(Set<f.c> set) {
            if (set == null) {
                throw new NullPointerException("Null flags");
            }
            this.f19325c = set;
            return this;
        }

        @Override // p4.f.b.a
        public f.b.a d(long j5) {
            this.f19324b = Long.valueOf(j5);
            return this;
        }
    }

    @Override // p4.f.b
    long b() {
        return this.f19320a;
    }

    @Override // p4.f.b
    Set<f.c> c() {
        return this.f19322c;
    }

    @Override // p4.f.b
    long d() {
        return this.f19321b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f.b) {
            f.b bVar = (f.b) obj;
            if (this.f19320a == bVar.b() && this.f19321b == bVar.d() && this.f19322c.equals(bVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j5 = this.f19320a;
        int i5 = (((int) (j5 ^ (j5 >>> 32))) ^ 1000003) * 1000003;
        long j6 = this.f19321b;
        return this.f19322c.hashCode() ^ ((i5 ^ ((int) ((j6 >>> 32) ^ j6))) * 1000003);
    }

    public String toString() {
        return "ConfigValue{delta=" + this.f19320a + ", maxAllowedDelay=" + this.f19321b + ", flags=" + this.f19322c + "}";
    }

    private c(long j5, long j6, Set<f.c> set) {
        this.f19320a = j5;
        this.f19321b = j6;
        this.f19322c = set;
    }
}
