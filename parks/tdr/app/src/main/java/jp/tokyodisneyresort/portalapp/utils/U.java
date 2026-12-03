package jp.tokyodisneyresort.portalapp.utils;

import Ua.C0462d;
import android.content.Context;
import android.security.KeyPairGeneratorSpec;
import android.util.Base64;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Locale;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.security.auth.x500.X500Principal;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: KeyStoreUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0016¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Ljp/tokyodisneyresort/portalapp/utils/U;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lza/G;", "a", "(Landroid/content/Context;)V", "Landroid/security/KeyPairGeneratorSpec;", "b", "(Landroid/content/Context;)Landroid/security/KeyPairGeneratorSpec;", "Ljava/security/PublicKey;", "publicKey", "", "bytes", "f", "(Ljava/security/PublicKey;[B)[B", "Ljava/security/PrivateKey;", "privateKey", "d", "(Ljava/security/PrivateKey;[B)[B", "", "plainText", "e", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "encryptedText", "c", "(Ljava/lang/String;)Ljava/lang/String;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class U {
    public static final U a = new U();

    private U() {
    }

    private final void a(Context context) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        if (keyStore.containsAlias("olc_portal_alias")) {
            return;
        }
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
        keyPairGenerator.initialize(b(context));
        keyPairGenerator.generateKeyPair();
    }

    private final KeyPairGeneratorSpec b(Context context) {
        Locale locale = Locale.JAPAN;
        Calendar calendar = Calendar.getInstance(locale);
        Calendar calendar2 = Calendar.getInstance(locale);
        calendar2.add(1, 50);
        KeyPairGeneratorSpec.Builder alias = new KeyPairGeneratorSpec.Builder(context).setAlias("olc_portal_alias");
        p032kotlin.jvm.internal.U u = p032kotlin.jvm.internal.U.a;
        String str = String.format("CN=%s", Arrays.copyOf(new Object[]{"olc_portal_alias"}, 1));
        C1346t.e(str, "format(...)");
        KeyPairGeneratorSpec keyPairGeneratorSpecBuild = alias.setSubject(new X500Principal(str)).setSerialNumber(BigInteger.ONE).setStartDate(calendar.getTime()).setEndDate(calendar2.getTime()).build();
        C1346t.e(keyPairGeneratorSpecBuild, "build(...)");
        return keyPairGeneratorSpecBuild;
    }

    private final byte[] d(PrivateKey privateKey, byte[] bytes) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(2, privateKey);
        byte[] bArrDoFinal = cipher.doFinal(bytes);
        C1346t.e(bArrDoFinal, "doFinal(...)");
        return bArrDoFinal;
    }

    private final byte[] f(PublicKey publicKey, byte[] bytes) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(1, publicKey);
        byte[] bArrDoFinal = cipher.doFinal(bytes);
        C1346t.e(bArrDoFinal, "doFinal(...)");
        return bArrDoFinal;
    }

    public final String c(String encryptedText) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, UnrecoverableEntryException {
        C1346t.f(encryptedText, "encryptedText");
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        KeyStore.Entry entry = keyStore.getEntry("olc_portal_alias", null);
        if (!(entry instanceof KeyStore.PrivateKeyEntry)) {
            return "";
        }
        PrivateKey privateKey = ((KeyStore.PrivateKeyEntry) entry).getPrivateKey();
        Charset charset = C0462d.UTF_8;
        byte[] bytes = encryptedText.getBytes(charset);
        C1346t.e(bytes, "getBytes(...)");
        byte[] bArrDecode = Base64.decode(bytes, 0);
        C1346t.c(privateKey);
        C1346t.c(bArrDecode);
        return new String(d(privateKey, bArrDecode), charset);
    }

    public final String e(Context context, String plainText) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException, UnrecoverableEntryException {
        C1346t.f(context, "context");
        C1346t.f(plainText, "plainText");
        a(context);
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        KeyStore.Entry entry = keyStore.getEntry("olc_portal_alias", null);
        if (!(entry instanceof KeyStore.PrivateKeyEntry)) {
            return "";
        }
        PublicKey publicKey = ((KeyStore.PrivateKeyEntry) entry).getCertificate().getPublicKey();
        Charset charset = C0462d.UTF_8;
        byte[] bytes = plainText.getBytes(charset);
        C1346t.e(bytes, "getBytes(...)");
        C1346t.c(publicKey);
        byte[] bArrEncode = Base64.encode(f(publicKey, bytes), 0);
        C1346t.c(bArrEncode);
        return new String(bArrEncode, charset);
    }
}
