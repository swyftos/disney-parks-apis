package pb0;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class l1 extends b {
    private final p1 a;
    private final dc0.b b;
    private final dc0.a c;
    private final Integer d;

    private l1(p1 p1Var, dc0.b bVar, dc0.a aVar, Integer num) {
        this.a = p1Var;
        this.b = bVar;
        this.c = aVar;
        this.d = num;
    }

    public static l1 c(p1 p1Var, dc0.b bVar, Integer num) throws GeneralSecurityException {
        p1.a aVarD = p1Var.d();
        p1.a aVar = p1.a.c;
        if (aVarD != aVar && num == null) {
            throw new GeneralSecurityException("For given Variant " + p1Var.d() + " the value of idRequirement must be non-null");
        }
        if (p1Var.d() == aVar && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (bVar.c() == 32) {
            return new l1(p1Var, bVar, f(p1Var, num), num);
        }
        throw new GeneralSecurityException("XAesGcmKey key must be constructed with key of length 32 bytes, not " + bVar.c());
    }

    private static dc0.a f(p1 p1Var, Integer num) {
        if (p1Var.d() == p1.a.c) {
            return com.google.crypto.tink.internal.x.a;
        }
        if (p1Var.d() == p1.a.b) {
            return com.google.crypto.tink.internal.x.b(num.intValue());
        }
        throw new IllegalStateException("Unknown Variant: " + p1Var.d());
    }

    @Override // pb0.b
    public dc0.a b() {
        return this.c;
    }

    public Integer d() {
        return this.d;
    }

    public dc0.b e() {
        return this.b;
    }

    @Override // ob0.g
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public p1 a() {
        return this.a;
    }
}
