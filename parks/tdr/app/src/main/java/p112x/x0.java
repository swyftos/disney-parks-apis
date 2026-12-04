package p112x;

import p062m0.h;
import p098u.Z;

/* JADX INFO: compiled from: TimeoutRetryPolicy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class x0 implements Z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f21301d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Z f21302e;

    public x0(long j5, Z z4) {
        h.b(j5 >= 0, "Timeout must be non-negative.");
        this.f21301d = j5;
        this.f21302e = z4;
    }

    @Override // p098u.Z
    public long a() {
        return this.f21301d;
    }

    @Override // p098u.Z
    public Z.c e(Z.b bVar) {
        Z.c cVarE = this.f21302e.e(bVar);
        return (a() <= 0 || bVar.c() < a() - cVarE.b()) ? cVarE : Z.c.f19973d;
    }
}
