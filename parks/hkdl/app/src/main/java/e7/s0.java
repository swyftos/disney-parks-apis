package e7;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class s0 extends a0 {
    private final long b;

    public s0(r rVar, long j) {
        super(rVar);
        com.google.common.base.p.d(rVar.getPosition() >= j);
        this.b = j;
    }

    @Override // e7.a0, e7.r
    public long getLength() {
        return super.getLength() - this.b;
    }

    @Override // e7.a0, e7.r
    public long getPosition() {
        return super.getPosition() - this.b;
    }

    @Override // e7.a0, e7.r
    public long l() {
        return super.l() - this.b;
    }
}
