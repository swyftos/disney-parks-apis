package oa0;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class i0 {
    private static final com.google.crypto.tink.internal.b0<n0, na0.a> a = com.google.crypto.tink.internal.b0.b(new com.google.crypto.tink.internal.b0.b() { // from class: oa0.g0
        @Override // com.google.crypto.tink.internal.b0.b
        public final Object a(na0.g gVar) {
            return i0.c((n0) gVar);
        }
    }, n0.class, na0.a.class);
    private static final na0.h<na0.a> b = com.google.crypto.tink.internal.i.e(d(), na0.a.class, ya0.e0.c.REMOTE, ya0.k0.V());
    private static final com.google.crypto.tink.internal.p.a<o0> c = new com.google.crypto.tink.internal.p.a() { // from class: oa0.h0
        @Override // com.google.crypto.tink.internal.p.a
        public final na0.g a(na0.t tVar, Integer num) {
            return i0.e((o0) tVar, num);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static na0.a c(n0 n0Var) throws GeneralSecurityException {
        return pa0.k0.d(na0.q.a(n0Var.a().c()).b(n0Var.a().c()), n0Var.b());
    }

    static String d() {
        return "type.googleapis.com/google.crypto.tink.KmsAeadKey";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static n0 e(o0 o0Var, Integer num) throws GeneralSecurityException {
        return n0.c(o0Var, num);
    }

    public static void f(boolean z) throws GeneralSecurityException {
        if (!com.google.crypto.tink.config.internal.b.EnumC0025b.ALGORITHM_NOT_FIPS.isCompatible()) {
            throw new GeneralSecurityException("Registering KMS AEAD is not supported in FIPS mode");
        }
        t0.g();
        com.google.crypto.tink.internal.t.b().c(a);
        com.google.crypto.tink.internal.p.f().b(c, o0.class);
        com.google.crypto.tink.internal.e.d().g(b, z);
    }
}
