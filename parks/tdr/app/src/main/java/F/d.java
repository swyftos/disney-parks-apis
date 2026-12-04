package F;

import androidx.camera.core.n;
import p098u.H;
import p112x.C1457s;
import p112x.EnumC1451l;
import p112x.EnumC1453n;
import p112x.EnumC1455p;
import p112x.r;

/* JADX INFO: compiled from: ZslRingBuffer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class d extends a<n> {
    public d(int i5, b<n> bVar) {
        super(i5, bVar);
    }

    private boolean e(H h5) {
        r rVarA = C1457s.a(h5);
        return (rVarA.h() == EnumC1453n.LOCKED_FOCUSED || rVarA.h() == EnumC1453n.PASSIVE_FOCUSED) && rVarA.k() == EnumC1451l.CONVERGED && rVarA.i() == EnumC1455p.CONVERGED;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public void d(n nVar) {
        if (e(nVar.J0())) {
            super.b(nVar);
        } else {
            this.f865d.a((T) nVar);
        }
    }
}
