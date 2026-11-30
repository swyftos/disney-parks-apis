package ob0;

import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.util.Iterator;
import zb0.e0;
import zb0.f0;
import zb0.i0;
import zb0.j0;
import zb0.o0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class y {
    public static final Charset a = Charset.forName("UTF-8");

    public static j0.c a(i0.c cVar) {
        return j0.c.V().v(cVar.V().W()).u(cVar.Y()).t(cVar.X()).s(cVar.W()).build();
    }

    public static j0 b(i0 i0Var) {
        j0.b bVarT = j0.V().t(i0Var.Y());
        Iterator<i0.c> it = i0Var.X().iterator();
        while (it.hasNext()) {
            bVarT.s(a(it.next()));
        }
        return bVarT.build();
    }

    public static void c(i0.c cVar) throws GeneralSecurityException {
        if (!cVar.Z()) {
            throw new GeneralSecurityException(String.format("key %d has no key data", Integer.valueOf(cVar.W())));
        }
        if (cVar.X() == o0.UNKNOWN_PREFIX) {
            throw new GeneralSecurityException(String.format("key %d has unknown prefix", Integer.valueOf(cVar.W())));
        }
        if (cVar.Y() == f0.UNKNOWN_STATUS) {
            throw new GeneralSecurityException(String.format("key %d has unknown status", Integer.valueOf(cVar.W())));
        }
    }

    public static void d(i0 i0Var) throws GeneralSecurityException {
        int iY = i0Var.Y();
        int i = 0;
        boolean z = false;
        boolean z2 = true;
        for (i0.c cVar : i0Var.X()) {
            if (cVar.Y() == f0.ENABLED) {
                c(cVar);
                if (cVar.W() == iY) {
                    if (z) {
                        throw new GeneralSecurityException("keyset contains multiple primary keys");
                    }
                    z = true;
                }
                if (cVar.V().V() != e0.c.ASYMMETRIC_PUBLIC) {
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
