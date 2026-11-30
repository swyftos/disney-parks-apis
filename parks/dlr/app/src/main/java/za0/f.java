package za0;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class f extends w {
    private final j a;
    private final cb0.b b;

    private f(j jVar, cb0.b bVar) {
        this.a = jVar;
        this.b = bVar;
    }

    public static f c(j jVar, cb0.b bVar) throws GeneralSecurityException {
        if (jVar.f() == bVar.c()) {
            return new f(jVar, bVar);
        }
        throw new GeneralSecurityException("Key size mismatch");
    }

    public cb0.b d() {
        return this.b;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public j a() {
        return this.a;
    }
}
