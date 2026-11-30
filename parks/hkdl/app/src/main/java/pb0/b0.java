package pb0;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class b0 extends b {
    private final f0 a;
    private final dc0.b b;
    private final dc0.a c;
    private final Integer d;

    private b0(f0 f0Var, dc0.b bVar, dc0.a aVar, Integer num) {
        this.a = f0Var;
        this.b = bVar;
        this.c = aVar;
        this.d = num;
    }

    public static b0 c(f0.a aVar, dc0.b bVar, Integer num) throws GeneralSecurityException {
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

    private static dc0.a f(f0 f0Var, Integer num) {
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
    public f0 a() {
        return this.a;
    }
}
