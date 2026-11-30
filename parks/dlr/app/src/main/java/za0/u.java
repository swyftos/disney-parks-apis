package za0;

import java.security.GeneralSecurityException;
import ya0.p0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class u {
    public static final String a = b("type.googleapis.com/google.crypto.tink.AesCtrHmacStreamingKey");
    public static final String b = b("type.googleapis.com/google.crypto.tink.AesGcmHkdfStreamingKey");

    @Deprecated
    public static final p0 c = p0.Q();
    public static final p0 d = p0.Q();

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
        if (ra0.b.a()) {
            return;
        }
        d.e(true);
        i.e(true);
    }
}
