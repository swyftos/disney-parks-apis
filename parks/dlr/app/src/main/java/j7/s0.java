package j7;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class s0 extends a0 {
    private final long b;

    public s0(r rVar, long j) {
        super(rVar);
        com.google.common.base.s.d(rVar.getPosition() >= j);
        this.b = j;
    }

    @Override // j7.a0, j7.r
    public long getLength() {
        return super.getLength() - this.b;
    }

    @Override // j7.a0, j7.r
    public long getPeekPosition() {
        return super.getPeekPosition() - this.b;
    }

    @Override // j7.a0, j7.r
    public long getPosition() {
        return super.getPosition() - this.b;
    }
}
