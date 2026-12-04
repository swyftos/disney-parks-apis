package p117y;

/* JADX INFO: compiled from: LongRational.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f21459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f21460b;

    k(long j5, long j6) {
        this.f21459a = j5;
        this.f21460b = j6;
    }

    long a() {
        return this.f21460b;
    }

    long b() {
        return this.f21459a;
    }

    public String toString() {
        return this.f21459a + "/" + this.f21460b;
    }

    k(double d5) {
        this((long) (d5 * 10000.0d), 10000L);
    }
}
