package pb0;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class a {
    public static final String a = b("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
    public static final String b = b("type.googleapis.com/google.crypto.tink.AesGcmKey");
    public static final String c = b("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
    public static final String d = b("type.googleapis.com/google.crypto.tink.AesEaxKey");
    public static final String e = b("type.googleapis.com/google.crypto.tink.KmsAeadKey");
    public static final String f = b("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey");
    public static final String g = b("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
    public static final String h = b("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");

    @Deprecated
    public static final zb0.p0 i;

    @Deprecated
    public static final zb0.p0 j;

    @Deprecated
    public static final zb0.p0 k;

    static {
        zb0.p0 p0VarR = zb0.p0.R();
        i = p0VarR;
        j = p0VarR;
        k = p0VarR;
        try {
            a();
        } catch (GeneralSecurityException e2) {
            throw new ExceptionInInitializerError(e2);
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
        f.e();
        wb0.o.c();
        k.d(true);
        u.e(true);
        if (sb0.b.a()) {
            return;
        }
        p.e(true);
        z.d(true);
        e0.f(true);
        i0.f(true);
        m0.f(true);
        t1.f(true);
        o1.d(true);
    }
}
