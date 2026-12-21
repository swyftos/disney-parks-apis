package p313y;

/* JADX INFO: compiled from: LongRational.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f60789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f60790b;

    k(long j10, long j11) {
        this.f60789a = j10;
        this.f60790b = j11;
    }

    long a() {
        return this.f60790b;
    }

    long b() {
        return this.f60789a;
    }

    public String toString() {
        return this.f60789a + "/" + this.f60790b;
    }

    k(double d10) {
        this((long) (d10 * 10000.0d), 10000L);
    }
}
