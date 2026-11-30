package ua0;

import bb0.t;
import bb0.z;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import java.util.Arrays;
import java.util.Locale;
import na0.p;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Instrumented
public final class d implements p {
    private static final Object b = new Object();
    private final String a;

    public static final class a {
        String a = null;

        public a() {
            if (!d.e()) {
                throw new IllegalStateException("need Android Keystore on Android M or newer");
            }
        }
    }

    public d() throws GeneralSecurityException {
        this(new a());
    }

    static boolean d(String str) throws GeneralSecurityException {
        synchronized (b) {
            try {
                String strB = z.b("android-keystore://", str);
                if (b.e(strB)) {
                    return false;
                }
                b.a(strB);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean e() {
        return true;
    }

    private static na0.a f(na0.a aVar) throws GeneralSecurityException {
        byte[] bArrA = t.a(10);
        byte[] bArr = new byte[0];
        if (Arrays.equals(bArrA, aVar.b(aVar.a(bArrA, bArr), bArr))) {
            return aVar;
        }
        throw new KeyStoreException("cannot use Android Keystore: encryption/decryption of non-empty message and empty aad returns an incorrect result");
    }

    @Override // na0.p
    public boolean a(String str) {
        String str2 = this.a;
        if (str2 == null || !str2.equals(str)) {
            return this.a == null && str.toLowerCase(Locale.US).startsWith("android-keystore://");
        }
        return true;
    }

    @Override // na0.p
    public na0.a b(String str) throws GeneralSecurityException {
        na0.a aVarF;
        String str2 = this.a;
        if (str2 != null && !str2.equals(str)) {
            throw new GeneralSecurityException(String.format("this client is bound to %s, cannot load keys bound to %s", this.a, str));
        }
        try {
            synchronized (b) {
                aVarF = f(new c(z.b("android-keystore://", str)));
            }
            return aVarF;
        } catch (IOException e) {
            throw new GeneralSecurityException(e);
        }
    }

    private d(a aVar) {
        this.a = aVar.a;
    }
}
