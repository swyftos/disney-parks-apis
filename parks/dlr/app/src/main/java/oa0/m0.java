package oa0;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public class m0 {
    private static final na0.h<na0.a> a = com.google.crypto.tink.internal.i.e(d(), na0.a.class, ya0.e0.c.SYMMETRIC, ya0.m0.V());
    private static final com.google.crypto.tink.internal.p.a<v0> b = new com.google.crypto.tink.internal.p.a() { // from class: oa0.k0
        @Override // com.google.crypto.tink.internal.p.a
        public final na0.g a(na0.t tVar, Integer num) {
            return m0.e((v0) tVar, num);
        }
    };
    private static final com.google.crypto.tink.internal.b0<u0, na0.a> c = com.google.crypto.tink.internal.b0.b(new com.google.crypto.tink.internal.b0.b() { // from class: oa0.l0
        @Override // com.google.crypto.tink.internal.b0.b
        public final Object a(na0.g gVar) {
            return m0.c((u0) gVar);
        }
    }, u0.class, na0.a.class);

    /* JADX INFO: Access modifiers changed from: private */
    public static na0.a c(u0 u0Var) throws GeneralSecurityException {
        String strD = u0Var.a().d();
        return pa0.k0.d(j0.d(u0Var.a().c(), na0.q.a(strD).b(strD)), u0Var.b());
    }

    static String d() {
        return "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static u0 e(v0 v0Var, Integer num) throws GeneralSecurityException {
        return u0.c(v0Var, num);
    }

    public static void f(boolean z) throws GeneralSecurityException {
        if (!com.google.crypto.tink.config.internal.b.EnumC0025b.ALGORITHM_NOT_FIPS.isCompatible()) {
            throw new GeneralSecurityException("Registering KMS Envelope AEAD is not supported in FIPS mode");
        }
        a1.h();
        com.google.crypto.tink.internal.p.f().b(b, v0.class);
        com.google.crypto.tink.internal.t.b().c(c);
        com.google.crypto.tink.internal.e.d().g(a, z);
    }
}
