package ua0;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.ProviderException;
import javax.crypto.BadPaddingException;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Instrumented
public final class c implements na0.a {
    private static final String b = "c";
    private final na0.a a;

    public c(String str) throws GeneralSecurityException, IOException {
        this.a = b.c(str);
    }

    private static void c() {
        try {
            Thread.sleep((int) (Math.random() * 100.0d));
        } catch (InterruptedException unused) {
        }
    }

    @Override // na0.a
    public byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        try {
            return this.a.a(bArr, bArr2);
        } catch (GeneralSecurityException | ProviderException e) {
            LogInstrumentation.w(b, "encountered a potentially transient KeyStore error, will wait and retry", e);
            c();
            return this.a.a(bArr, bArr2);
        }
    }

    @Override // na0.a
    public byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        try {
            return this.a.b(bArr, bArr2);
        } catch (BadPaddingException e) {
            throw e;
        } catch (GeneralSecurityException | ProviderException e2) {
            LogInstrumentation.w(b, "encountered a potentially transient KeyStore error, will wait and retry", e2);
            c();
            return this.a.b(bArr, bArr2);
        }
    }
}
