package ob0;

import java.security.GeneralSecurityException;
import zb0.i0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class m {
    private final i0.b a;

    private m(i0.b bVar) {
        this.a = bVar;
    }

    public static m b(l lVar) {
        return new m(lVar.q().toBuilder());
    }

    public synchronized l a() throws GeneralSecurityException {
        return l.k(this.a.build());
    }
}
