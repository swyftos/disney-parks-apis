package oa0;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class q1 extends b {
    private final u1 a;
    private final cb0.b b;
    private final cb0.a c;
    private final Integer d;

    private q1(u1 u1Var, cb0.b bVar, cb0.a aVar, Integer num) {
        this.a = u1Var;
        this.b = bVar;
        this.c = aVar;
        this.d = num;
    }

    public static q1 c(u1.a aVar, cb0.b bVar, Integer num) throws GeneralSecurityException {
        u1.a aVar2 = u1.a.d;
        if (aVar != aVar2 && num == null) {
            throw new GeneralSecurityException("For given Variant " + aVar + " the value of idRequirement must be non-null");
        }
        if (aVar == aVar2 && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (bVar.c() == 32) {
            u1 u1VarB = u1.b(aVar);
            return new q1(u1VarB, bVar, f(u1VarB, num), num);
        }
        throw new GeneralSecurityException("XChaCha20Poly1305 key must be constructed with key of length 32 bytes, not " + bVar.c());
    }

    private static cb0.a f(u1 u1Var, Integer num) {
        if (u1Var.c() == u1.a.d) {
            return com.google.crypto.tink.internal.x.a;
        }
        if (u1Var.c() == u1.a.c) {
            return com.google.crypto.tink.internal.x.a(num.intValue());
        }
        if (u1Var.c() == u1.a.b) {
            return com.google.crypto.tink.internal.x.b(num.intValue());
        }
        throw new IllegalStateException("Unknown Variant: " + u1Var.c());
    }

    @Override // oa0.b
    public cb0.a b() {
        return this.c;
    }

    public Integer d() {
        return this.d;
    }

    public cb0.b e() {
        return this.b;
    }

    @Override // na0.g
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public u1 a() {
        return this.a;
    }
}
