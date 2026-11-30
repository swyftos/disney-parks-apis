package vb0;

import gc0.i0;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes34.dex */
public final class m {
    private final i0.b a;

    private m(i0.b bVar) {
        this.a = bVar;
    }

    public static m b(l lVar) {
        return new m((i0.b) lVar.q().O());
    }

    public synchronized l a() throws GeneralSecurityException {
        return l.k((i0) this.a.e());
    }
}
