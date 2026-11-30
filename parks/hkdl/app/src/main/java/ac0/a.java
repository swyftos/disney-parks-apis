package ac0;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class a extends w {
    private final e a;
    private final dc0.b b;

    private a(e eVar, dc0.b bVar) {
        this.a = eVar;
        this.b = bVar;
    }

    public static a c(e eVar, dc0.b bVar) throws GeneralSecurityException {
        if (eVar.h() == bVar.c()) {
            return new a(eVar, bVar);
        }
        throw new GeneralSecurityException("Key size mismatch");
    }

    public dc0.b d() {
        return this.b;
    }

    @Override // ob0.g
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public e a() {
        return this.a;
    }
}
