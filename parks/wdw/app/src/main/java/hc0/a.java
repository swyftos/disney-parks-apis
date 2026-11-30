package hc0;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes35.dex */
public final class a extends w {
    private final e a;
    private final kc0.b b;

    private a(e eVar, kc0.b bVar) {
        this.a = eVar;
        this.b = bVar;
    }

    public static a c(e eVar, kc0.b bVar) throws GeneralSecurityException {
        if (eVar.h() == bVar.c()) {
            return new a(eVar, bVar);
        }
        throw new GeneralSecurityException("Key size mismatch");
    }

    public kc0.b d() {
        return this.b;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public e a() {
        return this.a;
    }
}
