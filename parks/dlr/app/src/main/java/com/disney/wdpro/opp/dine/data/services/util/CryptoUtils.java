package com.disney.wdpro.opp.dine.data.services.util;

import android.content.Context;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class CryptoUtils {
    private static String bytesToHexString(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            sb.append(String.format("%02x", Byte.valueOf(b)));
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0039 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    public static PublicKey createPublicKeyFromAssets(Context context, String str, String str2) throws Throwable {
        BufferedInputStream bufferedInputStream;
        ?? r0 = 0;
        publicKey = null;
        PublicKey publicKey = null;
        try {
            try {
                InputStream inputStreamOpen = context.getResources().getAssets().open(str);
                CertificateFactory certificateFactory = CertificateFactory.getInstance(str2);
                bufferedInputStream = new BufferedInputStream(inputStreamOpen);
                try {
                    publicKey = certificateFactory.generateCertificate(bufferedInputStream).getPublicKey();
                    str2 = bufferedInputStream;
                } catch (IOException | CertificateException e) {
                    e = e;
                    e.getMessage();
                    str2 = bufferedInputStream;
                    if (bufferedInputStream != null) {
                    }
                    return publicKey;
                }
            } catch (Throwable th) {
                th = th;
                r0 = str2;
                if (r0 != 0) {
                    try {
                        r0.close();
                    } catch (IOException e2) {
                        e2.getMessage();
                    }
                }
                throw th;
            }
        } catch (IOException | CertificateException e3) {
            e = e3;
            bufferedInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            if (r0 != 0) {
                r0.close();
            }
            throw th;
        }
        try {
            str2.close();
        } catch (IOException e4) {
            e4.getMessage();
        }
        return publicKey;
    }

    public static String encryptToHexString(Key key, String str, byte[] bArr) throws GeneralSecurityException {
        Cipher cipher = Cipher.getInstance(str);
        cipher.init(1, key);
        return bytesToHexString(cipher.doFinal(bArr));
    }

    public static SecretKeySpec generateKey(String str, int i) throws NoSuchAlgorithmException {
        KeyGenerator keyGenerator = KeyGenerator.getInstance(str);
        keyGenerator.init(i);
        return new SecretKeySpec(keyGenerator.generateKey().getEncoded(), str);
    }
}
