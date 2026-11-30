package ob0;

import java.security.GeneralSecurityException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class q {
    private static final CopyOnWriteArrayList<p> a = new CopyOnWriteArrayList<>();

    public static p a(String str) throws GeneralSecurityException {
        for (p pVar : a) {
            if (pVar.a(str)) {
                return pVar;
            }
        }
        throw new GeneralSecurityException("No KMS client does support: " + str);
    }
}
