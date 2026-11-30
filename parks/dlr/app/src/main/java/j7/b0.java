package j7;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class b0 implements n0 {
    private final n0 a;

    public b0(n0 n0Var) {
        this.a = n0Var;
    }

    @Override // j7.n0
    public boolean b() {
        return this.a.b();
    }

    @Override // j7.n0
    public long getDurationUs() {
        return this.a.getDurationUs();
    }

    @Override // j7.n0
    public n0.a getSeekPoints(long j) {
        return this.a.getSeekPoints(j);
    }

    @Override // j7.n0
    public boolean isSeekable() {
        return this.a.isSeekable();
    }
}
