package ph0;

import android.content.Context;
import android.security.KeyPairGeneratorSpec;
import java.io.IOException;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.util.GregorianCalendar;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
class j {
    private final Cipher a = Cipher.getInstance("RSA/ECB/PKCS1Padding");
    private final KeyPair b;

    j(Context context, h hVar, String str) throws GeneralSecurityException, IOException {
        KeyStore keyStoreA = hVar.a();
        if (!keyStoreA.containsAlias(str)) {
            a(context, hVar.b(), str);
        }
        KeyStore.PrivateKeyEntry privateKeyEntry = (KeyStore.PrivateKeyEntry) keyStoreA.getEntry(str, null);
        this.b = new KeyPair(privateKeyEntry.getCertificate().getPublicKey(), privateKeyEntry.getPrivateKey());
    }

    private static void a(Context context, String str, String str2) throws GeneralSecurityException {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        GregorianCalendar gregorianCalendar2 = new GregorianCalendar();
        gregorianCalendar2.add(1, 100);
        KeyPairGeneratorSpec keyPairGeneratorSpecBuild = new KeyPairGeneratorSpec.Builder(context).setAlias(str2).setSubject(new X500Principal("CN=" + str2)).setSerialNumber(BigInteger.ONE).setStartDate(gregorianCalendar.getTime()).setEndDate(gregorianCalendar2.getTime()).build();
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", str);
        keyPairGenerator.initialize(keyPairGeneratorSpecBuild);
        keyPairGenerator.generateKeyPair();
    }

    SecretKey b(byte[] bArr) throws GeneralSecurityException {
        this.a.init(4, this.b.getPrivate());
        return (SecretKey) this.a.unwrap(bArr, "AES", 3);
    }

    byte[] c(SecretKey secretKey) throws GeneralSecurityException {
        this.a.init(3, this.b.getPublic());
        return this.a.wrap(secretKey);
    }
}
