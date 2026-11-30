package vb0;

import cc0.t;
import cc0.z;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import java.util.Arrays;
import java.util.Locale;
import ob0.p;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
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

    private static ob0.a f(ob0.a aVar) throws GeneralSecurityException {
        byte[] bArrA = t.a(10);
        byte[] bArr = new byte[0];
        if (Arrays.equals(bArrA, aVar.b(aVar.a(bArrA, bArr), bArr))) {
            return aVar;
        }
        throw new KeyStoreException("cannot use Android Keystore: encryption/decryption of non-empty message and empty aad returns an incorrect result");
    }

    @Override // ob0.p
    public boolean a(String str) {
        String str2 = this.a;
        if (str2 == null || !str2.equals(str)) {
            return this.a == null && str.toLowerCase(Locale.US).startsWith("android-keystore://");
        }
        return true;
    }

    @Override // ob0.p
    public ob0.a b(String str) throws GeneralSecurityException {
        ob0.a aVarF;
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
