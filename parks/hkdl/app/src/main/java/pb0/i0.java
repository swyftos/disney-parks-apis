package pb0;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class i0 {
    private static final com.google.crypto.tink.internal.b0<n0, ob0.a> a = com.google.crypto.tink.internal.b0.b(new com.google.crypto.tink.internal.b0.b() { // from class: pb0.g0
        @Override // com.google.crypto.tink.internal.b0.b
        public final Object a(ob0.g gVar) {
            return i0.c((n0) gVar);
        }
    }, n0.class, ob0.a.class);
    private static final ob0.h<ob0.a> b = com.google.crypto.tink.internal.i.e(d(), ob0.a.class, zb0.e0.c.REMOTE, zb0.k0.W());
    private static final com.google.crypto.tink.internal.p.a<o0> c = new com.google.crypto.tink.internal.p.a() { // from class: pb0.h0
        @Override // com.google.crypto.tink.internal.p.a
        public final ob0.g a(ob0.t tVar, Integer num) {
            return i0.e((o0) tVar, num);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static ob0.a c(n0 n0Var) throws GeneralSecurityException {
        return qb0.k0.d(ob0.q.a(n0Var.a().c()).b(n0Var.a().c()), n0Var.b());
    }

    static String d() {
        return "type.googleapis.com/google.crypto.tink.KmsAeadKey";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static n0 e(o0 o0Var, Integer num) throws GeneralSecurityException {
        return n0.c(o0Var, num);
    }

    public static void f(boolean z) throws GeneralSecurityException {
        if (!com.google.crypto.tink.config.internal.b.EnumC0027b.ALGORITHM_NOT_FIPS.isCompatible()) {
            throw new GeneralSecurityException("Registering KMS AEAD is not supported in FIPS mode");
        }
        t0.g();
        com.google.crypto.tink.internal.t.b().c(a);
        com.google.crypto.tink.internal.p.f().b(c, o0.class);
        com.google.crypto.tink.internal.e.d().g(b, z);
    }
}
