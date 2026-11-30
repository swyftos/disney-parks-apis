package ob0;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class v {
    private static final v a = new v();

    private v() {
    }

    static v a() {
        return a;
    }

    public static v b(v vVar) throws GeneralSecurityException {
        if (vVar != null) {
            return vVar;
        }
        throw new GeneralSecurityException("SecretKeyAccess is required");
    }
}
