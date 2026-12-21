package K1;

import M0.G;
import p042d1.J;
import p042d1.K;

/* JADX INFO: compiled from: WavSeekMap.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class e implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f4455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f4457c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f4458d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f4459e;

    public e(c cVar, int i10, long j10, long j11) {
        this.f4455a = cVar;
        this.f4456b = i10;
        this.f4457c = j10;
        long j12 = (j11 - j10) / ((long) cVar.f4450e);
        this.f4458d = j12;
        this.f4459e = a(j12);
    }

    private long a(long j10) {
        return G.U0(j10 * ((long) this.f4456b), 1000000L, this.f4455a.f4448c);
    }

    @Override // p042d1.J
    public J.a d(long j10) {
        long jP = G.p((((long) this.f4455a.f4448c) * j10) / (((long) this.f4456b) * 1000000), 0L, this.f4458d - 1);
        long j11 = this.f4457c + (((long) this.f4455a.f4450e) * jP);
        long jA = a(jP);
        K k10 = new K(jA, j11);
        if (jA >= j10 || jP == this.f4458d - 1) {
            return new J.a(k10);
        }
        long j12 = jP + 1;
        return new J.a(k10, new K(a(j12), this.f4457c + (((long) this.f4455a.f4450e) * j12)));
    }

    @Override // p042d1.J
    public boolean g() {
        return true;
    }

    @Override // p042d1.J
    public long m() {
        return this.f4459e;
    }
}
