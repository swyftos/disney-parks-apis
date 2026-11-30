package yg0;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStore;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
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
