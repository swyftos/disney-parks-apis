package ph0;

import android.security.keystore.KeyGenParameterSpec;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
class f implements d {
    protected h a;
    protected e b;

    f(h hVar, e eVar) {
        this.a = hVar;
        this.b = eVar;
    }

    private void b(String str) throws GeneralSecurityException {
        KeyGenerator keyGenerator = KeyGenerator.getInstance("HmacSHA256", this.a.b());
        keyGenerator.init(new KeyGenParameterSpec.Builder(str, 4).build());
        keyGenerator.generateKey();
    }

    @Override // ph0.d
    public SecretKey a(String str) throws GeneralSecurityException, IOException {
        KeyStore keyStoreA = this.a.a();
        if (!keyStoreA.containsAlias(str)) {
            b(str);
        } else if (d(keyStoreA, str)) {
            return this.b.a(str);
        }
        return c(keyStoreA, str);
    }

    protected SecretKey c(KeyStore keyStore, String str) throws GeneralSecurityException, IOException {
        return ((KeyStore.SecretKeyEntry) keyStore.getEntry(str, null)).getSecretKey();
    }

    protected boolean d(KeyStore keyStore, String str) throws KeyStoreException {
        return keyStore.entryInstanceOf(str, KeyStore.PrivateKeyEntry.class);
    }
}
