package sa0;

import java.security.GeneralSecurityException;
import ya0.p0;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class f {
    public static final String a = a("type.googleapis.com/google.crypto.tink.AesSivKey");

    @Deprecated
    public static final p0 b = p0.Q();

    @Deprecated
    public static final p0 c = p0.Q();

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
        if (ra0.b.a()) {
            return;
        }
        d.f(true);
    }
}
