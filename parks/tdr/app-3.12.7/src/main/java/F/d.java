package F;

import androidx.camera.core.n;
import p261u.H;
import p300x.C5670s;
import p300x.EnumC5664l;
import p300x.EnumC5666n;
import p300x.EnumC5668p;
import p300x.r;

/* JADX INFO: compiled from: ZslRingBuffer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class d extends a<n> {
    public d(int i10, b<n> bVar) {
        super(i10, bVar);
    }

    private boolean e(H h10) {
        r rVarA = C5670s.a(h10);
        return (rVarA.h() == EnumC5666n.LOCKED_FOCUSED || rVarA.h() == EnumC5666n.PASSIVE_FOCUSED) && rVarA.k() == EnumC5664l.CONVERGED && rVarA.i() == EnumC5668p.CONVERGED;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public void d(n nVar) {
        if (e(nVar.K0())) {
            super.b(nVar);
        } else {
            this.f1966d.a((T) nVar);
        }
    }
}
