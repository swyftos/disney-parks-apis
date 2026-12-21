package A1;

import M0.C1466a;
import java.util.List;

/* JADX INFO: compiled from: SubtitleOutputBuffer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class p extends P0.e implements k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private k f78e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f79f;

    @Override // A1.k
    public int a(long j10) {
        return ((k) C1466a.e(this.f78e)).a(j10 - this.f79f);
    }

    @Override // A1.k
    public List<L0.a> b(long j10) {
        return ((k) C1466a.e(this.f78e)).b(j10 - this.f79f);
    }

    @Override // A1.k
    public long g(int i10) {
        return ((k) C1466a.e(this.f78e)).g(i10) + this.f79f;
    }

    @Override // A1.k
    public int i() {
        return ((k) C1466a.e(this.f78e)).i();
    }

    @Override // P0.e, P0.a
    public void k() {
        super.k();
        this.f78e = null;
    }

    public void t(long j10, k kVar, long j11) {
        this.f9681b = j10;
        this.f78e = kVar;
        if (j11 != Long.MAX_VALUE) {
            j10 = j11;
        }
        this.f79f = j10;
    }
}
