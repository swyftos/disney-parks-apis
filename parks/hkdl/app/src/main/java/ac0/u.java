package ac0;

import java.security.GeneralSecurityException;
import zb0.p0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class u {
    public static final String a = b("type.googleapis.com/google.crypto.tink.AesCtrHmacStreamingKey");
    public static final String b = b("type.googleapis.com/google.crypto.tink.AesGcmHkdfStreamingKey");

    @Deprecated
    public static final p0 c = p0.R();
    public static final p0 d = p0.R();

    static {
        try {
            a();
        } catch (GeneralSecurityException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    @Deprecated
    public static void a() throws GeneralSecurityException {
        c();
    }

    private static String b(String str) {
        return str;
    }

    public static void c() throws GeneralSecurityException {
        z.d();
        if (sb0.b.a()) {
            return;
        }
        d.e(true);
        i.e(true);
    }
}
