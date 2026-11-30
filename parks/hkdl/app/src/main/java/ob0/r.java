package ob0;

import java.io.IOException;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class r {
    public static l a(n nVar, a aVar, byte[] bArr) throws GeneralSecurityException, IOException {
        return l.y(nVar, aVar, bArr);
    }

    public static l b(n nVar, v vVar) throws GeneralSecurityException, IOException {
        if (vVar != null) {
            return c.a(nVar);
        }
        throw new NullPointerException("SecretKeyAccess cannot be null");
    }

    public static void c(l lVar, o oVar, a aVar, byte[] bArr) throws GeneralSecurityException, IOException {
        lVar.E(oVar, aVar, bArr);
    }

    public static void d(l lVar, o oVar, v vVar) throws IOException {
        if (vVar == null) {
            throw new NullPointerException("SecretKeyAccess cannot be null");
        }
        c.b(lVar, oVar);
    }
}
