package na0;

import java.security.GeneralSecurityException;
import ya0.i0;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class m {
    private final i0.b a;

    private m(i0.b bVar) {
        this.a = bVar;
    }

    public static m b(l lVar) {
        return new m(lVar.q().O());
    }

    public synchronized l a() throws GeneralSecurityException {
        return l.k(this.a.e());
    }
}
