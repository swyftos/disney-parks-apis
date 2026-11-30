package yg0;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import javax.crypto.SecretKey;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
class g extends f implements d {
    g(h hVar, e eVar) {
        super(hVar, eVar);
    }

    @Override // yg0.f
    protected SecretKey c(KeyStore keyStore, String str) throws GeneralSecurityException, IOException {
        return (SecretKey) keyStore.getKey(str, null);
    }

    @Override // yg0.f
    protected boolean d(KeyStore keyStore, String str) throws KeyStoreException {
        return keyStore.isKeyEntry(str) && keyStore.isCertificateEntry(str);
    }
}
