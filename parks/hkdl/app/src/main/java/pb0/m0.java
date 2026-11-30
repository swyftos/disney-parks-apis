package pb0;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class m0 {
    private static final ob0.h<ob0.a> a = com.google.crypto.tink.internal.i.e(d(), ob0.a.class, zb0.e0.c.SYMMETRIC, zb0.m0.W());
    private static final com.google.crypto.tink.internal.p.a<v0> b = new com.google.crypto.tink.internal.p.a() { // from class: pb0.k0
        @Override // com.google.crypto.tink.internal.p.a
        public final ob0.g a(ob0.t tVar, Integer num) {
            return m0.e((v0) tVar, num);
        }
    };
    private static final com.google.crypto.tink.internal.b0<u0, ob0.a> c = com.google.crypto.tink.internal.b0.b(new com.google.crypto.tink.internal.b0.b() { // from class: pb0.l0
        @Override // com.google.crypto.tink.internal.b0.b
        public final Object a(ob0.g gVar) {
            return m0.c((u0) gVar);
        }
    }, u0.class, ob0.a.class);

    /* JADX INFO: Access modifiers changed from: private */
    public static ob0.a c(u0 u0Var) throws GeneralSecurityException {
        String strD = u0Var.a().d();
        return qb0.k0.d(j0.d(u0Var.a().c(), ob0.q.a(strD).b(strD)), u0Var.b());
    }

    static String d() {
        return "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static u0 e(v0 v0Var, Integer num) throws GeneralSecurityException {
        return u0.c(v0Var, num);
    }

    public static void f(boolean z) throws GeneralSecurityException {
        if (!com.google.crypto.tink.config.internal.b.EnumC0027b.ALGORITHM_NOT_FIPS.isCompatible()) {
            throw new GeneralSecurityException("Registering KMS Envelope AEAD is not supported in FIPS mode");
        }
        a1.h();
        com.google.crypto.tink.internal.p.f().b(b, v0.class);
        com.google.crypto.tink.internal.t.b().c(c);
        com.google.crypto.tink.internal.e.d().g(a, z);
    }
}
