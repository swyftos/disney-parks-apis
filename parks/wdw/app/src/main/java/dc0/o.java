package dc0;

import gc0.p0;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes34.dex */
public final class o {
    public static final String a = b("type.googleapis.com/google.crypto.tink.HmacKey");

    @Deprecated
    public static final p0 b;

    @Deprecated
    public static final p0 c;

    @Deprecated
    public static final p0 d;

    static {
        p0 p0VarQ = p0.Q();
        b = p0VarQ;
        c = p0VarQ;
        d = p0VarQ;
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
        s.e();
        h.e();
        m.c(true);
        if (zb0.b.a()) {
            return;
        }
        e.h(true);
    }
}
