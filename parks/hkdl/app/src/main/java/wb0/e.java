package wb0;

import com.google.crypto.tink.internal.b0;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import zb0.e0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class e {
    private static final com.google.crypto.tink.internal.p.a<f> a = new com.google.crypto.tink.internal.p.a() { // from class: wb0.b
        @Override // com.google.crypto.tink.internal.p.a
        public final ob0.g a(ob0.t tVar, Integer num) {
            return e.d((f) tVar, num);
        }
    };
    private static final b0<a, g> b = b0.b(new b0.b() { // from class: wb0.c
        @Override // com.google.crypto.tink.internal.b0.b
        public final Object a(ob0.g gVar) {
            return e.e((a) gVar);
        }
    }, a.class, g.class);
    private static final b0<a, ob0.s> c = b0.b(new b0.b() { // from class: wb0.d
        @Override // com.google.crypto.tink.internal.b0.b
        public final Object a(ob0.g gVar) {
            return e.f((a) gVar);
        }
    }, a.class, ob0.s.class);
    private static final ob0.h<ob0.s> d = com.google.crypto.tink.internal.i.e("type.googleapis.com/google.crypto.tink.AesCmacKey", ob0.s.class, e0.c.SYMMETRIC, zb0.a.Y());

    /* JADX INFO: Access modifiers changed from: private */
    public static a d(f fVar, Integer num) throws GeneralSecurityException {
        i(fVar);
        return a.c().e(fVar).c(dc0.b.b(fVar.d())).d(num).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static g e(a aVar) throws GeneralSecurityException {
        i(aVar.a());
        return new xb0.g(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ob0.s f(a aVar) throws GeneralSecurityException {
        i(aVar.a());
        return cc0.s.c(aVar);
    }

    private static Map<String, ob0.t> g() throws GeneralSecurityException {
        HashMap map = new HashMap();
        f fVar = y.e;
        map.put("AES_CMAC", fVar);
        map.put("AES256_CMAC", fVar);
        map.put("AES256_CMAC_RAW", f.b().b(32).c(16).d(f.c.e).a());
        return Collections.unmodifiableMap(map);
    }

    public static void h(boolean z) throws GeneralSecurityException {
        if (!com.google.crypto.tink.config.internal.b.EnumC0027b.ALGORITHM_NOT_FIPS.isCompatible()) {
            throw new GeneralSecurityException("Registering AES CMAC is not supported in FIPS mode");
        }
        xb0.e.h();
        com.google.crypto.tink.internal.p.f().b(a, f.class);
        com.google.crypto.tink.internal.t.b().c(b);
        com.google.crypto.tink.internal.t.b().c(c);
        com.google.crypto.tink.internal.s.b().d(g());
        com.google.crypto.tink.internal.e.d().g(d, z);
    }

    private static void i(f fVar) throws GeneralSecurityException {
        if (fVar.d() != 32) {
            throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
        }
    }
}
