package ph0;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStore;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
class h {
    h() {
    }

    KeyStore a() throws GeneralSecurityException, IOException {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        return keyStore;
    }

    String b() {
        return "AndroidKeyStore";
    }
}
