package hc0;

import com.google.crypto.tink.internal.b0;
import gc0.e0;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes35.dex */
public final class i {
    private static final b0<f, vb0.w> a = b0.b(new b0.b() { // from class: hc0.g
        public final Object a(vb0.g gVar) {
            return jc0.d.p((f) gVar);
        }
    }, f.class, vb0.w.class);
    private static final vb0.h<vb0.w> b = com.google.crypto.tink.internal.i.e(c(), vb0.w.class, e0.c.SYMMETRIC, gc0.o.X());
    private static final com.google.crypto.tink.internal.p.a<j> c = new com.google.crypto.tink.internal.p.a() { // from class: hc0.h
        public final vb0.g a(vb0.t tVar, Integer num) {
            return i.b((j) tVar, num);
        }
    };
    private static final com.google.crypto.tink.internal.q.a<j> d = new wb0.i();

    /* JADX INFO: Access modifiers changed from: private */
    public static f b(j jVar, Integer num) throws GeneralSecurityException {
        return f.c(jVar, kc0.b.b(jVar.f()));
    }

    static String c() {
        return "type.googleapis.com/google.crypto.tink.AesGcmHkdfStreamingKey";
    }

    private static Map<String, vb0.t> d() throws GeneralSecurityException {
        HashMap map = new HashMap();
        map.put("AES128_GCM_HKDF_4KB", t.e);
        map.put("AES128_GCM_HKDF_1MB", t.f);
        map.put("AES256_GCM_HKDF_4KB", t.g);
        map.put("AES256_GCM_HKDF_1MB", t.h);
        return Collections.unmodifiableMap(map);
    }

    public static void e(boolean z) throws GeneralSecurityException {
        if (!com.google.crypto.tink.config.internal.b.b.ALGORITHM_NOT_FIPS.isCompatible()) {
            throw new GeneralSecurityException("Registering AES-GCM HKDF Streaming AEAD is not supported in FIPS mode");
        }
        ic0.j.g();
        com.google.crypto.tink.internal.s.b().d(d());
        com.google.crypto.tink.internal.q.b().a(d, j.class);
        com.google.crypto.tink.internal.p.f().b(c, j.class);
        com.google.crypto.tink.internal.t.b().c(a);
        com.google.crypto.tink.internal.e.d().g(b, z);
    }
}
