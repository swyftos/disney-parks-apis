package p300x;

import p146l0.h;
import p261u.Z;

/* JADX INFO: compiled from: TimeoutRetryPolicy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class x0 implements Z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f60096d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Z f60097e;

    public x0(long j10, Z z10) {
        h.b(j10 >= 0, "Timeout must be non-negative.");
        this.f60096d = j10;
        this.f60097e = z10;
    }

    @Override // p261u.Z
    public long a() {
        return this.f60096d;
    }

    @Override // p261u.Z
    public Z.c e(Z.b bVar) {
        Z.c cVarE = this.f60097e.e(bVar);
        return (a() <= 0 || bVar.c() < a() - cVarE.b()) ? cVarE : Z.c.f54654d;
    }
}
