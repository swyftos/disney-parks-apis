package oa0;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class b0 extends b {
    private final f0 a;
    private final cb0.b b;
    private final cb0.a c;
    private final Integer d;

    private b0(f0 f0Var, cb0.b bVar, cb0.a aVar, Integer num) {
        this.a = f0Var;
        this.b = bVar;
        this.c = aVar;
        this.d = num;
    }

    public static b0 c(f0.a aVar, cb0.b bVar, Integer num) throws GeneralSecurityException {
        f0.a aVar2 = f0.a.d;
        if (aVar != aVar2 && num == null) {
            throw new GeneralSecurityException("For given Variant " + aVar + " the value of idRequirement must be non-null");
        }
        if (aVar == aVar2 && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (bVar.c() == 32) {
            f0 f0VarB = f0.b(aVar);
            return new b0(f0VarB, bVar, f(f0VarB, num), num);
        }
        throw new GeneralSecurityException("ChaCha20Poly1305 key must be constructed with key of length 32 bytes, not " + bVar.c());
    }

    private static cb0.a f(f0 f0Var, Integer num) {
        if (f0Var.c() == f0.a.d) {
            return com.google.crypto.tink.internal.x.a;
        }
        if (f0Var.c() == f0.a.c) {
            return com.google.crypto.tink.internal.x.a(num.intValue());
        }
        if (f0Var.c() == f0.a.b) {
            return com.google.crypto.tink.internal.x.b(num.intValue());
        }
        throw new IllegalStateException("Unknown Variant: " + f0Var.c());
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
    public f0 a() {
        return this.a;
    }
}
