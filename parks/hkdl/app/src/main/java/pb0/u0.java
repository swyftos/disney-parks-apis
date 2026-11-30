package pb0;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class u0 extends b {
    private final v0 a;
    private final dc0.a b;
    private final Integer c;

    private u0(v0 v0Var, dc0.a aVar, Integer num) {
        this.a = v0Var;
        this.b = aVar;
        this.c = num;
    }

    public static u0 c(v0 v0Var, Integer num) throws GeneralSecurityException {
        dc0.a aVarB;
        if (v0Var.e() == v0.d.c) {
            if (num != null) {
                throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
            }
            aVarB = com.google.crypto.tink.internal.x.a;
        } else {
            if (v0Var.e() != v0.d.b) {
                throw new GeneralSecurityException("Unknown Variant: " + v0Var.e());
            }
            if (num == null) {
                throw new GeneralSecurityException("For given Variant TINK the value of idRequirement must be non-null");
            }
            aVarB = com.google.crypto.tink.internal.x.b(num.intValue());
        }
        return new u0(v0Var, aVarB, num);
    }

    @Override // pb0.b
    public dc0.a b() {
        return this.b;
    }

    public Integer d() {
        return this.c;
    }

    @Override // ob0.g
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public v0 a() {
        return this.a;
    }
}
