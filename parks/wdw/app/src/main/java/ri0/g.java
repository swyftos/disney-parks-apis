package ri0;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import javax.crypto.SecretKey;

/* JADX INFO: loaded from: classes5.dex */
class g extends f implements d {
    g(h hVar, e eVar) {
        super(hVar, eVar);
    }

    @Override // ri0.f
    protected SecretKey c(KeyStore keyStore, String str) throws GeneralSecurityException, IOException {
        return (SecretKey) keyStore.getKey(str, null);
    }

    @Override // ri0.f
    protected boolean d(KeyStore keyStore, String str) throws KeyStoreException {
        return keyStore.isKeyEntry(str) && keyStore.isCertificateEntry(str);
    }
}
