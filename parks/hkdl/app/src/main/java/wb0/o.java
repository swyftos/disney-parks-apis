package wb0;

import java.security.GeneralSecurityException;
import zb0.p0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class o {
    public static final String a = b("type.googleapis.com/google.crypto.tink.HmacKey");

    @Deprecated
    public static final p0 b;

    @Deprecated
    public static final p0 c;

    @Deprecated
    public static final p0 d;

    static {
        p0 p0VarR = p0.R();
        b = p0VarR;
        c = p0VarR;
        d = p0VarR;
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
        if (sb0.b.a()) {
            return;
        }
        e.h(true);
    }
}
