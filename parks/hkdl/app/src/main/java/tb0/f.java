package tb0;

import java.security.GeneralSecurityException;
import zb0.p0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class f {
    public static final String a = a("type.googleapis.com/google.crypto.tink.AesSivKey");

    @Deprecated
    public static final p0 b = p0.R();

    @Deprecated
    public static final p0 c = p0.R();

    static {
        try {
            b();
        } catch (GeneralSecurityException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private static String a(String str) {
        return str;
    }

    public static void b() throws GeneralSecurityException {
        j.e();
        if (sb0.b.a()) {
            return;
        }
        d.f(true);
    }
}
