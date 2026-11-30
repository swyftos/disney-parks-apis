package j7;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class q0 implements n0 {
    private final long a;
    private final long b;

    public q0(long j) {
        this(j, 0L);
    }

    @Override // j7.n0
    public long getDurationUs() {
        return this.a;
    }

    @Override // j7.n0
    public n0.a getSeekPoints(long j) {
        return new n0.a(new o0(j, this.b));
    }

    @Override // j7.n0
    public boolean isSeekable() {
        return true;
    }

    public q0(long j, long j2) {
        this.a = j;
        this.b = j2;
    }
}
