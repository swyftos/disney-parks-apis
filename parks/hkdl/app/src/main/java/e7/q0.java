package e7;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class q0 implements n0 {
    private final long a;
    private final long b;

    public q0(long j) {
        this(j, 0L);
    }

    @Override // e7.n0
    public n0.a c(long j) {
        return new n0.a(new o0(j, this.b));
    }

    @Override // e7.n0
    public boolean d() {
        return true;
    }

    @Override // e7.n0
    public long i() {
        return this.a;
    }

    public q0(long j, long j2) {
        this.a = j;
        this.b = j2;
    }
}
