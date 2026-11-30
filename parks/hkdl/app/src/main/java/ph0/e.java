package ph0;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
class e implements d {
    private final Context a;
    private final SharedPreferences b;
    private final h c;

    e(Context context, SharedPreferences sharedPreferences, h hVar) {
        this.a = context.getApplicationContext();
        this.b = sharedPreferences;
        this.c = hVar;
    }

    private SecretKey b() throws GeneralSecurityException {
        KeyGenerator keyGenerator = KeyGenerator.getInstance("HmacSHA256");
        keyGenerator.init(new SecureRandom());
        return keyGenerator.generateKey();
    }

    private byte[] c(String str) {
        String string = this.b.getString(str, null);
        if (string != null) {
            return Base64.decode(string, 0);
        }
        return null;
    }

    private void d(String str, byte[] bArr) {
        this.b.edit().putString(str, Base64.encodeToString(bArr, 0)).apply();
    }

    @Override // ph0.d
    public SecretKey a(String str) throws GeneralSecurityException, IOException {
        j jVar = new j(this.a, this.c, str);
        byte[] bArrC = c(str);
        if (bArrC != null) {
            return jVar.b(bArrC);
        }
        SecretKey secretKeyB = b();
        d(str, jVar.c(secretKeyB));
        return secretKeyB;
    }
}
