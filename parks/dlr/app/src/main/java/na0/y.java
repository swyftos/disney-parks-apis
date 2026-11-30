package na0;

import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.util.Iterator;
import ya0.e0;
import ya0.f0;
import ya0.i0;
import ya0.j0;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
final class y {
    public static final Charset a = Charset.forName("UTF-8");

    public static j0.c a(i0.c cVar) {
        return j0.c.U().u(cVar.U().V()).t(cVar.X()).s(cVar.W()).r(cVar.V()).e();
    }

    public static j0 b(i0 i0Var) {
        j0.b bVarS = j0.U().s(i0Var.X());
        Iterator it = i0Var.W().iterator();
        while (it.hasNext()) {
            bVarS.r(a((i0.c) it.next()));
        }
        return bVarS.e();
    }

    public static void c(i0.c cVar) throws GeneralSecurityException {
        if (!cVar.Y()) {
            throw new GeneralSecurityException(String.format("key %d has no key data", Integer.valueOf(cVar.V())));
        }
        if (cVar.W() == o0.UNKNOWN_PREFIX) {
            throw new GeneralSecurityException(String.format("key %d has unknown prefix", Integer.valueOf(cVar.V())));
        }
        if (cVar.X() == f0.UNKNOWN_STATUS) {
            throw new GeneralSecurityException(String.format("key %d has unknown status", Integer.valueOf(cVar.V())));
        }
    }

    public static void d(i0 i0Var) throws GeneralSecurityException {
        int iX = i0Var.X();
        int i = 0;
        boolean z = false;
        boolean z2 = true;
        for (i0.c cVar : i0Var.W()) {
            if (cVar.X() == f0.ENABLED) {
                c(cVar);
                if (cVar.V() == iX) {
                    if (z) {
                        throw new GeneralSecurityException("keyset contains multiple primary keys");
                    }
                    z = true;
                }
                if (cVar.U().U() != e0.c.ASYMMETRIC_PUBLIC) {
                    z2 = false;
                }
                i++;
            }
        }
        if (i == 0) {
            throw new GeneralSecurityException("keyset must contain at least one ENABLED key");
        }
        if (!z && !z2) {
            throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
        }
    }
}
